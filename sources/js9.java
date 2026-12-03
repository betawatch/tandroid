// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class js9 {
    public static final bo4 a;

    static {
        q06 q06Var = new q06();
        l80 l80Var = l80.a;
        q06Var.a(js9.class, l80Var);
        q06Var.a(hb0.class, l80Var);
        a = new bo4((Object) q06Var, (byte) 10);
    }

    public static hb0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new hb0(string, string2, string3, string4, j);
    }
}
