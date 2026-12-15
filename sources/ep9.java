// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ep9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp9 b;

    public /* synthetic */ ep9(wp9 wp9Var, byte b) {
        this.a = b;
        this.b = wp9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wp9 wp9Var = this.b;
        switch (b) {
            case 0:
                wp9Var.H0();
                break;
            case 1:
                if (wp9Var.L0 != 0) {
                    wp9Var.b0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (wp9Var.L0 != 1) {
                    wp9Var.i0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (wp9Var.L0 != 2) {
                    wp9Var.w0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                wp9Var.o0();
                break;
            case 5:
                wp9Var.x0(2147483646, 0, true);
                ed7 ed7Var = wp9Var.P0;
                if (ed7Var != null) {
                    ed7Var.f(false);
                    wp9Var.P0 = null;
                    break;
                }
                break;
            default:
                wp9Var.x0(0, 0, false);
                ed7 ed7Var2 = wp9Var.P0;
                if (ed7Var2 != null) {
                    ed7Var2.f(true);
                    wp9Var.P0 = null;
                    break;
                }
                break;
        }
    }
}
