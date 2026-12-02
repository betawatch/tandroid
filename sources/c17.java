// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class c17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t17 b;

    public /* synthetic */ c17(t17 t17Var, byte b) {
        this.a = b;
        this.b = t17Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t17 t17Var = this.b;
        switch (b) {
            case 0:
                t17Var.m0(new c17(t17Var, (byte) 1));
                break;
            default:
                t17Var.p0();
                break;
        }
    }
}
