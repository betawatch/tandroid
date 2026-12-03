// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc2 b;

    public /* synthetic */ qb2(dc2 dc2Var, byte b) {
        this.a = b;
        this.b = dc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dc2 dc2Var = this.b;
        switch (b) {
            case 0:
                qd qdVar = dc2Var.r;
                if (qdVar != null) {
                    qdVar.setOnCancelListener(new bt0(dc2Var, (byte) 7));
                    dc2Var.showDialog(dc2Var.r);
                    break;
                }
                break;
            case 1:
                dc2Var.getMessagesController().e3(0, dc2Var.F, true);
                break;
            default:
                dc2Var.getMessagesController().e3(0, dc2Var.F, true);
                break;
        }
    }
}
