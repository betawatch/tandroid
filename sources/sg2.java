// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh2 b;

    public /* synthetic */ sg2(rh2 rh2Var, byte b) {
        this.a = b;
        this.b = rh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rh2 rh2Var = this.b;
        switch (b) {
            case 0:
                rh2Var.u0();
                break;
            default:
                rh2Var.getMessagesController().e3(0, rh2Var.N, true);
                break;
        }
    }
}
