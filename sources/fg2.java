// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
