// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s09 b;

    public /* synthetic */ i09(s09 s09Var, byte b) {
        this.a = b;
        this.b = s09Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s09 s09Var = this.b;
        switch (b) {
            case 0:
                s09Var.c();
                break;
            case 1:
                s09Var.d();
                break;
            case 2:
                s09Var.g(false);
                break;
            default:
                s09Var.e();
                break;
        }
    }
}
