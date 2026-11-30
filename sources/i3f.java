// default package

import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class i3f {
    public static uq9 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String a = g2f.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(g2f.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        bd1 bd1Var = new bd1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, g2f.a(jSONObject2.optString("name")), g2f.a(jSONObject2.optString("address_line1")), g2f.a(jSONObject2.optString("address_line2")), g2f.a(jSONObject2.optString("address_city")), g2f.a(jSONObject2.optString("address_state")), g2f.a(jSONObject2.optString("address_zip")), g2f.a(jSONObject2.optString("address_country")), j2f.a(g2f.a(jSONObject2.optString("brand"))), g2f.a(jSONObject2.optString("last4")), g2f.a(jSONObject2.optString("fingerprint")), j2f.b(g2f.a(jSONObject2.optString("funding"))), g2f.a(jSONObject2.optString("country")), g2f.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new uq9(a, valueOf, bd1Var, str2);
    }
}
