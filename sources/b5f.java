// default package

import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class b5f {
    public static er9 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String a = a4f.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(a4f.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        bd1 bd1Var = new bd1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, a4f.a(jSONObject2.optString("name")), a4f.a(jSONObject2.optString("address_line1")), a4f.a(jSONObject2.optString("address_line2")), a4f.a(jSONObject2.optString("address_city")), a4f.a(jSONObject2.optString("address_state")), a4f.a(jSONObject2.optString("address_zip")), a4f.a(jSONObject2.optString("address_country")), c4f.a(a4f.a(jSONObject2.optString("brand"))), a4f.a(jSONObject2.optString("last4")), a4f.a(jSONObject2.optString("fingerprint")), c4f.b(a4f.a(jSONObject2.optString("funding"))), a4f.a(jSONObject2.optString("country")), a4f.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new er9(a, valueOf, bd1Var, str2);
    }
}
