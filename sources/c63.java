// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class c63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i63 b;

    public /* synthetic */ c63(i63 i63Var, byte b) {
        this.a = b;
        this.b = i63Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i63 i63Var = this.b;
        switch (b) {
            case 0:
                z63 z63Var = i63Var.f;
                if (z63Var != null) {
                    z63Var.v(new l53("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    g46.f("callback");
                    throw null;
                }
            default:
                z63 z63Var2 = i63Var.f;
                if (z63Var2 != null) {
                    z63Var2.v(new l53("No provider data returned.", (byte) 2));
                    return;
                } else {
                    g46.f("callback");
                    throw null;
                }
        }
    }
}
