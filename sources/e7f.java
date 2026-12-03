// default package

import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class e7f {
    public static ys9 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String a = d6f.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(d6f.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        zd1 zd1Var = new zd1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, d6f.a(jSONObject2.optString("name")), d6f.a(jSONObject2.optString("address_line1")), d6f.a(jSONObject2.optString("address_line2")), d6f.a(jSONObject2.optString("address_city")), d6f.a(jSONObject2.optString("address_state")), d6f.a(jSONObject2.optString("address_zip")), d6f.a(jSONObject2.optString("address_country")), h6f.a(d6f.a(jSONObject2.optString("brand"))), d6f.a(jSONObject2.optString("last4")), d6f.a(jSONObject2.optString("fingerprint")), h6f.b(d6f.a(jSONObject2.optString("funding"))), d6f.a(jSONObject2.optString("country")), d6f.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new ys9(a, valueOf, zd1Var, str2);
    }
}
