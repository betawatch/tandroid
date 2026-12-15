// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class uv9 {
    public static final ul4 a;

    static {
        f36 f36Var = new f36();
        x80 x80Var = x80.a;
        f36Var.a(uv9.class, x80Var);
        f36Var.a(tb0.class, x80Var);
        a = new ul4((Object) f36Var, (byte) 12);
    }

    public static tb0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new tb0(string, string2, string3, string4, j);
    }
}
