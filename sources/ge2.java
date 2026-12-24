// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te2 b;

    public /* synthetic */ ge2(te2 te2Var, byte b) {
        this.a = b;
        this.b = te2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        te2 te2Var = this.b;
        switch (b) {
            case 0:
                ef efVar = te2Var.r;
                if (efVar != null) {
                    efVar.setOnCancelListener(new zu0(te2Var, (byte) 7));
                    te2Var.showDialog(te2Var.r);
                    break;
                }
                break;
            case 1:
                te2Var.getMessagesController().i3(0, te2Var.I, true);
                break;
            default:
                te2Var.getMessagesController().i3(0, te2Var.I, true);
                break;
        }
    }
}
