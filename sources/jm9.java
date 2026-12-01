// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
