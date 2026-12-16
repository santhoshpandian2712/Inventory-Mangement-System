import java.util.ArrayList;
import java.util.Scanner;
class Item {
    private int itemId;
    private String itemName;
    private int quantity;
    public Item(int itemId, String itemName, int quantity) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.quantity = quantity;
    }
    public int getItemId() { return itemId; }
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String toString() {
        return "Item ID: " + itemId + ", Name: " + itemName + ", Quantity: " + quantity;
    }
}
class Supplier {
    private int supplierId;
    private String supplierName;
    public Supplier(int supplierId, String supplierName) {
        this.supplierId = supplierId;
        this.supplierName = supplierName;
    }
    public int getSupplierId(){ return supplierId; }
    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }
    public String toString() {
        return "Supplier ID: " + supplierId + ", Name: " + supplierName;
    }
}
public class InventoryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Item> items = new ArrayList<>();
        ArrayList<Supplier> suppliers = new ArrayList<>();
        items.add(new Item(1, "Hammer", 50));
        items.add(new Item(2, "Screwdriver", 100));
        suppliers.add(new Supplier(1, "ABC Supplies"));
        suppliers.add(new Supplier(2, "XYZ Tools"));
        boolean exit = false;
        while (!exit) {
            System.out.println("\n--- Inventory Management System ---");
            System.out.println("1. Add Item");
            System.out.println("2. Add Supplier");
            System.out.println("3. Update Item");
            System.out.println("4. Update Supplier");
            System.out.println("5. Delete Item");
            System.out.println("6. Delete Supplier");
            System.out.println("7. Display Items");
            System.out.println("8. Display Suppliers");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter Item ID: ");
                    int itemId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Item Name: ");
                    String itemName = sc.nextLine();
                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();
                    items.add(new Item(itemId, itemName, quantity));
                    System.out.println("Item added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Supplier ID: ");
                    int supplierId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Supplier Name: ");
                    String supplierName = sc.nextLine();
                    suppliers.add(new Supplier(supplierId, supplierName));
                    System.out.println("Supplier added successfully!");
                    break;
                case 3:
                    System.out.print("Enter Item ID to update: ");
                    int updateItemId = sc.nextInt();
                    sc.nextLine();
                    boolean itemFound = false;
                    for (Item item : items) {
                        if (item.getItemId() == updateItemId) {
                            System.out.print("Enter new Item Name: ");
                            item.setItemName(sc.nextLine());
                            System.out.print("Enter new Quantity: ");
                            item.setQuantity(sc.nextInt());
                            itemFound = true;
                            System.out.println("Item updated successfully!");
                            break;
                        }
                    }
                    if (!itemFound) {
                        System.out.println("Item not found!");
                    }
                    break;
                case 4: 
                    System.out.print("Enter Supplier ID to update: ");
                    int updateSupplierId = sc.nextInt();
                    sc.nextLine();
                    boolean supplierFound = false;
                    for (Supplier sup : suppliers) {
                        if (sup.getSupplierId() == updateSupplierId) {
                            System.out.print("Enter new Supplier Name: ");
                            sup.setSupplierName(sc.nextLine());
                            supplierFound = true;
                            System.out.println("Supplier updated successfully!");
                            break;
                        }
                    }
                    if (!supplierFound) {
                        System.out.println("Supplier not found!");
                    }
                    break;
                case 5:
                    System.out.print("Enter Item ID to delete: ");
                    int deleteItemId = sc.nextInt();
                    items.removeIf(item -> item.getItemId() == deleteItemId);
                    System.out.println("Item deleted successfully if existed!");
                    break;
                case 6: 
                    System.out.print("Enter Supplier ID to delete: ");
                    int deleteSupplierId = sc.nextInt();
                    suppliers.removeIf(sup -> sup.getSupplierId() == deleteSupplierId);
                    System.out.println("Supplier deleted successfully if existed!");
                    break;
                case 7: 
                    System.out.println("\n--- Items List ---");
                    for (Item item : items) {
                        System.out.println(item);
                    }
                    break;
                case 8: 
                    System.out.println("\n--- Suppliers List ---");
                    for (Supplier sup : suppliers) {
                        System.out.println(sup);
                    }
                    break;
                case 9:
                    exit = true;
                    System.out.println("Exiting the system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
        sc.close();
    }
}
