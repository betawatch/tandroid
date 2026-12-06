// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class sc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc9 b;

    public /* synthetic */ sc9(uc9 uc9Var, byte b) {
        this.a = b;
        this.b = uc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uc9 uc9Var = this.b;
        switch (b) {
            case 0:
                uc9Var.s0 = false;
                uc9Var.A0 = false;
                uc9Var.w0 = SystemClock.elapsedRealtime();
                uc9Var.v0 = true;
                uc9Var.x0 = false;
                uc9Var.K.c(false);
                uc9Var.L.c(false);
                uc9Var.M.c(false);
                ((kib) uc9Var.a).e(true);
                break;
            case 1:
                uc9Var.R = System.currentTimeMillis();
                uc9Var.S = 0L;
                uc9Var.s0 = true;
                ((kib) uc9Var.a).a.K0.a(0L, true);
                break;
            case 2:
                if (!uc9Var.s0 && !uc9Var.b()) {
                    if (!((kib) uc9Var.a).a.Z()) {
                        uc9Var.x0 = false;
                        uc9Var.K.c(false);
                        uc9Var.L.c(false);
                        uc9Var.M.c(false);
                        break;
                    } else {
                        uc9Var.A0 = true;
                        uc9Var.B0 = true;
                        ((kib) uc9Var.a).f(new sc9(uc9Var, (byte) 4), true);
                        break;
                    }
                }
                break;
            case 3:
                if (!uc9Var.s0 && !uc9Var.b()) {
                    pib pibVar = ((kib) uc9Var.a).a.C0;
                    if (pibVar != null) {
                        pibVar.toggleDual();
                    }
                    uc9Var.d(360.0f);
                    uc9Var.x0 = false;
                    uc9Var.K.c(false);
                    uc9Var.L.c(false);
                    uc9Var.M.c(false);
                    break;
                }
                break;
            default:
                uc9Var.R = System.currentTimeMillis();
                uc9Var.s0 = true;
                tc9 tc9Var = uc9Var.a;
                uc9Var.S = 0L;
                ((kib) tc9Var).a.K0.a(0L, true);
                break;
        }
    }
}
