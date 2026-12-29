// default package

import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class c4i {
    public static cc7 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String a = t1i.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(t1i.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        qe1 qe1Var = new qe1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, t1i.a(jSONObject2.optString("name")), t1i.a(jSONObject2.optString("address_line1")), t1i.a(jSONObject2.optString("address_line2")), t1i.a(jSONObject2.optString("address_city")), t1i.a(jSONObject2.optString("address_state")), t1i.a(jSONObject2.optString("address_zip")), t1i.a(jSONObject2.optString("address_country")), v1i.a(t1i.a(jSONObject2.optString("brand"))), t1i.a(jSONObject2.optString("last4")), t1i.a(jSONObject2.optString("fingerprint")), v1i.b(t1i.a(jSONObject2.optString("funding"))), t1i.a(jSONObject2.optString("country")), t1i.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new cc7(a, valueOf, qe1Var, str2);
    }
}
