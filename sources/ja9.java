// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ja9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ la9 b;

    public /* synthetic */ ja9(la9 la9Var, byte b) {
        this.a = b;
        this.b = la9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        la9 la9Var = this.b;
        switch (b) {
            case 0:
                la9Var.s0 = false;
                la9Var.A0 = false;
                la9Var.w0 = SystemClock.elapsedRealtime();
                la9Var.v0 = true;
                la9Var.x0 = false;
                la9Var.K.c(false);
                la9Var.L.c(false);
                la9Var.M.c(false);
                ((ufb) la9Var.a).e(true);
                break;
            case 1:
                la9Var.R = System.currentTimeMillis();
                la9Var.S = 0L;
                la9Var.s0 = true;
                ((ufb) la9Var.a).a.K0.a(0L, true);
                break;
            case 2:
                if (!la9Var.s0 && !la9Var.b()) {
                    if (!((ufb) la9Var.a).a.Z()) {
                        la9Var.x0 = false;
                        la9Var.K.c(false);
                        la9Var.L.c(false);
                        la9Var.M.c(false);
                        break;
                    } else {
                        la9Var.A0 = true;
                        la9Var.B0 = true;
                        ((ufb) la9Var.a).f(new ja9(la9Var, (byte) 4), true);
                        break;
                    }
                }
                break;
            case 3:
                if (!la9Var.s0 && !la9Var.b()) {
                    zfb zfbVar = ((ufb) la9Var.a).a.C0;
                    if (zfbVar != null) {
                        zfbVar.toggleDual();
                    }
                    la9Var.d(360.0f);
                    la9Var.x0 = false;
                    la9Var.K.c(false);
                    la9Var.L.c(false);
                    la9Var.M.c(false);
                    break;
                }
                break;
            default:
                la9Var.R = System.currentTimeMillis();
                la9Var.s0 = true;
                ka9 ka9Var = la9Var.a;
                la9Var.S = 0L;
                ((ufb) ka9Var).a.K0.a(0L, true);
                break;
        }
    }
}
