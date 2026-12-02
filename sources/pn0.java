// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo0 b;

    public /* synthetic */ pn0(eo0 eo0Var, byte b) {
        this.a = b;
        this.b = eo0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eo0 eo0Var = this.b;
        switch (b) {
            case 0:
                eo0Var.a(null);
                break;
            default:
                gl.d3(new pn0(eo0Var, (byte) 0));
                break;
        }
    }
}
