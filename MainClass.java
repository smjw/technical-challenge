import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;


import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainClass {

    public static void main(String[] args) {
        try {
            String authToken = "eyJhbGciOiJQUzI1NiIsInppcCI6IkdaSVAifQ.H4sIAAAAAAAA_21Ty5KjMAz8lSnOoyke5nmb2_7AfoCw5cQ1YFO2yezU1v77GgwhpHJLd0utFnL-Jsq5pEtwUiBoNB_Oox2UvvSovz64GZP3xM39UoFYIeUZpIIVwGrKoGeIUNZZkWOaV2nRhGL6MyVdVhd1mxVFk78nCn0kmrxqFwI5N7P2v8wgyP5WYvPmdVNCK_s2eKc1oGQVZCxrqr6sscmy4O3NF-nYIQteC5bmwBrZACtZC23JC2iqss170SJv6tAR1vrknJw75pQ85xCCpMByJqCRWQ7Eirysy7pg5dLluJloKY9J4bpGBY0jdZZQvD0J_md6EpQg7ZVUZM_8oJw_MRsQwoaQHQnl7yAq3iO_jnSvPPC3VZ7ecPZXY5ULJwOlhbopMeMQi3scUPMtGkcrgBvtrRnioIXZNKOlsiN6ZTQYCXLWYgvAZ-fNuO9BI6qte0Qt0FMnaKCQY4dr2UgeA8KOB7iIO147J_wh2qUINpMIjiJQI142z6gdP8Fb1A75kvlOw2B42P7wjgSY5TM8s1uXNVIN-6g4-0StVZY4qcmfgDtL8R4Ob-EUDi7myHHitlVP3OrzyMTlZPjsLywO8YXXIUZTfiUxDyQgrH08I0fehwXnaYMT7s8k_P_DKwqPyVjxMP7M7nPP7It-MN_6zntaAgB3t2dqEjJSjzddT_F85OTff1JlyoWyBAAA.KW-1hNSE9R5u-L3L-YTAsVf_teb3dQImqjUwecEDxTz0x9xrmn6cDhYfcku6HotBCbtOsiK1Wgce_mANpw1SX3728bG0TM8XTi2oHRncJaTmhHtEKWU9yywZGD_eC6W-b1fWol6IYXfMBYMMCmIxvdDgxFAc5qh3NfAI7y0zG4dhxbMhKR93uxH-Byi7o2wpIohcRL2n9zWEANow2KDS6Y8TeIiEUwVbk_fv4j4D7u4KW9q39sPIuOVi1TVI6UXmWxc85g7wUdCQvka-Cgi5fbhRusGOAhc6wEYB1UubfN6VT7tLfE6wTixQ3nMOXQvansovQmVLVr7wfoAbg7VG3AF2WjcwLhEh2UKg7u0y1MG-_BEDJt2OqYzyfczIPyofwbQOHqNbw7QLXZPOHappQ6ADRzqmTQtMuPWsRocm0-tvDl_m_O6U3tBiEEQWEho_iEus9ZtXlHUjTWqJCg6Drw2ncviSl2uzILWOzExqO0f7EzlbdB-i2T7ej80pSo1Qxa0V5UsF0ElZg4AUBKKGAMwv7J4fkhCeDzoWq8qi61rqMrTRVaQTsU1hFizYPpZvv9tzInO7nUZTt6xxjbx_hBX1Qyaxyb2B7gnS_amsxTWLiIB7AUloBAAhy5fJTiHnrOcLfKUVGLSmwGmVAU6jg69En4eEtTkNkwovwyDfog8"; // Replace with your actual token

            // Step 1: Get accountUid
            String accountUid = getAccountId(authToken);
            System.out.println("Account UID: " + accountUid);

            // Step 2: Get transactions for a given date range
            String fromDate = "2023-01-01T00:00:00Z";
            String toDate = "2026-01-07T23:59:59Z";
            List<Double> transactions = getTransactions(authToken, accountUid, fromDate, toDate);
            System.out.println("Transactions: " + transactions);

        } catch (Exception e) {
           // e.printStackTrace();
        }
    }

    // Reusable HTTP request method
    private static JSONObject makeHttpRequest(String url, String authToken) throws Exception {
        // Set up HTTP connection
        HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("Authorization", "Bearer " + authToken);

        // Parse the response
        InputStreamReader reader = new InputStreamReader(connection.getInputStream());
        JSONParser parser = new JSONParser();
        return (JSONObject) parser.parse(reader);
    }

    public static String getAccountId(String authToken) throws Exception {
        String url = "https://api-sandbox.starlingbank.com/api/v2/accounts";

        // Use reusable HTTP request method
        JSONObject response = makeHttpRequest(url, authToken);

        // Extract accountUid
        JSONArray accounts = (JSONArray) response.get("accounts");
        JSONObject account = (JSONObject) accounts.getFirst(); // Assuming the first account is the one we need
        return (String) account.get("accountUid");
    }

    public static List<Double> getTransactions(String authToken, String accountUid, String fromDate, String toDate) throws Exception {
//        String url = "https://api-sandbox.starlingbank.com/api/v2/accounts";

//        String url = "https://api-sandbox.starlingbank.com/api/v2/feed/account/" + accountUid + "/category/" + categoryUid;
        String url = "https://api-sandbox.starlingbank.com/api/v2/feed/account/aaa6a6cb-ca5f-490c-978e-531e7f987baa/category/aaa66883-c33d-417b-a88d-2c447cab42eb";

        // Use reusable HTTP request method
        JSONObject response = makeHttpRequest(url, authToken);

        // Extract transactions
        List<Double> transactionAmounts = new ArrayList<>();
        JSONArray feedItems = (JSONArray) response.get("feedItems");

        for (Object item : feedItems) {
            JSONObject transaction = (JSONObject) item;
            double amount = ((Number) ((JSONObject) transaction.get("amount")).get("minorUnits")).doubleValue() / 100;
            transactionAmounts.add(amount);
        }

        return transactionAmounts;
    }
}
