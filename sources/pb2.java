// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
