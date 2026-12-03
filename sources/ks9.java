// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class ks9 {
    public static final co4 a;

    static {
        r06 r06Var = new r06();
        l80 l80Var = l80.a;
        r06Var.a(ks9.class, l80Var);
        r06Var.a(hb0.class, l80Var);
        a = new co4((Object) r06Var, (byte) 10);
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
