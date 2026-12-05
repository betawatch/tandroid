// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pc4 b;

    public /* synthetic */ kc4(pc4 pc4Var, byte b) {
        this.a = b;
        this.b = pc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        pc4 pc4Var = this.b;
        switch (b) {
            case 0:
                pc4Var.U = false;
                pc4Var.T = true;
                pc4Var.g();
                break;
            default:
                pc4Var.post(new kc4(pc4Var, b2));
                break;
        }
    }
}
