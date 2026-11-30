// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd6 b;

    public /* synthetic */ hd6(yd6 yd6Var, byte b) {
        this.a = b;
        this.b = yd6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        yd6 yd6Var = this.b;
        switch (b) {
            case 0:
                yd6Var.s0();
                break;
            case 1:
                rk5 rk5Var = yd6Var.G;
                if (rk5Var != null) {
                    yd6Var.F.h(rk5Var);
                    yd6Var.G = null;
                    break;
                }
                break;
            case 2:
                yd6Var.w0();
                break;
            case 3:
                yd6Var.getLocationController().o(0, yd6Var.m0, true);
                yd6Var.y = false;
                break;
            case 4:
                u15 u15Var = yd6Var.F;
                if (u15Var != null) {
                    u15Var.n(gl.M(70.0f), 0, gl.M(70.0f), yd6Var.m0());
                }
                if (!yd6Var.O.getRadiusSet()) {
                    double d = yd6Var.M;
                    vn4 vn4Var = yd6Var.L;
                    if (d > 0.0d) {
                        vn4Var.R0(d);
                    } else if (vn4Var != null) {
                        vn4Var.H0();
                        yd6Var.L = null;
                    }
                }
                yd6Var.O = null;
                break;
            case 5:
                yd6Var.C0();
                break;
            case 6:
                yd6Var.C0();
                break;
            default:
                gl.d3(new hd6(yd6Var, b2));
                break;
        }
    }
}
