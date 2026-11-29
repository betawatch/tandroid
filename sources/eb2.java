// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rb2 b;

    public /* synthetic */ eb2(rb2 rb2Var, byte b) {
        this.a = b;
        this.b = rb2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rb2 rb2Var = this.b;
        switch (b) {
            case 0:
                ie ieVar = rb2Var.r;
                if (ieVar != null) {
                    ieVar.setOnCancelListener(new dt0(rb2Var, (byte) 6));
                    rb2Var.showDialog(rb2Var.r);
                    break;
                }
                break;
            case 1:
                rb2Var.getMessagesController().f3(0, rb2Var.F, true);
                break;
            default:
                rb2Var.getMessagesController().f3(0, rb2Var.F, true);
                break;
        }
    }
}
