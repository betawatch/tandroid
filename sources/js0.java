// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class js0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ps0 b;

    public /* synthetic */ js0(ps0 ps0Var, byte b) {
        this.a = b;
        this.b = ps0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ps0 ps0Var = this.b;
        switch (b) {
            case 0:
                ps0Var.l0();
                break;
            default:
                ps0Var.getSendMessagesHelper().q0(iea.b("/start", ps0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
        }
    }
}
