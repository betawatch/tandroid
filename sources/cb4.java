// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mb4 b;

    public /* synthetic */ cb4(mb4 mb4Var, byte b) {
        this.a = b;
        this.b = mb4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mb4 mb4Var = this.b;
        switch (b) {
            case 0:
                mb4Var.v();
                break;
            default:
                mb4Var.requestLayout();
                break;
        }
    }
}
