// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class l73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n73 b;

    public /* synthetic */ l73(n73 n73Var, byte b) {
        this.a = b;
        this.b = n73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n73 n73Var = this.b;
        switch (b) {
            case 0:
                z63 z63Var = n73Var.f;
                if (z63Var != null) {
                    z63Var.v(new l53("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    g46.f("callback");
                    throw null;
                }
            default:
                z63 z63Var2 = n73Var.f;
                if (z63Var2 != null) {
                    z63Var2.v(new j63(new h1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    g46.f("callback");
                    throw null;
                }
        }
    }
}
