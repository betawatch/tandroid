// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ do8 b;

    public /* synthetic */ ao8(do8 do8Var, byte b) {
        this.a = b;
        this.b = do8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        do8 do8Var = this.b;
        switch (b) {
            case 0:
                do8Var.a(true);
                break;
            default:
                do8Var.d();
                break;
        }
    }
}
