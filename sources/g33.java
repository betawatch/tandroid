// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class g33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m33 b;

    public /* synthetic */ g33(m33 m33Var, byte b) {
        this.a = b;
        this.b = m33Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m33 m33Var = this.b;
        switch (b) {
            case 0:
                c43 c43Var = m33Var.f;
                if (c43Var != null) {
                    c43Var.r(new r23("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    uy5.f("callback");
                    throw null;
                }
            default:
                c43 c43Var2 = m33Var.f;
                if (c43Var2 != null) {
                    c43Var2.r(new r23("No provider data returned.", (byte) 2));
                    return;
                } else {
                    uy5.f("callback");
                    throw null;
                }
        }
    }
}
