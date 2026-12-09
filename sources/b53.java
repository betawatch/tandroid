// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class b53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d53 b;

    public /* synthetic */ b53(d53 d53Var, byte b) {
        this.a = b;
        this.b = d53Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d53 d53Var = this.b;
        switch (b) {
            case 0:
                p43 p43Var = d53Var.f;
                if (p43Var != null) {
                    p43Var.F(new c33("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
            default:
                p43 p43Var2 = d53Var.f;
                if (p43Var2 != null) {
                    p43Var2.F(new a43(new i1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
        }
    }
}
