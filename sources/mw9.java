// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fx9 b;

    public /* synthetic */ mw9(fx9 fx9Var, byte b) {
        this.a = b;
        this.b = fx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fx9 fx9Var = this.b;
        switch (b) {
            case 0:
                fx9Var.O0();
                break;
            case 1:
                if (fx9Var.O0 != 0) {
                    fx9Var.e0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (fx9Var.O0 != 1) {
                    fx9Var.l0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (fx9Var.O0 != 2) {
                    fx9Var.z0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                fx9Var.v0();
                break;
            case 5:
                fx9Var.E0(2147483646, 0, true);
                hj7 hj7Var = fx9Var.S0;
                if (hj7Var != null) {
                    hj7Var.f(false);
                    fx9Var.S0 = null;
                    break;
                }
                break;
            default:
                fx9Var.E0(0, 0, false);
                hj7 hj7Var2 = fx9Var.S0;
                if (hj7Var2 != null) {
                    hj7Var2.f(true);
                    fx9Var.S0 = null;
                    break;
                }
                break;
        }
    }
}
