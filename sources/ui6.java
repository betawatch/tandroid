// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj6 b;

    public /* synthetic */ ui6(lj6 lj6Var, byte b) {
        this.a = b;
        this.b = lj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        lj6 lj6Var = this.b;
        switch (b) {
            case 0:
                lj6Var.v0();
                break;
            case 1:
                zp5 zp5Var = lj6Var.G;
                if (zp5Var != null) {
                    lj6Var.F.h(zp5Var);
                    lj6Var.G = null;
                    break;
                }
                break;
            case 2:
                lj6Var.y0();
                break;
            case 3:
                lj6Var.getLocationController().o(0, lj6Var.m0, true);
                lj6Var.y = false;
                break;
            case 4:
                q65 q65Var = lj6Var.F;
                if (q65Var != null) {
                    q65Var.n(bm.M(70.0f), 0, bm.M(70.0f), lj6Var.p0());
                }
                if (!lj6Var.O.getRadiusSet()) {
                    double d = lj6Var.M;
                    oq4 oq4Var = lj6Var.L;
                    if (d > 0.0d) {
                        oq4Var.E(d);
                    } else if (oq4Var != null) {
                        oq4Var.B();
                        lj6Var.L = null;
                    }
                }
                lj6Var.O = null;
                break;
            case 5:
                lj6Var.E0();
                break;
            case 6:
                lj6Var.E0();
                break;
            default:
                bm.f3(new ui6(lj6Var, b2));
                break;
        }
    }
}
