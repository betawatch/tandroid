// default package

import java.util.Date;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class gei {
    public static lu6 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String a = pbi.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        String str2 = "card".equals(pbi.a(jSONObject.getString(TeXSymbolParser.TYPE_ATTR))) ? "card" : null;
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        vd1 vd1Var = new vd1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, pbi.a(jSONObject2.optString("name")), pbi.a(jSONObject2.optString("address_line1")), pbi.a(jSONObject2.optString("address_line2")), pbi.a(jSONObject2.optString("address_city")), pbi.a(jSONObject2.optString("address_state")), pbi.a(jSONObject2.optString("address_zip")), pbi.a(jSONObject2.optString("address_country")), sbi.a(pbi.a(jSONObject2.optString("brand"))), pbi.a(jSONObject2.optString("last4")), pbi.a(jSONObject2.optString("fingerprint")), sbi.b(pbi.a(jSONObject2.optString("funding"))), pbi.a(jSONObject2.optString("country")), pbi.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new lu6(a, valueOf, vd1Var, str2);
    }
}
