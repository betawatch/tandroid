// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class im9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ im9(wk9 wk9Var, int i, byte b) {
        this.a = b;
        this.b = wk9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wk9 wk9Var = this.b;
        switch (b) {
            case 0:
                wk9Var.O();
                wk9Var.setSelection(Math.max(0, Math.min(i, wk9Var.length())));
                break;
            case 1:
                wk9Var.O();
                wk9Var.setSelection(Math.max(0, Math.min(i, wk9Var.length())));
                break;
            case 2:
                wk9Var.O();
                wk9Var.setSelection(Math.max(0, Math.min(i, wk9Var.length())));
                break;
            case 3:
                wk9Var.O();
                wk9Var.setSelection(Math.min(i, wk9Var.length()));
                break;
            default:
                wk9Var.O();
                wk9Var.setSelection(Math.max(0, Math.min(i, wk9Var.length())));
                break;
        }
    }
}
