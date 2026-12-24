// default package

import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class dff {
    public static on9 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String a = cef.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(cef.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        je1 je1Var = new je1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, cef.a(jSONObject2.optString("name")), cef.a(jSONObject2.optString("address_line1")), cef.a(jSONObject2.optString("address_line2")), cef.a(jSONObject2.optString("address_city")), cef.a(jSONObject2.optString("address_state")), cef.a(jSONObject2.optString("address_zip")), cef.a(jSONObject2.optString("address_country")), eef.a(cef.a(jSONObject2.optString("brand"))), cef.a(jSONObject2.optString("last4")), cef.a(jSONObject2.optString("fingerprint")), eef.b(cef.a(jSONObject2.optString("funding"))), cef.a(jSONObject2.optString("country")), cef.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new on9(a, valueOf, je1Var, str2);
    }
}
