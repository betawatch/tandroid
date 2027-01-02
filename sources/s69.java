// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class s69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u69 b;

    public /* synthetic */ s69(u69 u69Var, byte b) {
        this.a = b;
        this.b = u69Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u69 u69Var = this.b;
        switch (b) {
            case 0:
                u69Var.v0 = false;
                u69Var.D0 = false;
                u69Var.z0 = SystemClock.elapsedRealtime();
                u69Var.y0 = true;
                u69Var.A0 = false;
                u69Var.N.c(false);
                u69Var.O.c(false);
                u69Var.P.c(false);
                ((f8b) u69Var.a).e(true);
                break;
            case 1:
                u69Var.U = System.currentTimeMillis();
                u69Var.V = 0L;
                u69Var.v0 = true;
                ((f8b) u69Var.a).a.N0.a(0L, true);
                break;
            case 2:
                if (!u69Var.v0 && !u69Var.b()) {
                    if (!((f8b) u69Var.a).a.Z()) {
                        u69Var.A0 = false;
                        u69Var.N.c(false);
                        u69Var.O.c(false);
                        u69Var.P.c(false);
                        break;
                    } else {
                        u69Var.D0 = true;
                        u69Var.E0 = true;
                        ((f8b) u69Var.a).f(new s69(u69Var, (byte) 4), true);
                        break;
                    }
                }
                break;
            case 3:
                if (!u69Var.v0 && !u69Var.b()) {
                    k8b k8bVar = ((f8b) u69Var.a).a.F0;
                    if (k8bVar != null) {
                        k8bVar.toggleDual();
                    }
                    u69Var.d(360.0f);
                    u69Var.A0 = false;
                    u69Var.N.c(false);
                    u69Var.O.c(false);
                    u69Var.P.c(false);
                    break;
                }
                break;
            default:
                u69Var.U = System.currentTimeMillis();
                u69Var.v0 = true;
                t69 t69Var = u69Var.a;
                u69Var.V = 0L;
                ((f8b) t69Var).a.N0.a(0L, true);
                break;
        }
    }
}
