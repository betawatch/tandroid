// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tn9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dp9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ tn9(dp9 dp9Var, int i, byte b) {
        this.a = b;
        this.b = dp9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        dp9 dp9Var = this.b;
        switch (b) {
            case 0:
                dp9Var.k4(i);
                break;
            case 1:
                dp9Var.j4(i);
                break;
            case 2:
                dp9Var.l4(i);
                break;
            default:
                dp9Var.scrollBy(0, i);
                break;
        }
    }
}
