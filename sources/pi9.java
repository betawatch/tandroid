// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pi9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj9 b;

    public /* synthetic */ pi9(gj9 gj9Var, byte b) {
        this.a = b;
        this.b = gj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gj9 gj9Var = this.b;
        switch (b) {
            case 0:
                gj9Var.F0();
                break;
            case 1:
                if (gj9Var.L0 != 0) {
                    gj9Var.b0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (gj9Var.L0 != 1) {
                    gj9Var.i0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (gj9Var.L0 != 2) {
                    gj9Var.w0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                gj9Var.l0();
                break;
            case 5:
                gj9Var.u0(2147483646, 0, true);
                x77 x77Var = gj9Var.P0;
                if (x77Var != null) {
                    x77Var.f(false);
                    gj9Var.P0 = null;
                    break;
                }
                break;
            default:
                gj9Var.u0(0, 0, false);
                x77 x77Var2 = gj9Var.P0;
                if (x77Var2 != null) {
                    x77Var2.f(true);
                    gj9Var.P0 = null;
                    break;
                }
                break;
        }
    }
}
