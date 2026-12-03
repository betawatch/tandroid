// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gm9 b;

    public /* synthetic */ pl9(gm9 gm9Var, byte b) {
        this.a = b;
        this.b = gm9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gm9 gm9Var = this.b;
        switch (b) {
            case 0:
                gm9Var.G0();
                break;
            case 1:
                if (gm9Var.L0 != 0) {
                    gm9Var.b0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (gm9Var.L0 != 1) {
                    gm9Var.i0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (gm9Var.L0 != 2) {
                    gm9Var.w0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                gm9Var.n0();
                break;
            case 5:
                gm9Var.w0(2147483646, 0, true);
                sa7 sa7Var = gm9Var.P0;
                if (sa7Var != null) {
                    sa7Var.f(false);
                    gm9Var.P0 = null;
                    break;
                }
                break;
            default:
                gm9Var.w0(0, 0, false);
                sa7 sa7Var2 = gm9Var.P0;
                if (sa7Var2 != null) {
                    sa7Var2.f(true);
                    gm9Var.P0 = null;
                    break;
                }
                break;
        }
    }
}
