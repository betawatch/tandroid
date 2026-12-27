// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class g3a {
    public static final al3 a;

    static {
        m96 m96Var = new m96();
        ga0 ga0Var = ga0.a;
        m96Var.c(g3a.class, ga0Var);
        m96Var.c(cd0.class, ga0Var);
        a = new al3((Object) m96Var, (byte) 14);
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
