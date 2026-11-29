// default package

import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class u3f {
    public static gq9 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String a = s2f.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(s2f.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        ae1 ae1Var = new ae1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, s2f.a(jSONObject2.optString("name")), s2f.a(jSONObject2.optString("address_line1")), s2f.a(jSONObject2.optString("address_line2")), s2f.a(jSONObject2.optString("address_city")), s2f.a(jSONObject2.optString("address_state")), s2f.a(jSONObject2.optString("address_zip")), s2f.a(jSONObject2.optString("address_country")), v2f.a(s2f.a(jSONObject2.optString("brand"))), s2f.a(jSONObject2.optString("last4")), s2f.a(jSONObject2.optString("fingerprint")), v2f.b(s2f.a(jSONObject2.optString("funding"))), s2f.a(jSONObject2.optString("country")), s2f.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new gq9(a, valueOf, ae1Var, str2);
    }
}
