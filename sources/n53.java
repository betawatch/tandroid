// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class n53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p53 b;

    public /* synthetic */ n53(p53 p53Var, byte b) {
        this.a = b;
        this.b = p53Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p53 p53Var = this.b;
        switch (b) {
            case 0:
                a53 a53Var = p53Var.f;
                if (a53Var != null) {
                    a53Var.M(new n33("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    ey5.e("callback");
                    throw null;
                }
            default:
                a53 a53Var2 = p53Var.f;
                if (a53Var2 != null) {
                    a53Var2.M(new l43(new i1((byte) 26), "Upon handling create public key credential response, fido module giving null bytes indicating internal error"));
                    return;
                } else {
                    ey5.e("callback");
                    throw null;
                }
        }
    }
}
