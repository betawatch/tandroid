// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class f4a {
    public static final bl3 a;

    static {
        o96 o96Var = new o96();
        ga0 ga0Var = ga0.a;
        o96Var.c(f4a.class, ga0Var);
        o96Var.c(cd0.class, ga0Var);
        a = new bl3((Object) o96Var, (byte) 14);
    }

    public static cd0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new cd0(string, string2, string3, string4, j);
    }
}
