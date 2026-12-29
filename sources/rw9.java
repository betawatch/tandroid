// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class rw9 {
    public static final zd3 a;

    static {
        s36 s36Var = new s36();
        q90 q90Var = q90.a;
        s36Var.a(rw9.class, q90Var);
        s36Var.a(mc0.class, q90Var);
        a = new zd3((Object) s36Var, (byte) 21);
    }

    public static mc0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new mc0(string, string2, string3, string4, j);
    }
}
