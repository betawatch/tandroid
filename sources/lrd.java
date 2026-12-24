// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class lrd {
    public static final lrd b;
    public zl0 a;

    static {
        lrd lrdVar = new lrd();
        lrdVar.a = null;
        b = lrdVar;
    }

    public static zl0 a(Context context) {
        zl0 zl0Var;
        lrd lrdVar = b;
        synchronized (lrdVar) {
            zl0Var = lrdVar.a;
            if (zl0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                zl0Var = new zl0(context, false);
                lrdVar.a = zl0Var;
            }
        }
        return zl0Var;
    }
}
