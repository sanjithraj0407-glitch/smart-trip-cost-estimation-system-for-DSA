// ============================================================
// SmartTripSystem.java - Main Application Class
// Project: Smart Trip Cost Estimation System
// Author : [Your Name]
//
// DSA Concepts Used:
//   1. ArrayList     — Dynamic list to store Trip objects
//   2. Bubble Sort   — To sort trips by estimated cost
//   3. Linear Search — To search a trip by destination name
//   4. Classes       — Trip as an object/data model
//   5. Functions     — Modular methods for each operation
// ============================================================

import java.util.ArrayList;
import java.util.Scanner;

public class SmartTripSystem {

    // --------------------------------------------------------
    // DSA Concept: ARRAYLIST (Dynamic Array / Linear Data Structure)
    // ArrayList grows automatically as we add trips.
    // Access: O(1)  |  Insert: O(1) amortized  |  Search: O(n)
    // --------------------------------------------------------
    static ArrayList<Trip> tripList = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    // ============================================================
    // MAIN METHOD — Entry Point & Menu-Driven Interface
    // ============================================================
    public static void main(String[] args) {
        printBanner();

        int choice = -1;
        while (choice != 5) {
            printMenu();
            System.out.print("  Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  [!] Invalid input. Please enter a number.\n");
                continue;
            }

            System.out.println();
            switch (choice) {
                case 1: startTripEstimation();  break;
                case 2: viewPreviousTrips();     break;
                case 3: sortTripsByCost();       break;
                case 4: searchTripByDestination(); break;
                case 5:
                    System.out.println("  Thank you for using Smart Trip Cost Estimator!");
                    System.out.println("  Safe travels! ✈\n");
                    break;
                default:
                    System.out.println("  [!] Invalid choice. Please select 1–5.\n");
            }
        }
    }

    // ============================================================
    // OPTION 1: Start Trip Cost Estimation
    // DSA Concept: Object Creation + ArrayList insertion (O(1))
    // ============================================================
    static void startTripEstimation() {
        System.out.println("  ════════════════════════════════════════════");
        System.out.println("        NEW TRIP COST ESTIMATION");
        System.out.println("  ════════════════════════════════════════════");

        System.out.print("  Enter Source City       : ");
        String source = sc.nextLine().trim();

        System.out.print("  Enter Destination City  : ");
        String destination = sc.nextLine().trim();

        double distance = 0;
        while (true) {
            System.out.print("  Enter Distance (in km)  : ");
            try {
                distance = Double.parseDouble(sc.nextLine().trim());
                if (distance <= 0) throw new NumberFormatException();
                break;
            } catch (NumberFormatException e) {
                System.out.println("  [!] Please enter a valid positive number for distance.");
            }
        }

        System.out.println("  Transport Types: BIKE | CAR | BUS | TRAIN");
        String transport = "";
        while (true) {
            System.out.print("  Enter Transport Type    : ");
            transport = sc.nextLine().trim().toUpperCase();
            if (transport.equals("BIKE") || transport.equals("CAR") ||
                transport.equals("BUS")  || transport.equals("TRAIN")) {
                break;
            }
            System.out.println("  [!] Invalid type. Choose from: BIKE, CAR, BUS, TRAIN");
        }

        // --- Create Trip object and add to ArrayList ---
        Trip newTrip = new Trip(source, destination, distance, transport);
        tripList.add(newTrip);  // DSA: ArrayList add() — O(1) amortized

        System.out.println("\n  ✔ Trip added successfully! Here is your estimate:\n");
        newTrip.display();
        System.out.println();
    }

    // ============================================================
    // OPTION 2: View All Previous Trips
    // DSA Concept: ArrayList Traversal — O(n) Linear Traversal
    // ============================================================
    static void viewPreviousTrips() {
        System.out.println("  ════════════════════════════════════════════");
        System.out.println("           ALL PREVIOUS TRIPS");
        System.out.println("  ════════════════════════════════════════════");

        if (tripList.isEmpty()) {
            System.out.println("  [!] No trips recorded yet. Start a new estimation!\n");
            return;
        }

        // Traverse ArrayList — O(n)
        for (int i = 0; i < tripList.size(); i++) {
            System.out.println("\n  Trip #" + (i + 1));
            tripList.get(i).display();  // ArrayList get() — O(1)
        }
        System.out.println("  Total Trips: " + tripList.size() + "\n");
    }

    // ============================================================
    // OPTION 3: Sort Trips by Cost — Bubble Sort
    // DSA Concept: BUBBLE SORT Algorithm
    // Time Complexity: O(n²) — compares adjacent elements
    // Space Complexity: O(1) — in-place sorting
    //
    // How Bubble Sort works:
    //   - Compare each pair of adjacent trips
    //   - If left cost > right cost, swap them
    //   - Repeat until the list is fully sorted (ascending)
    // ============================================================
    static void sortTripsByCost() {
        System.out.println("  ════════════════════════════════════════════");
        System.out.println("         TRIPS SORTED BY COST (Bubble Sort)");
        System.out.println("  ════════════════════════════════════════════");

        if (tripList.isEmpty()) {
            System.out.println("  [!] No trips to sort. Add trips first!\n");
            return;
        }

        int n = tripList.size();

        // --- Bubble Sort Implementation ---
        // Outer loop: n-1 passes through the list
        for (int i = 0; i < n - 1; i++) {
            // Inner loop: compare adjacent elements
            for (int j = 0; j < n - 1 - i; j++) {
                // Compare costs of adjacent Trip objects
                if (tripList.get(j).getEstimatedCost() > tripList.get(j + 1).getEstimatedCost()) {
                    // Swap the two Trip objects in the ArrayList
                    Trip temp = tripList.get(j);
                    tripList.set(j, tripList.get(j + 1));
                    tripList.set(j + 1, temp);
                }
            }
        }

        System.out.println("  ✔ Trips sorted by cost (lowest to highest):\n");
        for (int i = 0; i < tripList.size(); i++) {
            System.out.println("  Rank #" + (i + 1) + " — Cheapest to Most Expensive");
            tripList.get(i).display();
            System.out.println();
        }
    }

    // ============================================================
    // OPTION 4: Search Trip by Destination — Linear Search
    // DSA Concept: LINEAR SEARCH Algorithm
    // Time Complexity: O(n) — checks each element one by one
    // Best Case: O(1) if found at index 0
    // Worst Case: O(n) if not found or at the end
    // ============================================================
    static void searchTripByDestination() {
        System.out.println("  ════════════════════════════════════════════");
        System.out.println("        SEARCH TRIP BY DESTINATION");
        System.out.println("  ════════════════════════════════════════════");

        if (tripList.isEmpty()) {
            System.out.println("  [!] No trips recorded yet.\n");
            return;
        }

        System.out.print("  Enter Destination to Search: ");
        String query = sc.nextLine().trim().toLowerCase();

        boolean found = false;
        int matchCount = 0;

        // --- Linear Search: iterate through each trip ---
        for (int i = 0; i < tripList.size(); i++) {
            Trip t = tripList.get(i);  // O(1) access per element
            // Case-insensitive partial match
            if (t.getDestination().toLowerCase().contains(query)) {
                if (!found) {
                    System.out.println("\n  ✔ Matching trip(s) found:\n");
                }
                System.out.println("  Match #" + (++matchCount) + " (at index " + i + ")");
                t.display();
                System.out.println();
                found = true;
            }
        }

        if (!found) {
            System.out.println("  [!] No trip found with destination containing \"" + query + "\".\n");
        }
    }

    // ============================================================
    // HELPER: Print Application Banner
    // ============================================================
    static void printBanner() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════════╗");
        System.out.println("  ║   SMART TRIP COST ESTIMATION SYSTEM          ║");
        System.out.println("  ║   Built with DSA in Java                     ║");
        System.out.println("  ╚══════════════════════════════════════════════╝");
        System.out.println("  Rates: Bike=₹2/km | Car=₹5/km | Bus=₹3/km | Train=₹4/km");
        System.out.println();
    }

    // ============================================================
    // HELPER: Print Menu
    // ============================================================
    static void printMenu() {
        System.out.println("  ┌────────────────────────────────────────┐");
        System.out.println("  │              MAIN MENU                 │");
        System.out.println("  ├────────────────────────────────────────┤");
        System.out.println("  │  1. Start Trip Cost Estimation         │");
        System.out.println("  │  2. View Previous Trips                │");
        System.out.println("  │  3. Sort Trips by Cost (Bubble Sort)   │");
        System.out.println("  │  4. Search Trip by Destination         │");
        System.out.println("  │  5. Exit                               │");
        System.out.println("  └────────────────────────────────────────┘");
    }
}
