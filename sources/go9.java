// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class go9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xo9 b;

    public /* synthetic */ go9(xo9 xo9Var, byte b) {
        this.a = b;
        this.b = xo9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xo9 xo9Var = this.b;
        switch (b) {
            case 0:
                xo9Var.O0();
                break;
            case 1:
                if (xo9Var.O0 != 0) {
                    xo9Var.e0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (xo9Var.O0 != 1) {
                    xo9Var.l0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (xo9Var.O0 != 2) {
                    xo9Var.z0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                xo9Var.v0();
                break;
            case 5:
                xo9Var.E0(2147483646, 0, true);
                vc7 vc7Var = xo9Var.S0;
                if (vc7Var != null) {
                    vc7Var.f(false);
                    xo9Var.S0 = null;
                    break;
                }
                break;
            default:
                xo9Var.E0(0, 0, false);
                vc7 vc7Var2 = xo9Var.S0;
                if (vc7Var2 != null) {
                    vc7Var2.f(true);
                    xo9Var.S0 = null;
                    break;
                }
                break;
        }
    }
}
