// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
