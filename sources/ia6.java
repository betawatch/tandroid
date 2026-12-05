// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ia6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ na6 b;

    public /* synthetic */ ia6(na6 na6Var, byte b) {
        this.a = b;
        this.b = na6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        na6 na6Var = this.b;
        switch (b) {
            case 0:
                na6Var.b();
                break;
            default:
                na6Var.c();
                break;
        }
    }
}
