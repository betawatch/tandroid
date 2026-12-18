// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj2 b;

    public /* synthetic */ ni2(mj2 mj2Var, byte b) {
        this.a = b;
        this.b = mj2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mj2 mj2Var = this.b;
        switch (b) {
            case 0:
                mj2Var.C0();
                break;
            default:
                mj2Var.getMessagesController().e3(0, mj2Var.Q, true);
                break;
        }
    }
}
