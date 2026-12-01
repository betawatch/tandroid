// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bg6 b;

    public /* synthetic */ kf6(bg6 bg6Var, byte b) {
        this.a = b;
        this.b = bg6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        bg6 bg6Var = this.b;
        switch (b) {
            case 0:
                bg6Var.t0();
                break;
            case 1:
                tm5 tm5Var = bg6Var.G;
                if (tm5Var != null) {
                    bg6Var.F.h(tm5Var);
                    bg6Var.G = null;
                    break;
                }
                break;
            case 2:
                bg6Var.w0();
                break;
            case 3:
                bg6Var.getLocationController().o(0, bg6Var.m0, true);
                bg6Var.y = false;
                break;
            case 4:
                n35 n35Var = bg6Var.F;
                if (n35Var != null) {
                    n35Var.n(gl.M(70.0f), 0, gl.M(70.0f), bg6Var.n0());
                }
                if (!bg6Var.O.getRadiusSet()) {
                    double d = bg6Var.M;
                    jl4 jl4Var = bg6Var.L;
                    if (d > 0.0d) {
                        jl4Var.C(d);
                    } else if (jl4Var != null) {
                        jl4Var.z();
                        bg6Var.L = null;
                    }
                }
                bg6Var.O = null;
                break;
            case 5:
                bg6Var.C0();
                break;
            case 6:
                bg6Var.C0();
                break;
            default:
                gl.d3(new kf6(bg6Var, b2));
                break;
        }
    }
}
