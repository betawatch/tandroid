// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hk2 b;

    public /* synthetic */ ij2(hk2 hk2Var, byte b) {
        this.a = b;
        this.b = hk2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hk2 hk2Var = this.b;
        switch (b) {
            case 0:
                hk2Var.C0();
                break;
            default:
                hk2Var.getMessagesController().j3(0, hk2Var.Q, true);
                break;
        }
    }
}
