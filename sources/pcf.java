// default package

import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class pcf {
    public static en9 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String a = vaf.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(vaf.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        ne1 ne1Var = new ne1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, vaf.a(jSONObject2.optString("name")), vaf.a(jSONObject2.optString("address_line1")), vaf.a(jSONObject2.optString("address_line2")), vaf.a(jSONObject2.optString("address_city")), vaf.a(jSONObject2.optString("address_state")), vaf.a(jSONObject2.optString("address_zip")), vaf.a(jSONObject2.optString("address_country")), yaf.a(vaf.a(jSONObject2.optString("brand"))), vaf.a(jSONObject2.optString("last4")), vaf.a(jSONObject2.optString("fingerprint")), yaf.b(vaf.a(jSONObject2.optString("funding"))), vaf.a(jSONObject2.optString("country")), vaf.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new en9(a, valueOf, ne1Var, str2);
    }
}
