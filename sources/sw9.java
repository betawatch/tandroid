// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class sw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kx9 b;

    public /* synthetic */ sw9(kx9 kx9Var, byte b) {
        this.a = b;
        this.b = kx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kx9 kx9Var = this.b;
        switch (b) {
            case 0:
                kx9Var.O0();
                break;
            case 1:
                if (kx9Var.O0 != 0) {
                    kx9Var.e0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (kx9Var.O0 != 1) {
                    kx9Var.l0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (kx9Var.O0 != 2) {
                    kx9Var.z0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                kx9Var.v0();
                break;
            case 5:
                kx9Var.E0(2147483646, 0, true);
                qj7 qj7Var = kx9Var.S0;
                if (qj7Var != null) {
                    qj7Var.f(false);
                    kx9Var.S0 = null;
                    break;
                }
                break;
            default:
                kx9Var.E0(0, 0, false);
                qj7 qj7Var2 = kx9Var.S0;
                if (qj7Var2 != null) {
                    qj7Var2.f(true);
                    kx9Var.S0 = null;
                    break;
                }
                break;
        }
    }
}
