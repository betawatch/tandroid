// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iw4 b;

    public /* synthetic */ hw4(iw4 iw4Var, byte b) {
        this.a = b;
        this.b = iw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iw4 iw4Var = this.b;
        switch (b) {
            case 0:
                if (iw4Var.d.K == iw4Var) {
                    iw4Var.d.a0 = false;
                    iw4Var.d.b0 = null;
                    iw4Var.d.h();
                    break;
                }
                break;
            default:
                if (iw4Var.d.K == iw4Var && !iw4Var.b) {
                    iw4Var.d.a0 = true;
                    Runnable runnable = iw4Var.d.b0;
                    iw4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
