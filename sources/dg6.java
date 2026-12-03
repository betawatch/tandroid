// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug6 b;

    public /* synthetic */ dg6(ug6 ug6Var, byte b) {
        this.a = b;
        this.b = ug6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        ug6 ug6Var = this.b;
        switch (b) {
            case 0:
                ug6Var.u0();
                break;
            case 1:
                mn5 mn5Var = ug6Var.G;
                if (mn5Var != null) {
                    ug6Var.F.h(mn5Var);
                    ug6Var.G = null;
                    break;
                }
                break;
            case 2:
                ug6Var.x0();
                break;
            case 3:
                ug6Var.getLocationController().o(0, ug6Var.m0, true);
                ug6Var.y = false;
                break;
            case 4:
                g45 g45Var = ug6Var.F;
                if (g45Var != null) {
                    g45Var.n(ol.M(70.0f), 0, ol.M(70.0f), ug6Var.o0());
                }
                if (!ug6Var.O.getRadiusSet()) {
                    double d = ug6Var.M;
                    dm4 dm4Var = ug6Var.L;
                    if (d > 0.0d) {
                        dm4Var.C(d);
                    } else if (dm4Var != null) {
                        dm4Var.A();
                        ug6Var.L = null;
                    }
                }
                ug6Var.O = null;
                break;
            case 5:
                ug6Var.D0();
                break;
            case 6:
                ug6Var.D0();
                break;
            default:
                ol.d3(new dg6(ug6Var, b2));
                break;
        }
    }
}
