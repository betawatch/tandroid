// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg6 b;

    public /* synthetic */ hg6(vg6 vg6Var, byte b) {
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
                vg6Var.B0();
                break;
            case 1:
                bn5 bn5Var = vg6Var.J;
                if (bn5Var != null) {
                    vg6Var.I.h(bn5Var);
                    vg6Var.J = null;
                    break;
                }
                break;
            case 2:
                vg6Var.E0();
                break;
            case 3:
                vg6Var.getLocationController().o(0, vg6Var.p0, true);
                vg6Var.y = false;
                break;
            case 4:
                p55 p55Var = vg6Var.I;
                if (p55Var != null) {
                    p55Var.n(pm.M(70.0f), 0, pm.M(70.0f), vg6Var.v0());
                }
                if (!vg6Var.R.getRadiusSet()) {
                    double d = vg6Var.P;
                    oj3 oj3Var = vg6Var.O;
                    if (d > 0.0d) {
                        oj3Var.y(d);
                    } else if (oj3Var != null) {
                        oj3Var.t();
                        vg6Var.O = null;
                    }
                }
                vg6Var.R = null;
                break;
            case 5:
                vg6Var.L0();
                break;
            case 6:
                vg6Var.L0();
                break;
            default:
                pm.h3(new hg6(vg6Var, b2));
                break;
        }
    }
}
