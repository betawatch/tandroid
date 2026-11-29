// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ce6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te6 b;

    public /* synthetic */ ce6(te6 te6Var, byte b) {
        this.a = b;
        this.b = te6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        te6 te6Var = this.b;
        switch (b) {
            case 0:
                te6Var.u0();
                break;
            case 1:
                ml5 ml5Var = te6Var.G;
                if (ml5Var != null) {
                    te6Var.F.h(ml5Var);
                    te6Var.G = null;
                    break;
                }
                break;
            case 2:
                te6Var.x0();
                break;
            case 3:
                te6Var.getLocationController().o(0, te6Var.m0, true);
                te6Var.y = false;
                break;
            case 4:
                p25 p25Var = te6Var.F;
                if (p25Var != null) {
                    p25Var.n(hm.L(70.0f), 0, hm.L(70.0f), te6Var.o0());
                }
                if (!te6Var.O.getRadiusSet()) {
                    double d = te6Var.M;
                    pk4 pk4Var = te6Var.L;
                    if (d > 0.0d) {
                        pk4Var.A(d);
                    } else if (pk4Var != null) {
                        pk4Var.y();
                        te6Var.L = null;
                    }
                }
                te6Var.O = null;
                break;
            case 5:
                te6Var.D0();
                break;
            case 6:
                te6Var.D0();
                break;
            default:
                hm.c3(new ce6(te6Var, b2));
                break;
        }
    }
}
