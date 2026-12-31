// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ia9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ka9 b;

    public /* synthetic */ ia9(ka9 ka9Var, byte b) {
        this.a = b;
        this.b = ka9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ka9 ka9Var = this.b;
        switch (b) {
            case 0:
                ka9Var.v0 = false;
                ka9Var.D0 = false;
                ka9Var.z0 = SystemClock.elapsedRealtime();
                ka9Var.y0 = true;
                ka9Var.A0 = false;
                ka9Var.N.c(false);
                ka9Var.O.c(false);
                ka9Var.P.c(false);
                ((odb) ka9Var.a).e(true);
                break;
            case 1:
                ka9Var.U = System.currentTimeMillis();
                ka9Var.V = 0L;
                ka9Var.v0 = true;
                ((odb) ka9Var.a).a.N0.a(0L, true);
                break;
            case 2:
                if (!ka9Var.v0 && !ka9Var.b()) {
                    if (!((odb) ka9Var.a).a.Z()) {
                        ka9Var.A0 = false;
                        ka9Var.N.c(false);
                        ka9Var.O.c(false);
                        ka9Var.P.c(false);
                        break;
                    } else {
                        ka9Var.D0 = true;
                        ka9Var.E0 = true;
                        ((odb) ka9Var.a).f(new ia9(ka9Var, (byte) 4), true);
                        break;
                    }
                }
                break;
            case 3:
                if (!ka9Var.v0 && !ka9Var.b()) {
                    tdb tdbVar = ((odb) ka9Var.a).a.F0;
                    if (tdbVar != null) {
                        tdbVar.toggleDual();
                    }
                    ka9Var.d(360.0f);
                    ka9Var.A0 = false;
                    ka9Var.N.c(false);
                    ka9Var.O.c(false);
                    ka9Var.P.c(false);
                    break;
                }
                break;
            default:
                ka9Var.U = System.currentTimeMillis();
                ka9Var.v0 = true;
                ja9 ja9Var = ka9Var.a;
                ka9Var.V = 0L;
                ((odb) ja9Var).a.N0.a(0L, true);
                break;
        }
    }
}
