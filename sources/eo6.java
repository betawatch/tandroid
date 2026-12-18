// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vo6 b;

    public /* synthetic */ eo6(vo6 vo6Var, byte b) {
        this.a = b;
        this.b = vo6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        vo6 vo6Var = this.b;
        switch (b) {
            case 0:
                vo6Var.C0();
                break;
            case 1:
                wu5 wu5Var = vo6Var.J;
                if (wu5Var != null) {
                    vo6Var.I.h(wu5Var);
                    vo6Var.J = null;
                    break;
                }
                break;
            case 2:
                vo6Var.F0();
                break;
            case 3:
                vo6Var.getLocationController().o(0, vo6Var.p0, true);
                vo6Var.y = false;
                break;
            case 4:
                jb5 jb5Var = vo6Var.I;
                if (jb5Var != null) {
                    jb5Var.n(cm.M(70.0f), 0, cm.M(70.0f), vo6Var.v0());
                }
                if (!vo6Var.R.getRadiusSet()) {
                    double d = vo6Var.P;
                    bb4 bb4Var = vo6Var.O;
                    if (d > 0.0d) {
                        bb4Var.C(d);
                    } else if (bb4Var != null) {
                        bb4Var.A();
                        vo6Var.O = null;
                    }
                }
                vo6Var.R = null;
                break;
            case 5:
                vo6Var.L0();
                break;
            case 6:
                vo6Var.L0();
                break;
            default:
                cm.f3(new eo6(vo6Var, b2));
                break;
        }
    }
}
