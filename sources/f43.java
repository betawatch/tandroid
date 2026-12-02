// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class f43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l33 b;
    public final /* synthetic */ mx4 c;

    public /* synthetic */ f43(l33 l33Var, mx4 mx4Var, byte b) {
        this.a = b;
        this.b = l33Var;
        this.c = mx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        l33 l33Var = this.b;
        switch (b) {
            case 0:
                l33Var.a(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new lx4("No provider data returned", (byte) 2);
                }
                l33Var.a(obj);
                break;
            default:
                l33Var.a(obj);
                break;
        }
    }
}
