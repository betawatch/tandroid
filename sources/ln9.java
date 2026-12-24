// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ln9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nn9 b;

    public /* synthetic */ ln9(nn9 nn9Var, byte b) {
        this.a = b;
        this.b = nn9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nn9 nn9Var = this.b;
        switch (b) {
            case 0:
                nn9Var.v0 = false;
                nn9Var.D0 = false;
                nn9Var.z0 = SystemClock.elapsedRealtime();
                nn9Var.y0 = true;
                nn9Var.A0 = false;
                nn9Var.N.c(false);
                nn9Var.O.c(false);
                nn9Var.P.c(false);
                ((sub) nn9Var.a).e(true);
                break;
            case 1:
                nn9Var.U = System.currentTimeMillis();
                nn9Var.V = 0L;
                nn9Var.v0 = true;
                ((sub) nn9Var.a).a.N0.a(0L, true);
                break;
            case 2:
                if (!nn9Var.v0 && !nn9Var.b()) {
                    if (!((sub) nn9Var.a).a.Z()) {
                        nn9Var.A0 = false;
                        nn9Var.N.c(false);
                        nn9Var.O.c(false);
                        nn9Var.P.c(false);
                        break;
                    } else {
                        nn9Var.D0 = true;
                        nn9Var.E0 = true;
                        ((sub) nn9Var.a).f(new ln9(nn9Var, (byte) 4), true);
                        break;
                    }
                }
                break;
            case 3:
                if (!nn9Var.v0 && !nn9Var.b()) {
                    yub yubVar = ((sub) nn9Var.a).a.F0;
                    if (yubVar != null) {
                        yubVar.toggleDual();
                    }
                    nn9Var.d(360.0f);
                    nn9Var.A0 = false;
                    nn9Var.N.c(false);
                    nn9Var.O.c(false);
                    nn9Var.P.c(false);
                    break;
                }
                break;
            default:
                nn9Var.U = System.currentTimeMillis();
                nn9Var.v0 = true;
                mn9 mn9Var = nn9Var.a;
                nn9Var.V = 0L;
                ((sub) mn9Var).a.N0.a(0L, true);
                break;
        }
    }
}
