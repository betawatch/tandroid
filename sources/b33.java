// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class b33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d33 b;

    public /* synthetic */ b33(d33 d33Var, byte b) {
        this.a = b;
        this.b = d33Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d33 d33Var = this.b;
        switch (b) {
            case 0:
                p23 p23Var = d33Var.f;
                if (p23Var != null) {
                    p23Var.f(new d13("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    lv5.f("callback");
                    throw null;
                }
            default:
                p23 p23Var2 = d33Var.f;
                if (p23Var2 != null) {
                    p23Var2.f(new a23(new h1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    lv5.f("callback");
                    throw null;
                }
        }
    }
}
