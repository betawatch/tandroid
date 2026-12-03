// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ db9 b;

    public /* synthetic */ bb9(db9 db9Var, byte b) {
        this.a = b;
        this.b = db9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        db9 db9Var = this.b;
        switch (b) {
            case 0:
                db9Var.s0 = false;
                db9Var.A0 = false;
                db9Var.w0 = SystemClock.elapsedRealtime();
                db9Var.v0 = true;
                db9Var.x0 = false;
                db9Var.K.c(false);
                db9Var.L.c(false);
                db9Var.M.c(false);
                ((ngb) db9Var.a).e(true);
                break;
            case 1:
                db9Var.R = System.currentTimeMillis();
                db9Var.S = 0L;
                db9Var.s0 = true;
                ((ngb) db9Var.a).a.K0.a(0L, true);
                break;
            case 2:
                if (!db9Var.s0 && !db9Var.b()) {
                    if (!((ngb) db9Var.a).a.Z()) {
                        db9Var.x0 = false;
                        db9Var.K.c(false);
                        db9Var.L.c(false);
                        db9Var.M.c(false);
                        break;
                    } else {
                        db9Var.A0 = true;
                        db9Var.B0 = true;
                        ((ngb) db9Var.a).f(new bb9(db9Var, (byte) 4), true);
                        break;
                    }
                }
                break;
            case 3:
                if (!db9Var.s0 && !db9Var.b()) {
                    sgb sgbVar = ((ngb) db9Var.a).a.C0;
                    if (sgbVar != null) {
                        sgbVar.toggleDual();
                    }
                    db9Var.d(360.0f);
                    db9Var.x0 = false;
                    db9Var.K.c(false);
                    db9Var.L.c(false);
                    db9Var.M.c(false);
                    break;
                }
                break;
            default:
                db9Var.R = System.currentTimeMillis();
                db9Var.s0 = true;
                cb9 cb9Var = db9Var.a;
                db9Var.S = 0L;
                ((ngb) cb9Var).a.K0.a(0L, true);
                break;
        }
    }
}
