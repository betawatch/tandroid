// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tw9 b;

    public /* synthetic */ bw9(tw9 tw9Var, byte b) {
        this.a = b;
        this.b = tw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tw9 tw9Var = this.b;
        switch (b) {
            case 0:
                tw9Var.O0();
                break;
            case 1:
                if (tw9Var.O0 != 0) {
                    tw9Var.e0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (tw9Var.O0 != 1) {
                    tw9Var.l0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (tw9Var.O0 != 2) {
                    tw9Var.z0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                tw9Var.u0();
                break;
            case 5:
                tw9Var.E0(2147483646, 0, true);
                ui7 ui7Var = tw9Var.S0;
                if (ui7Var != null) {
                    ui7Var.f(false);
                    tw9Var.S0 = null;
                    break;
                }
                break;
            default:
                tw9Var.E0(0, 0, false);
                ui7 ui7Var2 = tw9Var.S0;
                if (ui7Var2 != null) {
                    ui7Var2.f(true);
                    tw9Var.S0 = null;
                    break;
                }
                break;
        }
    }
}
