// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class lm9 {
    public static final kg4 a;

    static {
        fy5 fy5Var = new fy5();
        k90 k90Var = k90.a;
        fy5Var.a(lm9.class, k90Var);
        fy5Var.a(gc0.class, k90Var);
        a = new kg4(fy5Var);
    }

    public static gc0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new gc0(string, string2, string3, string4, j);
    }
}
