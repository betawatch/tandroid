// default package

import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class al0 {
    public static void a(HashMap hashMap) {
        if (hashMap.isEmpty()) {
            try {
                InputStream open = a.b.getAssets().open("currencies.json");
                String str = ufe.a;
                JSONObject jSONObject = new JSONObject(new String(f81.b(open), kn1.a));
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    hashMap.put(next, Integer.valueOf(jSONObject.optJSONObject(next).optInt("exp")));
                }
                open.close();
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }

    public static TLRPC.InputStorePaymentPurpose b(String str) {
        lk4.b("BillingUtilities.getPurpose " + str);
        SerializedData serializedData = new SerializedData(Utilities.v(str));
        zk0 a = zk0.a(serializedData.readInt32(true), serializedData);
        serializedData.cleanup();
        if (a.c != null) {
            lk4.b("BillingUtilities.getPurpose: got purpose from received obfuscated profile id");
            return a.c;
        }
        SerializedData serializedData2 = new SerializedData(8);
        serializedData2.writeInt64(a.b);
        String f = Utilities.f(serializedData2.toByteArray());
        serializedData2.cleanup();
        lk4.b("BillingUtilities.getPurpose: searching purpose under ".concat(f));
        String string = a.b.getSharedPreferences("purchases", 0).getString(f, null);
        if (string == null) {
            lk4.b("BillingUtilities.getPurpose: purpose under " + f + " not found");
            zq4.h(cz6.n("no purpose under ", f, " found :("));
            return null;
        }
        lk4.b("BillingUtilities.getPurpose: got {" + string + "} under " + f);
        SerializedData serializedData3 = new SerializedData(Utilities.v(string));
        zk0 a2 = zk0.a(serializedData3.readInt32(true), serializedData3);
        serializedData3.cleanup();
        return a2.c;
    }
}
