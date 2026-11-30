// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ha2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ua2 b;

    public /* synthetic */ ha2(ua2 ua2Var, byte b) {
        this.a = b;
        this.b = ua2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ua2 ua2Var = this.b;
        switch (b) {
            case 0:
                hd hdVar = ua2Var.r;
                if (hdVar != null) {
                    hdVar.setOnCancelListener(new cs0(ua2Var, (byte) 6));
                    ua2Var.showDialog(ua2Var.r);
                    break;
                }
                break;
            case 1:
                ua2Var.getMessagesController().e3(0, ua2Var.F, true);
                break;
            default:
                ua2Var.getMessagesController().e3(0, ua2Var.F, true);
                break;
        }
    }
}
