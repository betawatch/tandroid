// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e57 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n57 b;

    public /* synthetic */ e57(n57 n57Var, byte b) {
        this.a = b;
        this.b = n57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n57 n57Var = this.b;
        switch (b) {
            case 0:
                n57Var.e();
                break;
            case 1:
                n57.k(n57Var.q, true, true);
                break;
            default:
                n57Var.e();
                break;
        }
    }
}
