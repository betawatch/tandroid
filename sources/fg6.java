// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg6 b;

    public /* synthetic */ fg6(wg6 wg6Var, byte b) {
        this.a = b;
        this.b = wg6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        wg6 wg6Var = this.b;
        switch (b) {
            case 0:
                wg6Var.u0();
                break;
            case 1:
                on5 on5Var = wg6Var.G;
                if (on5Var != null) {
                    wg6Var.F.h(on5Var);
                    wg6Var.G = null;
                    break;
                }
                break;
            case 2:
                wg6Var.x0();
                break;
            case 3:
                wg6Var.getLocationController().o(0, wg6Var.m0, true);
                wg6Var.y = false;
                break;
            case 4:
                i45 i45Var = wg6Var.F;
                if (i45Var != null) {
                    i45Var.n(pl.M(70.0f), 0, pl.M(70.0f), wg6Var.o0());
                }
                if (!wg6Var.O.getRadiusSet()) {
                    double d = wg6Var.M;
                    em4 em4Var = wg6Var.L;
                    if (d > 0.0d) {
                        em4Var.C(d);
                    } else if (em4Var != null) {
                        em4Var.A();
                        wg6Var.L = null;
                    }
                }
                wg6Var.O = null;
                break;
            case 5:
                wg6Var.D0();
                break;
            case 6:
                wg6Var.D0();
                break;
            default:
                pl.e3(new fg6(wg6Var, b2));
                break;
        }
    }
}
