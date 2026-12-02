// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class i33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o33 b;

    public /* synthetic */ i33(o33 o33Var, byte b) {
        this.a = b;
        this.b = o33Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o33 o33Var = this.b;
        switch (b) {
            case 0:
                e43 e43Var = o33Var.f;
                if (e43Var != null) {
                    e43Var.a(new r23("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                    return;
                } else {
                    pv5.e("callback");
                    throw null;
                }
            default:
                e43 e43Var2 = o33Var.f;
                if (e43Var2 != null) {
                    e43Var2.a(new r23("No provider data returned.", (byte) 2));
                    return;
                } else {
                    pv5.e("callback");
                    throw null;
                }
        }
    }
}
