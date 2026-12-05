// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e00 b;

    public /* synthetic */ uz(e00 e00Var, byte b) {
        this.a = b;
        this.b = e00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e00 e00Var = this.b;
        switch (b) {
            case 0:
                e00Var.onBackPressed();
                break;
            default:
                e00Var.V0();
                break;
        }
    }
}
