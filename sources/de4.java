// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class de4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie4 b;

    public /* synthetic */ de4(ie4 ie4Var, byte b) {
        this.a = b;
        this.b = ie4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ie4 ie4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = ie4Var.l;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = ie4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
