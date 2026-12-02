// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh2 b;

    public /* synthetic */ fg2(eh2 eh2Var, byte b) {
        this.a = b;
        this.b = eh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eh2 eh2Var = this.b;
        switch (b) {
            case 0:
                eh2Var.u0();
                break;
            default:
                eh2Var.getMessagesController().e3(0, eh2Var.N, true);
                break;
        }
    }
}
