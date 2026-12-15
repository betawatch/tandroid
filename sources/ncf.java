// default package

import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class ncf {
    public static cn9 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String a = taf.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(taf.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        ne1 ne1Var = new ne1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, taf.a(jSONObject2.optString("name")), taf.a(jSONObject2.optString("address_line1")), taf.a(jSONObject2.optString("address_line2")), taf.a(jSONObject2.optString("address_city")), taf.a(jSONObject2.optString("address_state")), taf.a(jSONObject2.optString("address_zip")), taf.a(jSONObject2.optString("address_country")), waf.a(taf.a(jSONObject2.optString("brand"))), taf.a(jSONObject2.optString("last4")), taf.a(jSONObject2.optString("fingerprint")), waf.b(taf.a(jSONObject2.optString("funding"))), taf.a(jSONObject2.optString("country")), taf.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new cn9(a, valueOf, ne1Var, str2);
    }
}
