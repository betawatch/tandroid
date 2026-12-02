// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ka9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ma9 b;

    public /* synthetic */ ka9(ma9 ma9Var, byte b) {
        this.a = b;
        this.b = ma9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ma9 ma9Var = this.b;
        switch (b) {
            case 0:
                ma9Var.s0 = false;
                ma9Var.A0 = false;
                ma9Var.w0 = SystemClock.elapsedRealtime();
                ma9Var.v0 = true;
                ma9Var.x0 = false;
                ma9Var.K.c(false);
                ma9Var.L.c(false);
                ma9Var.M.c(false);
                ((vfb) ma9Var.a).e(true);
                break;
            case 1:
                ma9Var.R = System.currentTimeMillis();
                ma9Var.S = 0L;
                ma9Var.s0 = true;
                ((vfb) ma9Var.a).a.K0.a(0L, true);
                break;
            case 2:
                if (!ma9Var.s0 && !ma9Var.b()) {
                    if (!((vfb) ma9Var.a).a.Z()) {
                        ma9Var.x0 = false;
                        ma9Var.K.c(false);
                        ma9Var.L.c(false);
                        ma9Var.M.c(false);
                        break;
                    } else {
                        ma9Var.A0 = true;
                        ma9Var.B0 = true;
                        ((vfb) ma9Var.a).f(new ka9(ma9Var, (byte) 4), true);
                        break;
                    }
                }
                break;
            case 3:
                if (!ma9Var.s0 && !ma9Var.b()) {
                    agb agbVar = ((vfb) ma9Var.a).a.C0;
                    if (agbVar != null) {
                        agbVar.toggleDual();
                    }
                    ma9Var.d(360.0f);
                    ma9Var.x0 = false;
                    ma9Var.K.c(false);
                    ma9Var.L.c(false);
                    ma9Var.M.c(false);
                    break;
                }
                break;
            default:
                ma9Var.R = System.currentTimeMillis();
                ma9Var.s0 = true;
                la9 la9Var = ma9Var.a;
                ma9Var.S = 0L;
                ((vfb) la9Var).a.K0.a(0L, true);
                break;
        }
    }
}
