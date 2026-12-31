// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kcg {
    public static final kcg b;
    public ml0 a;

    static {
        kcg kcgVar = new kcg();
        kcgVar.a = null;
        b = kcgVar;
    }

    public static ml0 a(Context context) {
        ml0 ml0Var;
        kcg kcgVar = b;
        synchronized (kcgVar) {
            ml0Var = kcgVar.a;
            if (ml0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                ml0Var = new ml0(context, false);
                kcgVar.a = ml0Var;
            }
        }
        return ml0Var;
    }
}
