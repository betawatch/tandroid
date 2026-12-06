// default package

import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class c9f {
    public static ou9 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String a = b8f.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(b8f.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        fe1 fe1Var = new fe1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, b8f.a(jSONObject2.optString("name")), b8f.a(jSONObject2.optString("address_line1")), b8f.a(jSONObject2.optString("address_line2")), b8f.a(jSONObject2.optString("address_city")), b8f.a(jSONObject2.optString("address_state")), b8f.a(jSONObject2.optString("address_zip")), b8f.a(jSONObject2.optString("address_country")), d8f.a(b8f.a(jSONObject2.optString("brand"))), b8f.a(jSONObject2.optString("last4")), b8f.a(jSONObject2.optString("fingerprint")), d8f.b(b8f.a(jSONObject2.optString("funding"))), b8f.a(jSONObject2.optString("country")), b8f.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new ou9(a, valueOf, fe1Var, str2);
    }
}
