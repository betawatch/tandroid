// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class me6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df6 b;

    public /* synthetic */ me6(df6 df6Var, byte b) {
        this.a = b;
        this.b = df6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        df6 df6Var = this.b;
        switch (b) {
            case 0:
                df6Var.t0();
                break;
            case 1:
                vl5 vl5Var = df6Var.G;
                if (vl5Var != null) {
                    df6Var.F.h(vl5Var);
                    df6Var.G = null;
                    break;
                }
                break;
            case 2:
                df6Var.w0();
                break;
            case 3:
                df6Var.getLocationController().o(0, df6Var.m0, true);
                df6Var.y = false;
                break;
            case 4:
                p25 p25Var = df6Var.F;
                if (p25Var != null) {
                    p25Var.n(hl.M(70.0f), 0, hl.M(70.0f), df6Var.n0());
                }
                if (!df6Var.O.getRadiusSet()) {
                    double d = df6Var.M;
                    ao4 ao4Var = df6Var.L;
                    if (d > 0.0d) {
                        ao4Var.L0(d);
                    } else if (ao4Var != null) {
                        ao4Var.D0();
                        df6Var.L = null;
                    }
                }
                df6Var.O = null;
                break;
            case 5:
                df6Var.C0();
                break;
            case 6:
                df6Var.C0();
                break;
            default:
                hl.d3(new me6(df6Var, b2));
                break;
        }
    }
}
