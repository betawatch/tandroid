// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class l73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o73 b;
    public final /* synthetic */ Throwable c;

    public /* synthetic */ l73(o73 o73Var, Throwable th, byte b) {
        this.a = b;
        this.b = o73Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        o73 o73Var = this.b;
        switch (b) {
            case 0:
                a73 a73Var = o73Var.f;
                if (a73Var != null) {
                    a73Var.v(new k63(new h1((byte) 26), th.getMessage()));
                    return;
                } else {
                    i46.f("callback");
                    throw null;
                }
            default:
                a73 a73Var2 = o73Var.f;
                if (a73Var2 != null) {
                    a73Var2.v(new m53(th.getMessage(), (byte) 2));
                    return;
                } else {
                    i46.f("callback");
                    throw null;
                }
        }
    }
}
