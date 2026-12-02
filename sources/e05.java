// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g05 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ e05(g05 g05Var, boolean z, byte b) {
        this.a = b;
        this.b = g05Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        g05 g05Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    g05Var.H.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    g05Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
