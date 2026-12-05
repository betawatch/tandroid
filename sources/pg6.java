// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gh6 b;

    public /* synthetic */ pg6(gh6 gh6Var, byte b) {
        this.a = b;
        this.b = gh6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        gh6 gh6Var = this.b;
        switch (b) {
            case 0:
                gh6Var.u0();
                break;
            case 1:
                vn5 vn5Var = gh6Var.G;
                if (vn5Var != null) {
                    gh6Var.F.h(vn5Var);
                    gh6Var.G = null;
                    break;
                }
                break;
            case 2:
                gh6Var.x0();
                break;
            case 3:
                gh6Var.getLocationController().o(0, gh6Var.m0, true);
                gh6Var.y = false;
                break;
            case 4:
                q45 q45Var = gh6Var.F;
                if (q45Var != null) {
                    q45Var.n(pl.M(70.0f), 0, pl.M(70.0f), gh6Var.o0());
                }
                if (!gh6Var.O.getRadiusSet()) {
                    double d = gh6Var.M;
                    nm4 nm4Var = gh6Var.L;
                    if (d > 0.0d) {
                        nm4Var.C(d);
                    } else if (nm4Var != null) {
                        nm4Var.A();
                        gh6Var.L = null;
                    }
                }
                gh6Var.O = null;
                break;
            case 5:
                gh6Var.D0();
                break;
            case 6:
                gh6Var.D0();
                break;
            default:
                pl.e3(new pg6(gh6Var, b2));
                break;
        }
    }
}
