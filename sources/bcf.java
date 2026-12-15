// default package

import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class bcf {
    public static ym9 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String a = haf.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(haf.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        ne1 ne1Var = new ne1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, haf.a(jSONObject2.optString("name")), haf.a(jSONObject2.optString("address_line1")), haf.a(jSONObject2.optString("address_line2")), haf.a(jSONObject2.optString("address_city")), haf.a(jSONObject2.optString("address_state")), haf.a(jSONObject2.optString("address_zip")), haf.a(jSONObject2.optString("address_country")), kaf.a(haf.a(jSONObject2.optString("brand"))), haf.a(jSONObject2.optString("last4")), haf.a(jSONObject2.optString("fingerprint")), kaf.b(haf.a(jSONObject2.optString("funding"))), haf.a(jSONObject2.optString("country")), haf.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new ym9(a, valueOf, ne1Var, str2);
    }
}
