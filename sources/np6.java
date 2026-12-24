// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class np6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq6 b;

    public /* synthetic */ np6(eq6 eq6Var, byte b) {
        this.a = b;
        this.b = eq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        eq6 eq6Var = this.b;
        switch (b) {
            case 0:
                eq6Var.C0();
                break;
            case 1:
                dw5 dw5Var = eq6Var.J;
                if (dw5Var != null) {
                    eq6Var.I.h(dw5Var);
                    eq6Var.J = null;
                    break;
                }
                break;
            case 2:
                eq6Var.F0();
                break;
            case 3:
                eq6Var.getLocationController().o(0, eq6Var.p0, true);
                eq6Var.y = false;
                break;
            case 4:
                sc5 sc5Var = eq6Var.I;
                if (sc5Var != null) {
                    sc5Var.n(cn.M(70.0f), 0, cn.M(70.0f), eq6Var.w0());
                }
                if (!eq6Var.R.getRadiusSet()) {
                    double d = eq6Var.P;
                    aj4 aj4Var = eq6Var.O;
                    if (d > 0.0d) {
                        aj4Var.C(d);
                    } else if (aj4Var != null) {
                        aj4Var.z();
                        eq6Var.O = null;
                    }
                }
                eq6Var.R = null;
                break;
            case 5:
                eq6Var.L0();
                break;
            case 6:
                eq6Var.L0();
                break;
            default:
                cn.g3(new np6(eq6Var, b2));
                break;
        }
    }
}
