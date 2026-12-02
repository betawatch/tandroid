// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ll3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ql3 b;

    public /* synthetic */ ll3(ql3 ql3Var, byte b) {
        this.a = b;
        this.b = ql3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ql3 ql3Var = this.b;
        switch (b) {
            case 0:
                ql3Var.X(false);
                break;
            default:
                ql3Var.O(true);
                break;
        }
    }
}
