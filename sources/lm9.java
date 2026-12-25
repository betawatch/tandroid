// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class lm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm9 b;

    public /* synthetic */ lm9(nm9 nm9Var, byte b) {
        this.a = b;
        this.b = nm9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nm9 nm9Var = this.b;
        switch (b) {
            case 0:
                nm9Var.v0 = false;
                nm9Var.D0 = false;
                nm9Var.z0 = SystemClock.elapsedRealtime();
                nm9Var.y0 = true;
                nm9Var.A0 = false;
                nm9Var.N.c(false);
                nm9Var.O.c(false);
                nm9Var.P.c(false);
                ((utb) nm9Var.a).e(true);
                break;
            case 1:
                nm9Var.U = System.currentTimeMillis();
                nm9Var.V = 0L;
                nm9Var.v0 = true;
                ((utb) nm9Var.a).a.N0.a(0L, true);
                break;
            case 2:
                if (!nm9Var.v0 && !nm9Var.b()) {
                    if (!((utb) nm9Var.a).a.Z()) {
                        nm9Var.A0 = false;
                        nm9Var.N.c(false);
                        nm9Var.O.c(false);
                        nm9Var.P.c(false);
                        break;
                    } else {
                        nm9Var.D0 = true;
                        nm9Var.E0 = true;
                        ((utb) nm9Var.a).f(new lm9(nm9Var, (byte) 4), true);
                        break;
                    }
                }
                break;
            case 3:
                if (!nm9Var.v0 && !nm9Var.b()) {
                    ztb ztbVar = ((utb) nm9Var.a).a.F0;
                    if (ztbVar != null) {
                        ztbVar.toggleDual();
                    }
                    nm9Var.d(360.0f);
                    nm9Var.A0 = false;
                    nm9Var.N.c(false);
                    nm9Var.O.c(false);
                    nm9Var.P.c(false);
                    break;
                }
                break;
            default:
                nm9Var.U = System.currentTimeMillis();
                nm9Var.v0 = true;
                mm9 mm9Var = nm9Var.a;
                nm9Var.V = 0L;
                ((utb) mm9Var).a.N0.a(0L, true);
                break;
        }
    }
}
