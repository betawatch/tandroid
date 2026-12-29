// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class q43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s43 b;

    public /* synthetic */ q43(s43 s43Var, byte b) {
        this.a = b;
        this.b = s43Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s43 s43Var = this.b;
        switch (b) {
            case 0:
                d43 d43Var = s43Var.f;
                if (d43Var != null) {
                    d43Var.r(new s23("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    vy5.f("callback");
                    throw null;
                }
            default:
                d43 d43Var2 = s43Var.f;
                if (d43Var2 != null) {
                    d43Var2.r(new o33(new h1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    vy5.f("callback");
                    throw null;
                }
        }
    }
}
