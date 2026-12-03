// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                pd pdVar = cc2Var.r;
                if (pdVar != null) {
                    pdVar.setOnCancelListener(new at0(cc2Var, (byte) 7));
                    cc2Var.showDialog(cc2Var.r);
                    break;
                }
                break;
            case 1:
                cc2Var.getMessagesController().d3(0, cc2Var.F, true);
                break;
            default:
                cc2Var.getMessagesController().d3(0, cc2Var.F, true);
                break;
        }
    }
}
