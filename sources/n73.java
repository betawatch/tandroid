// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class n73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o73 b;
    public final /* synthetic */ n53 c;

    public /* synthetic */ n73(o73 o73Var, n53 n53Var, byte b) {
        this.a = b;
        this.b = o73Var;
        this.c = n53Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n53 n53Var = this.c;
        o73 o73Var = this.b;
        switch (b) {
            case 0:
                a73 a73Var = o73Var.f;
                if (a73Var != null) {
                    a73Var.v(n53Var);
                    return;
                } else {
                    i46.f("callback");
                    throw null;
                }
            case 1:
                a73 a73Var2 = o73Var.f;
                if (a73Var2 != null) {
                    a73Var2.v(n53Var);
                    return;
                } else {
                    i46.f("callback");
                    throw null;
                }
            default:
                a73 a73Var3 = o73Var.f;
                if (a73Var3 != null) {
                    a73Var3.v(n53Var);
                    return;
                } else {
                    i46.f("callback");
                    throw null;
                }
        }
    }
}
