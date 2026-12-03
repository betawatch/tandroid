// default package

import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class d7f {
    public static xs9 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String a = c6f.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(c6f.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        zd1 zd1Var = new zd1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, c6f.a(jSONObject2.optString("name")), c6f.a(jSONObject2.optString("address_line1")), c6f.a(jSONObject2.optString("address_line2")), c6f.a(jSONObject2.optString("address_city")), c6f.a(jSONObject2.optString("address_state")), c6f.a(jSONObject2.optString("address_zip")), c6f.a(jSONObject2.optString("address_country")), g6f.a(c6f.a(jSONObject2.optString("brand"))), c6f.a(jSONObject2.optString("last4")), c6f.a(jSONObject2.optString("fingerprint")), g6f.b(c6f.a(jSONObject2.optString("funding"))), c6f.a(jSONObject2.optString("country")), c6f.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new xs9(a, valueOf, zd1Var, str2);
    }
}
