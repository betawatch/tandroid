// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ji4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li4 b;

    public /* synthetic */ ji4(li4 li4Var, byte b) {
        this.a = b;
        this.b = li4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        li4 li4Var = this.b;
        switch (b) {
            case 0:
                li4Var.d();
                break;
            case 1:
                li4Var.a();
                break;
            default:
                li4Var.b(li4Var.E);
                break;
        }
    }
}
