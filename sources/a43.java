// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class a43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c43 b;

    public /* synthetic */ a43(c43 c43Var, byte b) {
        this.a = b;
        this.b = c43Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c43 c43Var = this.b;
        switch (b) {
            case 0:
                o33 o33Var = c43Var.f;
                if (o33Var != null) {
                    o33Var.a(new a23("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    pt5.e("callback");
                    throw null;
                }
            default:
                o33 o33Var2 = c43Var.f;
                if (o33Var2 != null) {
                    o33Var2.a(new y23(new i1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    pt5.e("callback");
                    throw null;
                }
        }
    }
}
