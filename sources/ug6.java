// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lh6 b;

    public /* synthetic */ ug6(lh6 lh6Var, byte b) {
        this.a = b;
        this.b = lh6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        lh6 lh6Var = this.b;
        switch (b) {
            case 0:
                lh6Var.u0();
                break;
            case 1:
                bo5 bo5Var = lh6Var.G;
                if (bo5Var != null) {
                    lh6Var.F.h(bo5Var);
                    lh6Var.G = null;
                    break;
                }
                break;
            case 2:
                lh6Var.x0();
                break;
            case 3:
                lh6Var.getLocationController().o(0, lh6Var.m0, true);
                lh6Var.y = false;
                break;
            case 4:
                w45 w45Var = lh6Var.F;
                if (w45Var != null) {
                    w45Var.n(ul.M(70.0f), 0, ul.M(70.0f), lh6Var.o0());
                }
                if (!lh6Var.O.getRadiusSet()) {
                    double d = lh6Var.M;
                    xp4 xp4Var = lh6Var.L;
                    if (d > 0.0d) {
                        xp4Var.I(d);
                    } else if (xp4Var != null) {
                        xp4Var.C();
                        lh6Var.L = null;
                    }
                }
                lh6Var.O = null;
                break;
            case 5:
                lh6Var.D0();
                break;
            case 6:
                lh6Var.D0();
                break;
            default:
                ul.e3(new ug6(lh6Var, b2));
                break;
        }
    }
}
