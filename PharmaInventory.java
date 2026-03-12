import java.util.*;

class Medicine {
    int id;
    String name;
    double price;
    int quantity;

    Medicine(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}

public class PharmaInventory {

    static ArrayList<Medicine> medicines = new ArrayList<>();

    // Add medicine
    public static void addMedicine(Scanner sc) {
        System.out.print("Enter Medicine ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Medicine Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        medicines.add(new Medicine(id, name, price, quantity));

        System.out.println("Medicine added successfully.\n");
    }

    // Display medicines
    public static void displayMedicines() {
        if (medicines.isEmpty()) {
            System.out.println("No medicines available.");
            return;
        }

        System.out.println("\nID\tName\tPrice\tQuantity");

        for (Medicine m : medicines) {
            System.out.println(m.id + "\t" + m.name + "\t" + m.price + "\t" + m.quantity);
        }
    }

    // Search medicine
    public static void searchMedicine(Scanner sc) {
        System.out.print("Enter Medicine Name to Search: ");
        sc.nextLine();
        String name = sc.nextLine();

        for (Medicine m : medicines) {
            if (m.name.equalsIgnoreCase(name)) {
                System.out.println("Medicine Found:");
                System.out.println(m.id + " " + m.name + " " + m.price + " " + m.quantity);
                return;
            }
        }

        System.out.println("Medicine not found.");
    }

    // Generate bill
    public static void generateBill(Scanner sc) {
        System.out.print("Enter Medicine Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        for (Medicine m : medicines) {
            if (m.name.equalsIgnoreCase(name)) {

                System.out.print("Enter Quantity to Buy: ");
                int q = sc.nextInt();

                if (q <= m.quantity) {
                    double total = q * m.price;
                    m.quantity -= q;

                    System.out.println("\n----- BILL -----");
                    System.out.println("Medicine: " + m.name);
                    System.out.println("Quantity: " + q);
                    System.out.println("Price per unit: " + m.price);
                    System.out.println("Total Amount: " + total);
                } else {
                    System.out.println("Not enough stock.");
                }
                return;
            }
        }

        System.out.println("Medicine not found.");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n--- Pharma Inventory Billing System ---");
            System.out.println("1. Add Medicine");
            System.out.println("2. Display Medicines");
            System.out.println("3. Search Medicine");
            System.out.println("4. Generate Bill");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addMedicine(sc);
                    break;

                case 2:
                    displayMedicines();
                    break;

                case 3:
                    searchMedicine(sc);
                    break;

                case 4:
                    generateBill(sc);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}