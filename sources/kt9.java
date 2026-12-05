// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class kt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt9 b;

    public /* synthetic */ kt9(nt9 nt9Var, byte b) {
        this.a = b;
        this.b = nt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nt9 nt9Var = this.b;
        switch (b) {
            case 0:
                nt9Var.g(false);
                break;
            default:
                rt7.f(nt9Var.c).k(rt7.j5, new Object[0]);
                break;
        }
    }
}
