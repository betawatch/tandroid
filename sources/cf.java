// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rj7 b;

    public /* synthetic */ cf(rj7 rj7Var, byte b) {
        this.a = b;
        this.b = rj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rj7 rj7Var = this.b;
        switch (b) {
            case 0:
                rj7Var.g(false);
                break;
            case 1:
                rj7Var.g(false);
                break;
            default:
                rj7Var.g(true);
                break;
        }
    }
}
