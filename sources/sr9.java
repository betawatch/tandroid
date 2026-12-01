// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class sr9 {
    public static final uh4 a;

    static {
        xz5 xz5Var = new xz5();
        y70 y70Var = y70.a;
        xz5Var.a(sr9.class, y70Var);
        xz5Var.a(ua0.class, y70Var);
        a = new uh4((Object) xz5Var, (byte) 12);
    }

    public static ua0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new ua0(string, string2, string3, string4, j);
    }
}
