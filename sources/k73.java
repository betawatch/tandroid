// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class k73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n73 b;
    public final /* synthetic */ Throwable c;

    public /* synthetic */ k73(n73 n73Var, Throwable th, byte b) {
        this.a = b;
        this.b = n73Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        n73 n73Var = this.b;
        switch (b) {
            case 0:
                z63 z63Var = n73Var.f;
                if (z63Var != null) {
                    z63Var.v(new j63(new h1((byte) 26), th.getMessage()));
                    return;
                } else {
                    g46.f("callback");
                    throw null;
                }
            default:
                z63 z63Var2 = n73Var.f;
                if (z63Var2 != null) {
                    z63Var2.v(new l53(th.getMessage(), (byte) 2));
                    return;
                } else {
                    g46.f("callback");
                    throw null;
                }
        }
    }
}
