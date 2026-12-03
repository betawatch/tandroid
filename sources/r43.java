// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class r43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t43 b;

    public /* synthetic */ r43(t43 t43Var, byte b) {
        this.a = b;
        this.b = t43Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t43 t43Var = this.b;
        switch (b) {
            case 0:
                e43 e43Var = t43Var.f;
                if (e43Var != null) {
                    e43Var.a(new r23("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    ov5.e("callback");
                    throw null;
                }
            default:
                e43 e43Var2 = t43Var.f;
                if (e43Var2 != null) {
                    e43Var2.a(new p33(new i1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    ov5.e("callback");
                    throw null;
                }
        }
    }
}
