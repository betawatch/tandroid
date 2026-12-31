// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qa2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wa2 b;

    public /* synthetic */ qa2(wa2 wa2Var, byte b) {
        this.a = b;
        this.b = wa2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wa2 wa2Var = this.b;
        switch (b) {
            case 0:
                wa2Var.getMessagesController().h3(0, wa2Var.I, true);
                break;
            case 1:
                wa2Var.getMessagesController().h3(0, wa2Var.I, true);
                break;
            default:
                bf bfVar = wa2Var.r;
                if (bfVar != null) {
                    bfVar.setOnCancelListener(new kt0(wa2Var, (byte) 7));
                    wa2Var.showDialog(wa2Var.r);
                    break;
                }
                break;
        }
    }
}
