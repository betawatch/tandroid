// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc2 b;

    public /* synthetic */ pb2(cc2 cc2Var, byte b) {
        this.a = b;
        this.b = cc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cc2 cc2Var = this.b;
        switch (b) {
            case 0:
                qd qdVar = cc2Var.r;
                if (qdVar != null) {
                    qdVar.setOnCancelListener(new bt0(cc2Var, (byte) 7));
                    cc2Var.showDialog(cc2Var.r);
                    break;
                }
                break;
            case 1:
                cc2Var.getMessagesController().e3(0, cc2Var.F, true);
                break;
            default:
                cc2Var.getMessagesController().e3(0, cc2Var.F, true);
                break;
        }
    }
}
