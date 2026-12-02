// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class q43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t43 b;
    public final /* synthetic */ Throwable c;

    public /* synthetic */ q43(t43 t43Var, Throwable th, byte b) {
        this.a = b;
        this.b = t43Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        t43 t43Var = this.b;
        switch (b) {
            case 0:
                e43 e43Var = t43Var.f;
                if (e43Var != null) {
                    e43Var.a(new p33(new i1((byte) 26), th.getMessage()));
                    return;
                } else {
                    pv5.e("callback");
                    throw null;
                }
            default:
                e43 e43Var2 = t43Var.f;
                if (e43Var2 != null) {
                    e43Var2.a(new r23(th.getMessage(), (byte) 2));
                    return;
                } else {
                    pv5.e("callback");
                    throw null;
                }
        }
    }
}
