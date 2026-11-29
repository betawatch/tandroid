// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k89 b;

    public /* synthetic */ h89(k89 k89Var, byte b) {
        this.a = b;
        this.b = k89Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k89 k89Var = this.b;
        switch (b) {
            case 0:
                k89Var.s0 = false;
                k89Var.A0 = false;
                k89Var.w0 = SystemClock.elapsedRealtime();
                k89Var.v0 = true;
                k89Var.x0 = false;
                k89Var.K.c(false);
                k89Var.L.c(false);
                k89Var.M.c(false);
                ((sdb) k89Var.a).e(true);
                break;
            case 1:
                k89Var.R = System.currentTimeMillis();
                k89Var.S = 0L;
                k89Var.s0 = true;
                ((sdb) k89Var.a).a.K0.a(0L, true);
                break;
            case 2:
                if (!k89Var.s0 && !k89Var.b()) {
                    if (!((sdb) k89Var.a).a.Z()) {
                        k89Var.x0 = false;
                        k89Var.K.c(false);
                        k89Var.L.c(false);
                        k89Var.M.c(false);
                        break;
                    } else {
                        k89Var.A0 = true;
                        k89Var.B0 = true;
                        ((sdb) k89Var.a).f(new h89(k89Var, (byte) 4), true);
                        break;
                    }
                }
                break;
            case 3:
                if (!k89Var.s0 && !k89Var.b()) {
                    xdb xdbVar = ((sdb) k89Var.a).a.C0;
                    if (xdbVar != null) {
                        xdbVar.toggleDual();
                    }
                    k89Var.d(360.0f);
                    k89Var.x0 = false;
                    k89Var.K.c(false);
                    k89Var.L.c(false);
                    k89Var.M.c(false);
                    break;
                }
                break;
            default:
                k89Var.R = System.currentTimeMillis();
                k89Var.s0 = true;
                i89 i89Var = k89Var.a;
                k89Var.S = 0L;
                ((sdb) i89Var).a.K0.a(0L, true);
                break;
        }
    }
}
