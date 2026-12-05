// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class au5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ du5 b;

    public /* synthetic */ au5(du5 du5Var, byte b) {
        this.a = b;
        this.b = du5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        du5 du5Var = this.b;
        switch (b) {
            case 0:
                u11 u11Var = du5Var.A;
                if (u11Var != null) {
                    du5Var.a.g(u11Var);
                    du5Var.A = null;
                    break;
                }
                break;
            default:
                du5Var.a(null, true, null);
                break;
        }
    }
}
