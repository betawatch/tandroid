// default package

import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class d7f {
    public static ys9 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String a = c6f.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(c6f.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        ae1 ae1Var = new ae1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, c6f.a(jSONObject2.optString("name")), c6f.a(jSONObject2.optString("address_line1")), c6f.a(jSONObject2.optString("address_line2")), c6f.a(jSONObject2.optString("address_city")), c6f.a(jSONObject2.optString("address_state")), c6f.a(jSONObject2.optString("address_zip")), c6f.a(jSONObject2.optString("address_country")), g6f.a(c6f.a(jSONObject2.optString("brand"))), c6f.a(jSONObject2.optString("last4")), c6f.a(jSONObject2.optString("fingerprint")), g6f.b(c6f.a(jSONObject2.optString("funding"))), c6f.a(jSONObject2.optString("country")), c6f.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new ys9(a, valueOf, ae1Var, str2);
    }
}
