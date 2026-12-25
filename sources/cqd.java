// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cqd {
    public static final cqd b;
    public zl0 a;

    static {
        cqd cqdVar = new cqd();
        cqdVar.a = null;
        b = cqdVar;
    }

    public static zl0 a(Context context) {
        zl0 zl0Var;
        cqd cqdVar = b;
        synchronized (cqdVar) {
            zl0Var = cqdVar.a;
            if (zl0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                zl0Var = new zl0(context, false);
                cqdVar.a = zl0Var;
            }
        }
        return zl0Var;
    }
}
