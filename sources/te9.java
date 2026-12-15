// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class te9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ve9 b;

    public /* synthetic */ te9(ve9 ve9Var, byte b) {
        this.a = b;
        this.b = ve9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ve9 ve9Var = this.b;
        switch (b) {
            case 0:
                ve9Var.s0 = false;
                ve9Var.A0 = false;
                ve9Var.w0 = SystemClock.elapsedRealtime();
                ve9Var.v0 = true;
                ve9Var.x0 = false;
                ve9Var.K.c(false);
                ve9Var.L.c(false);
                ve9Var.M.c(false);
                ((ukb) ve9Var.a).e(true);
                break;
            case 1:
                ve9Var.R = System.currentTimeMillis();
                ve9Var.S = 0L;
                ve9Var.s0 = true;
                ((ukb) ve9Var.a).a.K0.a(0L, true);
                break;
            case 2:
                if (!ve9Var.s0 && !ve9Var.b()) {
                    if (!((ukb) ve9Var.a).a.Z()) {
                        ve9Var.x0 = false;
                        ve9Var.K.c(false);
                        ve9Var.L.c(false);
                        ve9Var.M.c(false);
                        break;
                    } else {
                        ve9Var.A0 = true;
                        ve9Var.B0 = true;
                        ((ukb) ve9Var.a).f(new te9(ve9Var, (byte) 4), true);
                        break;
                    }
                }
                break;
            case 3:
                if (!ve9Var.s0 && !ve9Var.b()) {
                    zkb zkbVar = ((ukb) ve9Var.a).a.C0;
                    if (zkbVar != null) {
                        zkbVar.toggleDual();
                    }
                    ve9Var.d(360.0f);
                    ve9Var.x0 = false;
                    ve9Var.K.c(false);
                    ve9Var.L.c(false);
                    ve9Var.M.c(false);
                    break;
                }
                break;
            default:
                ve9Var.R = System.currentTimeMillis();
                ve9Var.s0 = true;
                ue9 ue9Var = ve9Var.a;
                ve9Var.S = 0L;
                ((ukb) ue9Var).a.K0.a(0L, true);
                break;
        }
    }
}
