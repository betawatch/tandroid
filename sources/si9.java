// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ek9 b;

    public /* synthetic */ si9(ek9 ek9Var, byte b) {
        this.a = b;
        this.b = ek9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ek9 ek9Var = this.b;
        switch (b) {
            case 0:
                vj9 vj9Var = ek9Var.e;
                if (vj9Var != null) {
                    vj9Var.s(ek9Var.K);
                    break;
                }
                break;
            case 1:
                ek9Var.e.t(uj9.a);
                break;
            case 2:
                ek9Var.e.t(uj9.b);
                break;
            default:
                ek9Var.e.t(uj9.c);
                break;
        }
    }
}
