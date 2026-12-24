// default package

import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class aqf {
    public static xh8 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String a = ynf.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(ynf.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        eg1 eg1Var = new eg1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, ynf.a(jSONObject2.optString("name")), ynf.a(jSONObject2.optString("address_line1")), ynf.a(jSONObject2.optString("address_line2")), ynf.a(jSONObject2.optString("address_city")), ynf.a(jSONObject2.optString("address_state")), ynf.a(jSONObject2.optString("address_zip")), ynf.a(jSONObject2.optString("address_country")), aof.a(ynf.a(jSONObject2.optString("brand"))), ynf.a(jSONObject2.optString("last4")), ynf.a(jSONObject2.optString("fingerprint")), aof.b(ynf.a(jSONObject2.optString("funding"))), ynf.a(jSONObject2.optString("country")), ynf.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new xh8(a, valueOf, eg1Var, str2);
    }
}
