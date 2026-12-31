// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class sq9 {
    public static final bn3 a;

    static {
        h06 h06Var = new h06();
        l90 l90Var = l90.a;
        h06Var.a(sq9.class, l90Var);
        h06Var.a(hc0.class, l90Var);
        a = new bn3((Object) h06Var, (byte) 14);
    }

    public static hc0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new hc0(string, string2, string3, string4, j);
    }
}
