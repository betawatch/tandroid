// default package

import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class o9f {
    public static op9 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String a = n8f.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(n8f.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        je1 je1Var = new je1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, n8f.a(jSONObject2.optString("name")), n8f.a(jSONObject2.optString("address_line1")), n8f.a(jSONObject2.optString("address_line2")), n8f.a(jSONObject2.optString("address_city")), n8f.a(jSONObject2.optString("address_state")), n8f.a(jSONObject2.optString("address_zip")), n8f.a(jSONObject2.optString("address_country")), p8f.a(n8f.a(jSONObject2.optString("brand"))), n8f.a(jSONObject2.optString("last4")), n8f.a(jSONObject2.optString("fingerprint")), p8f.b(n8f.a(jSONObject2.optString("funding"))), n8f.a(jSONObject2.optString("country")), n8f.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new op9(a, valueOf, je1Var, str2);
    }
}
