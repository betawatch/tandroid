// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pj2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ok2 b;

    public /* synthetic */ pj2(ok2 ok2Var, byte b) {
        this.a = b;
        this.b = ok2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ok2 ok2Var = this.b;
        switch (b) {
            case 0:
                ok2Var.C0();
                break;
            default:
                ok2Var.getMessagesController().j3(0, ok2Var.Q, true);
                break;
        }
    }
}
