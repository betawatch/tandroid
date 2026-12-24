// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oc2 b;

    public /* synthetic */ bc2(oc2 oc2Var, byte b) {
        this.a = b;
        this.b = oc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oc2 oc2Var = this.b;
        switch (b) {
            case 0:
                de deVar = oc2Var.r;
                if (deVar != null) {
                    deVar.setOnCancelListener(new ht0(oc2Var, (byte) 7));
                    oc2Var.showDialog(oc2Var.r);
                    break;
                }
                break;
            case 1:
                oc2Var.getMessagesController().g3(0, oc2Var.F, true);
                break;
            default:
                oc2Var.getMessagesController().g3(0, oc2Var.F, true);
                break;
        }
    }
}
