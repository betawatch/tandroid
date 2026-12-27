// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ey9 b;

    public /* synthetic */ lx9(ey9 ey9Var, byte b) {
        this.a = b;
        this.b = ey9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ey9 ey9Var = this.b;
        switch (b) {
            case 0:
                ey9Var.O0();
                break;
            case 1:
                if (ey9Var.O0 != 0) {
                    ey9Var.e0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (ey9Var.O0 != 1) {
                    ey9Var.l0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (ey9Var.O0 != 2) {
                    ey9Var.z0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                ey9Var.v0();
                break;
            case 5:
                ey9Var.E0(2147483646, 0, true);
                vj7 vj7Var = ey9Var.S0;
                if (vj7Var != null) {
                    vj7Var.f(false);
                    ey9Var.S0 = null;
                    break;
                }
                break;
            default:
                ey9Var.E0(0, 0, false);
                vj7 vj7Var2 = ey9Var.S0;
                if (vj7Var2 != null) {
                    vj7Var2.f(true);
                    ey9Var.S0 = null;
                    break;
                }
                break;
        }
    }
}
