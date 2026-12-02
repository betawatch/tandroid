// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class p23 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v23 b;

    public /* synthetic */ p23(v23 v23Var, byte b) {
        this.a = b;
        this.b = v23Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v23 v23Var = this.b;
        switch (b) {
            case 0:
                l33 l33Var = v23Var.f;
                if (l33Var != null) {
                    l33Var.a(new y13("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    uu5.e("callback");
                    throw null;
                }
            default:
                l33 l33Var2 = v23Var.f;
                if (l33Var2 != null) {
                    l33Var2.a(new y13("No provider data returned.", (byte) 2));
                    return;
                } else {
                    uu5.e("callback");
                    throw null;
                }
        }
    }
}
