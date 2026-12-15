// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qe9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ se9 b;

    public /* synthetic */ qe9(se9 se9Var, byte b) {
        this.a = b;
        this.b = se9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        se9 se9Var = this.b;
        switch (b) {
            case 0:
                se9Var.s0 = false;
                se9Var.A0 = false;
                se9Var.w0 = SystemClock.elapsedRealtime();
                se9Var.v0 = true;
                se9Var.x0 = false;
                se9Var.K.c(false);
                se9Var.L.c(false);
                se9Var.M.c(false);
                ((nkb) se9Var.a).e(true);
                break;
            case 1:
                se9Var.R = System.currentTimeMillis();
                se9Var.S = 0L;
                se9Var.s0 = true;
                ((nkb) se9Var.a).a.K0.a(0L, true);
                break;
            case 2:
                if (!se9Var.s0 && !se9Var.b()) {
                    if (!((nkb) se9Var.a).a.Z()) {
                        se9Var.x0 = false;
                        se9Var.K.c(false);
                        se9Var.L.c(false);
                        se9Var.M.c(false);
                        break;
                    } else {
                        se9Var.A0 = true;
                        se9Var.B0 = true;
                        ((nkb) se9Var.a).f(new qe9(se9Var, (byte) 4), true);
                        break;
                    }
                }
                break;
            case 3:
                if (!se9Var.s0 && !se9Var.b()) {
                    skb skbVar = ((nkb) se9Var.a).a.C0;
                    if (skbVar != null) {
                        skbVar.toggleDual();
                    }
                    se9Var.d(360.0f);
                    se9Var.x0 = false;
                    se9Var.K.c(false);
                    se9Var.L.c(false);
                    se9Var.M.c(false);
                    break;
                }
                break;
            default:
                se9Var.R = System.currentTimeMillis();
                se9Var.s0 = true;
                re9 re9Var = se9Var.a;
                se9Var.S = 0L;
                ((nkb) re9Var).a.K0.a(0L, true);
                break;
        }
    }
}
