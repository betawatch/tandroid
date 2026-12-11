// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class od9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qd9 b;

    public /* synthetic */ od9(qd9 qd9Var, byte b) {
        this.a = b;
        this.b = qd9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qd9 qd9Var = this.b;
        switch (b) {
            case 0:
                qd9Var.s0 = false;
                qd9Var.A0 = false;
                qd9Var.w0 = SystemClock.elapsedRealtime();
                qd9Var.v0 = true;
                qd9Var.x0 = false;
                qd9Var.K.c(false);
                qd9Var.L.c(false);
                qd9Var.M.c(false);
                ((bjb) qd9Var.a).e(true);
                break;
            case 1:
                qd9Var.R = System.currentTimeMillis();
                qd9Var.S = 0L;
                qd9Var.s0 = true;
                ((bjb) qd9Var.a).a.K0.a(0L, true);
                break;
            case 2:
                if (!qd9Var.s0 && !qd9Var.b()) {
                    if (!((bjb) qd9Var.a).a.Z()) {
                        qd9Var.x0 = false;
                        qd9Var.K.c(false);
                        qd9Var.L.c(false);
                        qd9Var.M.c(false);
                        break;
                    } else {
                        qd9Var.A0 = true;
                        qd9Var.B0 = true;
                        ((bjb) qd9Var.a).f(new od9(qd9Var, (byte) 4), true);
                        break;
                    }
                }
                break;
            case 3:
                if (!qd9Var.s0 && !qd9Var.b()) {
                    gjb gjbVar = ((bjb) qd9Var.a).a.C0;
                    if (gjbVar != null) {
                        gjbVar.toggleDual();
                    }
                    qd9Var.d(360.0f);
                    qd9Var.x0 = false;
                    qd9Var.K.c(false);
                    qd9Var.L.c(false);
                    qd9Var.M.c(false);
                    break;
                }
                break;
            default:
                qd9Var.R = System.currentTimeMillis();
                qd9Var.s0 = true;
                pd9 pd9Var = qd9Var.a;
                qd9Var.S = 0L;
                ((bjb) pd9Var).a.K0.a(0L, true);
                break;
        }
    }
}
