// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class sp9 {
    public static final dj4 a;

    static {
        ry5 ry5Var = new ry5();
        o80 o80Var = o80.a;
        ry5Var.a(sp9.class, o80Var);
        ry5Var.a(kb0.class, o80Var);
        a = new dj4((Object) ry5Var, (byte) 10);
    }

    public static kb0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new kb0(string, string2, string3, string4, j);
    }
}
