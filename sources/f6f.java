// default package

import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class f6f {
    public static is9 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String a = e5f.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(e5f.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        nd1 nd1Var = new nd1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, e5f.a(jSONObject2.optString("name")), e5f.a(jSONObject2.optString("address_line1")), e5f.a(jSONObject2.optString("address_line2")), e5f.a(jSONObject2.optString("address_city")), e5f.a(jSONObject2.optString("address_state")), e5f.a(jSONObject2.optString("address_zip")), e5f.a(jSONObject2.optString("address_country")), i5f.a(e5f.a(jSONObject2.optString("brand"))), e5f.a(jSONObject2.optString("last4")), e5f.a(jSONObject2.optString("fingerprint")), i5f.b(e5f.a(jSONObject2.optString("funding"))), e5f.a(jSONObject2.optString("country")), e5f.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new is9(a, valueOf, nd1Var, str2);
    }
}
