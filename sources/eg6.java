// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg6 b;

    public /* synthetic */ eg6(vg6 vg6Var, byte b) {
        this.a = b;
        this.b = vg6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        vg6 vg6Var = this.b;
        switch (b) {
            case 0:
                vg6Var.u0();
                break;
            case 1:
                nn5 nn5Var = vg6Var.G;
                if (nn5Var != null) {
                    vg6Var.F.h(nn5Var);
                    vg6Var.G = null;
                    break;
                }
                break;
            case 2:
                vg6Var.x0();
                break;
            case 3:
                vg6Var.getLocationController().o(0, vg6Var.m0, true);
                vg6Var.y = false;
                break;
            case 4:
                h45 h45Var = vg6Var.F;
                if (h45Var != null) {
                    h45Var.n(ol.M(70.0f), 0, ol.M(70.0f), vg6Var.o0());
                }
                if (!vg6Var.O.getRadiusSet()) {
                    double d = vg6Var.M;
                    em4 em4Var = vg6Var.L;
                    if (d > 0.0d) {
                        em4Var.C(d);
                    } else if (em4Var != null) {
                        em4Var.A();
                        vg6Var.L = null;
                    }
                }
                vg6Var.O = null;
                break;
            case 5:
                vg6Var.D0();
                break;
            case 6:
                vg6Var.D0();
                break;
            default:
                ol.d3(new eg6(vg6Var, b2));
                break;
        }
    }
}
