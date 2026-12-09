// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sw4 b;

    public /* synthetic */ rw4(sw4 sw4Var, byte b) {
        this.a = b;
        this.b = sw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sw4 sw4Var = this.b;
        switch (b) {
            case 0:
                if (sw4Var.d.K == sw4Var) {
                    sw4Var.d.a0 = false;
                    sw4Var.d.b0 = null;
                    sw4Var.d.h();
                    break;
                }
                break;
            default:
                if (sw4Var.d.K == sw4Var && !sw4Var.b) {
                    sw4Var.d.a0 = true;
                    Runnable runnable = sw4Var.d.b0;
                    sw4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
