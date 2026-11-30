// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class e33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g33 b;

    public /* synthetic */ e33(g33 g33Var, byte b) {
        this.a = b;
        this.b = g33Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g33 g33Var = this.b;
        switch (b) {
            case 0:
                s23 s23Var = g33Var.f;
                if (s23Var != null) {
                    s23Var.a(new f13("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
            default:
                s23 s23Var2 = g33Var.f;
                if (s23Var2 != null) {
                    s23Var2.a(new c23(new i1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
        }
    }
}
