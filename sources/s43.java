// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class s43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u43 b;

    public /* synthetic */ s43(u43 u43Var, byte b) {
        this.a = b;
        this.b = u43Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u43 u43Var = this.b;
        switch (b) {
            case 0:
                f43 f43Var = u43Var.f;
                if (f43Var != null) {
                    f43Var.a(new s23("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    qv5.e("callback");
                    throw null;
                }
            default:
                f43 f43Var2 = u43Var.f;
                if (f43Var2 != null) {
                    f43Var2.a(new q33(new i1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    qv5.e("callback");
                    throw null;
                }
        }
    }
}
