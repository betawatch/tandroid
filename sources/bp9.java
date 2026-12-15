// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp9 b;

    public /* synthetic */ bp9(tp9 tp9Var, byte b) {
        this.a = b;
        this.b = tp9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tp9 tp9Var = this.b;
        switch (b) {
            case 0:
                tp9Var.H0();
                break;
            case 1:
                if (tp9Var.L0 != 0) {
                    tp9Var.b0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (tp9Var.L0 != 1) {
                    tp9Var.i0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (tp9Var.L0 != 2) {
                    tp9Var.w0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                tp9Var.o0();
                break;
            case 5:
                tp9Var.x0(2147483646, 0, true);
                bd7 bd7Var = tp9Var.P0;
                if (bd7Var != null) {
                    bd7Var.f(false);
                    tp9Var.P0 = null;
                    break;
                }
                break;
            default:
                tp9Var.x0(0, 0, false);
                bd7 bd7Var2 = tp9Var.P0;
                if (bd7Var2 != null) {
                    bd7Var2.f(true);
                    tp9Var.P0 = null;
                    break;
                }
                break;
        }
    }
}
