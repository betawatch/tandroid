// default package

import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class b8h {
    public static sg8 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String a = w5h.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(w5h.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        xf1 xf1Var = new xf1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, w5h.a(jSONObject2.optString("name")), w5h.a(jSONObject2.optString("address_line1")), w5h.a(jSONObject2.optString("address_line2")), w5h.a(jSONObject2.optString("address_city")), w5h.a(jSONObject2.optString("address_state")), w5h.a(jSONObject2.optString("address_zip")), w5h.a(jSONObject2.optString("address_country")), a6h.a(w5h.a(jSONObject2.optString("brand"))), w5h.a(jSONObject2.optString("last4")), w5h.a(jSONObject2.optString("fingerprint")), a6h.b(w5h.a(jSONObject2.optString("funding"))), w5h.a(jSONObject2.optString("country")), w5h.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new sg8(a, valueOf, xf1Var, str2);
    }
}
