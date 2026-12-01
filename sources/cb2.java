// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
