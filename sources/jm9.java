// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xk9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ jm9(xk9 xk9Var, int i, byte b) {
        this.a = b;
        this.b = xk9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xk9 xk9Var = this.b;
        switch (b) {
            case 0:
                xk9Var.O();
                xk9Var.setSelection(Math.max(0, Math.min(i, xk9Var.length())));
                break;
            case 1:
                xk9Var.O();
                xk9Var.setSelection(Math.max(0, Math.min(i, xk9Var.length())));
                break;
            case 2:
                xk9Var.O();
                xk9Var.setSelection(Math.max(0, Math.min(i, xk9Var.length())));
                break;
            case 3:
                xk9Var.O();
                xk9Var.setSelection(Math.min(i, xk9Var.length()));
                break;
            default:
                xk9Var.O();
                xk9Var.setSelection(Math.max(0, Math.min(i, xk9Var.length())));
                break;
        }
    }
}
