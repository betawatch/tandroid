// default package

import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class a3h {
    public static void a(HashMap hashMap) {
        if (hashMap.isEmpty()) {
            try {
                InputStream open = a.b.getAssets().open("currencies.json");
                String str = ojf.a;
                JSONObject jSONObject = new JSONObject(new String(l61.b(open), bl1.a));
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    hashMap.put(next, Integer.valueOf(jSONObject.optJSONObject(next).optInt("exp")));
                }
                open.close();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    public static r5c b(String str) {
        xc4.b("BillingUtilities.getPurpose " + str);
        SerializedData serializedData = new SerializedData(Utilities.w(str));
        zj0 a = zj0.a(serializedData.readInt32(true), serializedData);
        serializedData.cleanup();
        if (a.c != null) {
            xc4.b("BillingUtilities.getPurpose: got purpose from received obfuscated profile id");
            return a.c;
        }
        SerializedData serializedData2 = new SerializedData(8);
        serializedData2.writeInt64(a.b);
        String f = Utilities.f(serializedData2.toByteArray());
        serializedData2.cleanup();
        xc4.b("BillingUtilities.getPurpose: searching purpose under ".concat(f));
        String string = a.b.getSharedPreferences("purchases", 0).getString(f, null);
        if (string == null) {
            xc4.b("BillingUtilities.getPurpose: purpose under " + f + " not found");
            zi4.h(tm6.p("no purpose under ", f, " found :("));
            return null;
        }
        xc4.b("BillingUtilities.getPurpose: got {" + string + "} under " + f);
        SerializedData serializedData3 = new SerializedData(Utilities.w(string));
        zj0 a2 = zj0.a(serializedData3.readInt32(true), serializedData3);
        serializedData3.cleanup();
        return a2.c;
    }
}
