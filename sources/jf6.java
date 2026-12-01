// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ag6 b;

    public /* synthetic */ jf6(ag6 ag6Var, byte b) {
        this.a = b;
        this.b = ag6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        ag6 ag6Var = this.b;
        switch (b) {
            case 0:
                ag6Var.u0();
                break;
            case 1:
                sm5 sm5Var = ag6Var.G;
                if (sm5Var != null) {
                    ag6Var.F.h(sm5Var);
                    ag6Var.G = null;
                    break;
                }
                break;
            case 2:
                ag6Var.x0();
                break;
            case 3:
                ag6Var.getLocationController().o(0, ag6Var.m0, true);
                ag6Var.y = false;
                break;
            case 4:
                m35 m35Var = ag6Var.F;
                if (m35Var != null) {
                    m35Var.n(gl.M(70.0f), 0, gl.M(70.0f), ag6Var.o0());
                }
                if (!ag6Var.O.getRadiusSet()) {
                    double d = ag6Var.M;
                    jl4 jl4Var = ag6Var.L;
                    if (d > 0.0d) {
                        jl4Var.C(d);
                    } else if (jl4Var != null) {
                        jl4Var.z();
                        ag6Var.L = null;
                    }
                }
                ag6Var.O = null;
                break;
            case 5:
                ag6Var.D0();
                break;
            case 6:
                ag6Var.D0();
                break;
            default:
                gl.d3(new jf6(ag6Var, b2));
                break;
        }
    }
}
