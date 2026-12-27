// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class f63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j63 b;
    public final /* synthetic */ n53 c;

    public /* synthetic */ f63(j63 j63Var, n53 n53Var, byte b) {
        this.a = b;
        this.b = j63Var;
        this.c = n53Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        j63 j63Var = this.b;
        switch (b) {
            case 0:
                a73 a73Var = j63Var.f;
                if (a73Var != null) {
                    a73Var.v(obj);
                    return;
                } else {
                    i46.f("callback");
                    throw null;
                }
            default:
                a73 a73Var2 = j63Var.f;
                if (a73Var2 == null) {
                    i46.f("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new m53("No provider data returned", (byte) 2);
                }
                a73Var2.v(obj);
                return;
        }
    }
}
