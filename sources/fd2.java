// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sd2 b;

    public /* synthetic */ fd2(sd2 sd2Var, byte b) {
        this.a = b;
        this.b = sd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sd2 sd2Var = this.b;
        switch (b) {
            case 0:
                ee eeVar = sd2Var.r;
                if (eeVar != null) {
                    eeVar.setOnCancelListener(new zt0(sd2Var, (byte) 7));
                    sd2Var.showDialog(sd2Var.r);
                    break;
                }
                break;
            case 1:
                sd2Var.getMessagesController().e3(0, sd2Var.I, true);
                break;
            default:
                sd2Var.getMessagesController().e3(0, sd2Var.I, true);
                break;
        }
    }
}
