// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class d63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j63 b;

    public /* synthetic */ d63(j63 j63Var, byte b) {
        this.a = b;
        this.b = j63Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j63 j63Var = this.b;
        switch (b) {
            case 0:
                a73 a73Var = j63Var.f;
                if (a73Var != null) {
                    a73Var.v(new m53("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    i46.f("callback");
                    throw null;
                }
            default:
                a73 a73Var2 = j63Var.f;
                if (a73Var2 != null) {
                    a73Var2.v(new m53("No provider data returned.", (byte) 2));
                    return;
                } else {
                    i46.f("callback");
                    throw null;
                }
        }
    }
}
