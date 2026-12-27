// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk2 b;

    public /* synthetic */ hj2(gk2 gk2Var, byte b) {
        this.a = b;
        this.b = gk2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gk2 gk2Var = this.b;
        switch (b) {
            case 0:
                gk2Var.C0();
                break;
            default:
                gk2Var.getMessagesController().j3(0, gk2Var.Q, true);
                break;
        }
    }
}
