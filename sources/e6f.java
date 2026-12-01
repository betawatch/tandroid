// default package

import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class e6f {
    public static gs9 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String a = d5f.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(d5f.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        nd1 nd1Var = new nd1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, d5f.a(jSONObject2.optString("name")), d5f.a(jSONObject2.optString("address_line1")), d5f.a(jSONObject2.optString("address_line2")), d5f.a(jSONObject2.optString("address_city")), d5f.a(jSONObject2.optString("address_state")), d5f.a(jSONObject2.optString("address_zip")), d5f.a(jSONObject2.optString("address_country")), h5f.a(d5f.a(jSONObject2.optString("brand"))), d5f.a(jSONObject2.optString("last4")), d5f.a(jSONObject2.optString("fingerprint")), h5f.b(d5f.a(jSONObject2.optString("funding"))), d5f.a(jSONObject2.optString("country")), d5f.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new gs9(a, valueOf, nd1Var, str2);
    }
}
