// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class e63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i63 b;
    public final /* synthetic */ m53 c;

    public /* synthetic */ e63(i63 i63Var, m53 m53Var, byte b) {
        this.a = b;
        this.b = i63Var;
        this.c = m53Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        i63 i63Var = this.b;
        switch (b) {
            case 0:
                z63 z63Var = i63Var.f;
                if (z63Var != null) {
                    z63Var.v(obj);
                    return;
                } else {
                    g46.f("callback");
                    throw null;
                }
            default:
                z63 z63Var2 = i63Var.f;
                if (z63Var2 == null) {
                    g46.f("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new l53("No provider data returned", (byte) 2);
                }
                z63Var2.v(obj);
                return;
        }
    }
}
