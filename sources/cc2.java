// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pc2 b;

    public /* synthetic */ cc2(pc2 pc2Var, byte b) {
        this.a = b;
        this.b = pc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pc2 pc2Var = this.b;
        switch (b) {
            case 0:
                de deVar = pc2Var.r;
                if (deVar != null) {
                    deVar.setOnCancelListener(new lt0(pc2Var, (byte) 7));
                    pc2Var.showDialog(pc2Var.r);
                    break;
                }
                break;
            case 1:
                pc2Var.getMessagesController().e3(0, pc2Var.F, true);
                break;
            default:
                pc2Var.getMessagesController().e3(0, pc2Var.F, true);
                break;
        }
    }
}
