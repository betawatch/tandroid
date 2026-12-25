// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ se2 b;

    public /* synthetic */ fe2(se2 se2Var, byte b) {
        this.a = b;
        this.b = se2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        se2 se2Var = this.b;
        switch (b) {
            case 0:
                ef efVar = se2Var.r;
                if (efVar != null) {
                    efVar.setOnCancelListener(new yu0(se2Var, (byte) 7));
                    se2Var.showDialog(se2Var.r);
                    break;
                }
                break;
            case 1:
                se2Var.getMessagesController().j3(0, se2Var.I, true);
                break;
            default:
                se2Var.getMessagesController().j3(0, se2Var.I, true);
                break;
        }
    }
}
