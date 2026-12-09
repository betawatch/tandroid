// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ so9 b;

    public /* synthetic */ bo9(so9 so9Var, byte b) {
        this.a = b;
        this.b = so9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        so9 so9Var = this.b;
        switch (b) {
            case 0:
                so9Var.G0();
                break;
            case 1:
                if (so9Var.L0 != 0) {
                    so9Var.b0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (so9Var.L0 != 1) {
                    so9Var.i0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (so9Var.L0 != 2) {
                    so9Var.w0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                so9Var.n0();
                break;
            case 5:
                so9Var.w0(2147483646, 0, true);
                pc7 pc7Var = so9Var.P0;
                if (pc7Var != null) {
                    pc7Var.f(false);
                    so9Var.P0 = null;
                    break;
                }
                break;
            default:
                so9Var.w0(0, 0, false);
                pc7 pc7Var2 = so9Var.P0;
                if (pc7Var2 != null) {
                    pc7Var2.f(true);
                    so9Var.P0 = null;
                    break;
                }
                break;
        }
    }
}
