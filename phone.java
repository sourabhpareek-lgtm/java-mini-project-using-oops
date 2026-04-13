import java.util.Scanner;

class Contact {
    String name;
    String phone;

    // Constructor
    Contact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    void display() {
        System.out.println("Name: " + name + ", Phone: " + phone);
    }
}

public class phone {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Contact[] contacts = new Contact[100];
        int count = 0;
        int choice;

        do {

            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    if (count == 100)
                    {
                        System.out.println("Contact list full!");
                        break;
                    }

                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter phone: ");
                    String phone = sc.nextLine();

                    //Check length
                    if (phone.length() != 10) {
                        System.out.println("Invalid! Phone must be 10 digits.");
                        break;
                    }

                    // Check duplicate
                    boolean duplicate = false;
                    for (int i = 0; i < count; i++) {
                        if (contacts[i].phone.equals(phone)) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) {
                        System.out.println("Number already exists!");
                        break;
                    }

                    contacts[count] = new Contact(name, phone);
                    count++;

                    System.out.println("Contact Added!");
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No contacts available.");
                    } else {
                        System.out.println("\nContact List:");
                        for (int i = 0; i < count; i++) {
                            contacts[i].display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter text to search: ");
                    String search = sc.nextLine();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (contacts[i].name.toLowerCase().contains(search.toLowerCase())) {
                            contacts[i].display();
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No matching contact found.");
                    }
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }while (choice != 4);
    }
}
