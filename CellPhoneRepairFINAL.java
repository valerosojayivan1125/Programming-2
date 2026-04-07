/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cellphonerepairfinal;
import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author User
 */
public class CellPhoneRepairFINAL {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        String[] ticketId = new String[100];
        String[] name = new String[100];
        String[] model = new String[100];
        String[] issue = new String[100];
        String[] cost = new String[100];
        String[] status = new String[100];
        String[] partsArr = new String[100];

        int count = 0;

        while (true) {

            // ===== USER TYPE =====
            int userType;
            while (true) {
                System.out.println("\n=== USER TYPE ===");
                System.out.println("1. Admin");
                System.out.println("2. Client");
                System.out.println("3. Exit");
                System.out.print("Choice: ");

                if (sc.hasNextInt()) {
                    userType = sc.nextInt();
                    sc.nextLine();
                    if (userType >= 1 && userType <= 3) break;
                } else {
                    sc.nextLine();
                }
                System.out.println("Invalid input! Enter 1-3 only.");
            }

            // ================= ADMIN =================
            if (userType == 1) {

                int attempts = 3;
                boolean loggedIn = false;

                while (attempts > 0) {
                    System.out.print("Username: ");
                    String user = sc.nextLine();

                    System.out.print("Password: ");
                    String pass = sc.nextLine();

                    if (user.equals("admin") && pass.equals("1234")) {
                        loggedIn = true;
                        System.out.println("Login Successful!");
                        break;
                    } else {
                        attempts--;
                        System.out.println("Invalid! Attempts left: " + attempts);
                    }
                }

                if (!loggedIn) continue;

                // ===== ADMIN DASHBOARD =====
                while (true) {

                    int choice;
                    while (true) {
                        System.out.println("\n=== ADMIN DASHBOARD ===");
                        System.out.println("1. Create Job");
                        System.out.println("2. Update Job");
                        System.out.println("3. Delete Job");
                        System.out.println("4. View Jobs");
                        System.out.println("5. Logout");
                        System.out.print("Choice: ");

                        if (sc.hasNextInt()) {
                            choice = sc.nextInt();
                            sc.nextLine();
                            if (choice >= 1 && choice <= 5) break;
                        } else {
                            sc.nextLine();
                        }
                        System.out.println("Invalid input! Enter 1-5 only.");
                    }

                    // ===== CREATE =====
                    if (choice == 1) {

                        if (count == 100) {
                            System.out.println("Storage full!");
                            continue;
                        }

                        while (true) {
                            System.out.print("Customer Name: ");
                            String input = sc.nextLine();
                            if (input.matches("[a-zA-Z ]+")) {
                                name[count] = input;
                                break;
                            }
                            System.out.println("Letters only!");
                        }

                        while (true) {
                            System.out.print("Phone Model: ");
                            String input = sc.nextLine();
                            if (input.matches("[a-zA-Z0-9 ]+")) {
                                model[count] = input;
                                break;
                            }
                            System.out.println("Letters & numbers only!");
                        }

                        while (true) {
                            System.out.print("Issue: ");
                            String input = sc.nextLine();
                            if (input.matches("[a-zA-Z ]+")) {
                                issue[count] = input;
                                break;
                            }
                            System.out.println("Letters only!");
                        }

                        while (true) {
                            System.out.print("Cost: ");
                            String input = sc.nextLine();
                            if (input.matches("[0-9]+")) {
                                cost[count] = input;
                                break;
                            }
                            System.out.println("Numbers only!");
                        }

                        while (true) {
                            System.out.print("Ticket ID: ");
                            String id = sc.nextLine();

                            boolean exists = false;
                            for (int i = 0; i < count; i++) {
                                if (ticketId[i].equals(id)) {
                                    exists = true;
                                    break;
                                }
                            }

                            if (!exists && id.matches("[a-zA-Z0-9]+")) {
                                ticketId[count] = id;
                                break;
                            }

                            System.out.println("Invalid or duplicate ID!");
                        }

                        status[count] = "Pending";
                        partsArr[count] = "None";
                        count++;

                        System.out.println("Ticket Created!");
                    }

                    // ===== UPDATE =====
                    else if (choice == 2) {

                        System.out.print("Enter Ticket ID: ");
                        String id = sc.nextLine();

                        int found = -1;
                        for (int i = 0; i < count; i++) {
                            if (ticketId[i].equals(id)) {
                                found = i;
                                break;
                            }
                        }

                        if (found == -1) {
                            System.out.println("Ticket not found!");
                            continue;
                        }

                        int opt;
                        while (true) {
                            System.out.println("\n1. Update Status");
                            System.out.println("2. Add Parts");
                            System.out.print("Choice: ");

                            if (sc.hasNextInt()) {
                                opt = sc.nextInt();
                                sc.nextLine();
                                if (opt == 1 || opt == 2) break;
                            } else {
                                sc.nextLine();
                            }
                            System.out.println("Invalid input!");
                        }

                        if (opt == 1) {
                            while (true) {
                                System.out.println("\n1. Pending\n2. Fixing\n3. Done");
                                System.out.print("Choice: ");

                                if (sc.hasNextInt()) {
                                    int s = sc.nextInt();
                                    sc.nextLine();

                                    if (s == 1) { status[found] = "Pending"; break; }
                                    if (s == 2) { status[found] = "Fixing"; break; }
                                    if (s == 3) { status[found] = "Done"; break; }
                                } else {
                                    sc.nextLine();
                                }
                                System.out.println("Invalid!");
                            }
                        } else {
                            System.out.print("Enter Parts: ");
                            partsArr[found] = sc.nextLine();
                        }

                        System.out.println("Updated!");
                    }

                    // ===== DELETE =====
                   else if (choice == 3) {

                        System.out.print("Enter Ticket ID: ");
                        String id = sc.nextLine();

                        int found = -1;
                        for (int i = 0; i < count; i++) {
                            if (ticketId[i] != null && ticketId[i].equals(id)) {
                                found = i;
                                break;
                            }
                        }

                        if (found == -1) {
                            System.out.println("Ticket not found!");
                        } else {

                            while (true) {
                                System.out.print("Are you sure you want to delete this ticket? (yes/no): ");
                                String confirm = sc.nextLine();

                                if (confirm.equalsIgnoreCase("yes")) {

                                    for (int i = found; i < count - 1; i++) {
                                        ticketId[i] = ticketId[i + 1];
                                        name[i] = name[i + 1];
                                        model[i] = model[i + 1];
                                        issue[i] = issue[i + 1];
                                        cost[i] = cost[i + 1];
                                        status[i] = status[i + 1];
                                        partsArr[i] = partsArr[i + 1];
                                    }

                                    count--;
                                    System.out.println("Deleted!");
                                    break;

                                } else if (confirm.equalsIgnoreCase("no")) {
                                    System.out.println("Delete cancelled.");
                                    break;

                                } else {
                                    System.out.println("Invalid input! Type yes or no.");
                                }
                            }
                        }
                    }

                    // ===== VIEW =====
                    else if (choice == 4) {
                        if (count == 0) {
                            System.out.println("No records.");
                        } else {
                            for (int i = 0; i < count; i++) {
                                System.out.println("\nTicket ID: " + ticketId[i]);
                                System.out.println("Name: " + name[i]);
                                System.out.println("Model: " + model[i]);
                                System.out.println("Issue: " + issue[i]);
                                System.out.println("Cost: " + cost[i]);
                                System.out.println("Status: " + status[i]);
                                System.out.println("Parts: " + partsArr[i]);
                            }
                        }
                    }

                    // ===== LOGOUT =====
                    else {
                        break;
                    }
                }
            }

            // ================= CLIENT =================
            else if (userType == 2) {

                System.out.print("Enter Ticket ID: ");
                String id = sc.nextLine();

                int found = -1;
                for (int i = 0; i < count; i++) {
                    if (ticketId[i].equals(id)) {
                        found = i;
                        break;
                    }
                }

                if (found == -1) {
                    System.out.println("Ticket not found!");
                } else {
                    System.out.println("\n=== STATUS ===");
                    System.out.println("Name: " + name[found]);
                    System.out.println("Model: " + model[found]);
                    System.out.println("Issue: " + issue[found]);
                    System.out.println("Cost: " + cost[found]);
                    System.out.println("Status: " + status[found]);
                    System.out.println("Parts: " + partsArr[found]);
                }
            }

            // ================= EXIT =================
            else {
                System.out.println("Program Ended.");
                break;
            }
        }

        sc.close();
    }
}
    
    

