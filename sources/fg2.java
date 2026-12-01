// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
