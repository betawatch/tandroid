// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fh4 b;

    public /* synthetic */ dh4(fh4 fh4Var, byte b) {
        this.a = b;
        this.b = fh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fh4 fh4Var = this.b;
        switch (b) {
            case 0:
                fh4Var.d();
                break;
            case 1:
                fh4Var.a();
                break;
            default:
                fh4Var.b(fh4Var.E);
                break;
        }
    }
}
