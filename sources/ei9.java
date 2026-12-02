// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi9 b;

    public /* synthetic */ ei9(hi9 hi9Var, byte b) {
        this.a = b;
        this.b = hi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hi9 hi9Var = this.b;
        switch (b) {
            case 0:
                hi9Var.T0();
                break;
            default:
                hi9Var.Z1.O(true);
                gl.e3(new ei9(hi9Var, (byte) 0), 150L);
                break;
        }
    }
}
