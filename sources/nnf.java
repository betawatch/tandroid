// default package

import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class nnf {
    public static e29 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String a = llf.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(llf.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        ef1 ef1Var = new ef1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, llf.a(jSONObject2.optString("name")), llf.a(jSONObject2.optString("address_line1")), llf.a(jSONObject2.optString("address_line2")), llf.a(jSONObject2.optString("address_city")), llf.a(jSONObject2.optString("address_state")), llf.a(jSONObject2.optString("address_zip")), llf.a(jSONObject2.optString("address_country")), nlf.a(llf.a(jSONObject2.optString("brand"))), llf.a(jSONObject2.optString("last4")), llf.a(jSONObject2.optString("fingerprint")), nlf.b(llf.a(jSONObject2.optString("funding"))), llf.a(jSONObject2.optString("country")), llf.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new e29(a, valueOf, ef1Var, str2);
    }
}
