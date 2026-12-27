// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class m73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n73 b;
    public final /* synthetic */ m53 c;

    public /* synthetic */ m73(n73 n73Var, m53 m53Var, byte b) {
        this.a = b;
        this.b = n73Var;
        this.c = m53Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m53 m53Var = this.c;
        n73 n73Var = this.b;
        switch (b) {
            case 0:
                z63 z63Var = n73Var.f;
                if (z63Var != null) {
                    z63Var.v(m53Var);
                    return;
                } else {
                    g46.f("callback");
                    throw null;
                }
            case 1:
                z63 z63Var2 = n73Var.f;
                if (z63Var2 != null) {
                    z63Var2.v(m53Var);
                    return;
                } else {
                    g46.f("callback");
                    throw null;
                }
            default:
                z63 z63Var3 = n73Var.f;
                if (z63Var3 != null) {
                    z63Var3.v(m53Var);
                    return;
                } else {
                    g46.f("callback");
                    throw null;
                }
        }
    }
}
