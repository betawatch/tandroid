// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b31 b;

    public /* synthetic */ v31(b31 b31Var, byte b) {
        this.a = b;
        this.b = b31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b31 b31Var = this.b;
        switch (b) {
            case 0:
                b31Var.performHapticFeedback(3, 2);
                break;
            default:
                b31Var.performHapticFeedback(3, 2);
                break;
        }
    }
}
