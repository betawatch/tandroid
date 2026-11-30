// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c89 b;

    public /* synthetic */ a89(c89 c89Var, byte b) {
        this.a = b;
        this.b = c89Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c89 c89Var = this.b;
        switch (b) {
            case 0:
                c89Var.s0 = false;
                c89Var.A0 = false;
                c89Var.w0 = SystemClock.elapsedRealtime();
                c89Var.v0 = true;
                c89Var.x0 = false;
                c89Var.K.c(false);
                c89Var.L.c(false);
                c89Var.M.c(false);
                ((jdb) c89Var.a).e(true);
                break;
            case 1:
                c89Var.R = System.currentTimeMillis();
                c89Var.S = 0L;
                c89Var.s0 = true;
                ((jdb) c89Var.a).a.K0.a(0L, true);
                break;
            case 2:
                if (!c89Var.s0 && !c89Var.b()) {
                    if (!((jdb) c89Var.a).a.Z()) {
                        c89Var.x0 = false;
                        c89Var.K.c(false);
                        c89Var.L.c(false);
                        c89Var.M.c(false);
                        break;
                    } else {
                        c89Var.A0 = true;
                        c89Var.B0 = true;
                        ((jdb) c89Var.a).f(new a89(c89Var, (byte) 4), true);
                        break;
                    }
                }
                break;
            case 3:
                if (!c89Var.s0 && !c89Var.b()) {
                    odb odbVar = ((jdb) c89Var.a).a.C0;
                    if (odbVar != null) {
                        odbVar.toggleDual();
                    }
                    c89Var.d(360.0f);
                    c89Var.x0 = false;
                    c89Var.K.c(false);
                    c89Var.L.c(false);
                    c89Var.M.c(false);
                    break;
                }
                break;
            default:
                c89Var.R = System.currentTimeMillis();
                c89Var.s0 = true;
                b89 b89Var = c89Var.a;
                c89Var.S = 0L;
                ((jdb) b89Var).a.K0.a(0L, true);
                break;
        }
    }
}
