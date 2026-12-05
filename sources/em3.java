// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class em3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm3 b;

    public /* synthetic */ em3(jm3 jm3Var, byte b) {
        this.a = b;
        this.b = jm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jm3 jm3Var = this.b;
        switch (b) {
            case 0:
                jm3Var.X(false);
                break;
            default:
                jm3Var.O(true);
                break;
        }
    }
}
