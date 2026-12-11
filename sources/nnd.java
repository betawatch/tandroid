// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class nnd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jod b;

    public /* synthetic */ nnd(jod jodVar, byte b) {
        this.a = b;
        this.b = jodVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jod jodVar = this.b;
        switch (b) {
            case 0:
                sxa sxaVar = jodVar.e;
                r17 r17Var = (r17) sxaVar.c;
                if (r17Var == null) {
                    r17Var = r17.d((Context) sxaVar.b);
                    sxaVar.c = r17Var;
                }
                r17Var.h(jodVar);
                break;
            default:
                jodVar.n();
                break;
        }
    }
}
