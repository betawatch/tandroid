// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut1 b;

    public /* synthetic */ tt1(ut1 ut1Var, byte b) {
        this.a = b;
        this.b = ut1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ut1 ut1Var = this.b;
        switch (b) {
            case 0:
                ys1 ys1Var = ut1Var.I.a0;
                if (ys1Var != null) {
                    ys1Var.n1();
                    break;
                }
                break;
            default:
                ys1 ys1Var2 = ut1Var.I.a0;
                if (ys1Var2 != null) {
                    ys1Var2.U0 = false;
                    xz1 xz1Var = ys1Var2.V0;
                    if (xz1Var != null) {
                        xz1Var.s(false);
                        break;
                    }
                }
                break;
        }
    }
}
