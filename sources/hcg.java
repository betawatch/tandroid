// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hcg {
    public static final hcg b;
    public m13 a;

    static {
        hcg hcgVar = new hcg();
        hcgVar.a = null;
        b = hcgVar;
    }

    public static m13 a(Context context) {
        m13 m13Var;
        hcg hcgVar = b;
        synchronized (hcgVar) {
            m13Var = hcgVar.a;
            if (m13Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                m13Var = new m13(context, false);
                hcgVar.a = m13Var;
            }
        }
        return m13Var;
    }
}
