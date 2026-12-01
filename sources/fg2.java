// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                eh2Var.t0();
                break;
            default:
                eh2Var.getMessagesController().e3(0, eh2Var.N, true);
                break;
        }
    }
}
