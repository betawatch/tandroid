// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pb2 b;

    public /* synthetic */ cb2(pb2 pb2Var, byte b) {
        this.a = b;
        this.b = pb2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pb2 pb2Var = this.b;
        switch (b) {
            case 0:
                hd hdVar = pb2Var.r;
                if (hdVar != null) {
                    hdVar.setOnCancelListener(new os0(pb2Var, (byte) 7));
                    pb2Var.showDialog(pb2Var.r);
                    break;
                }
                break;
            case 1:
                pb2Var.getMessagesController().e3(0, pb2Var.F, true);
                break;
            default:
                pb2Var.getMessagesController().e3(0, pb2Var.F, true);
                break;
        }
    }
}
