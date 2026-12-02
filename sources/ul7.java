// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ul7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm7 b;

    public /* synthetic */ ul7(bm7 bm7Var, byte b) {
        this.a = b;
        this.b = bm7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bm7 bm7Var = this.b;
        switch (b) {
            case 0:
                bm7Var.dismiss();
                break;
            case 1:
                bm7Var.W0(true, false);
                break;
            default:
                bm7Var.W0(true, false);
                break;
        }
    }
}
