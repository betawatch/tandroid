// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg9 b;

    public /* synthetic */ rg9(tg9 tg9Var, byte b) {
        this.a = b;
        this.b = tg9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tg9 tg9Var = this.b;
        switch (b) {
            case 0:
                tg9Var.s0 = false;
                tg9Var.A0 = false;
                tg9Var.w0 = SystemClock.elapsedRealtime();
                tg9Var.v0 = true;
                tg9Var.x0 = false;
                tg9Var.K.c(false);
                tg9Var.L.c(false);
                tg9Var.M.c(false);
                ((xmb) tg9Var.a).e(true);
                break;
            case 1:
                tg9Var.R = System.currentTimeMillis();
                tg9Var.S = 0L;
                tg9Var.s0 = true;
                ((xmb) tg9Var.a).a.K0.a(0L, true);
                break;
            case 2:
                if (!tg9Var.s0 && !tg9Var.b()) {
                    if (!((xmb) tg9Var.a).a.Z()) {
                        tg9Var.x0 = false;
                        tg9Var.K.c(false);
                        tg9Var.L.c(false);
                        tg9Var.M.c(false);
                        break;
                    } else {
                        tg9Var.A0 = true;
                        tg9Var.B0 = true;
                        ((xmb) tg9Var.a).f(new rg9(tg9Var, (byte) 4), true);
                        break;
                    }
                }
                break;
            case 3:
                if (!tg9Var.s0 && !tg9Var.b()) {
                    cnb cnbVar = ((xmb) tg9Var.a).a.C0;
                    if (cnbVar != null) {
                        cnbVar.toggleDual();
                    }
                    tg9Var.d(360.0f);
                    tg9Var.x0 = false;
                    tg9Var.K.c(false);
                    tg9Var.L.c(false);
                    tg9Var.M.c(false);
                    break;
                }
                break;
            default:
                tg9Var.R = System.currentTimeMillis();
                tg9Var.s0 = true;
                sg9 sg9Var = tg9Var.a;
                tg9Var.S = 0L;
                ((xmb) sg9Var).a.K0.a(0L, true);
                break;
        }
    }
}
