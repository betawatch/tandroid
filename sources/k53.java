// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class k53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o53 b;
    public final /* synthetic */ t43 c;

    public /* synthetic */ k53(o53 o53Var, t43 t43Var, byte b) {
        this.a = b;
        this.b = o53Var;
        this.c = t43Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        o53 o53Var = this.b;
        switch (b) {
            case 0:
                e63 e63Var = o53Var.f;
                if (e63Var != null) {
                    e63Var.b(obj);
                    return;
                } else {
                    j36.e("callback");
                    throw null;
                }
            default:
                e63 e63Var2 = o53Var.f;
                if (e63Var2 == null) {
                    j36.e("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new s43("No provider data returned", (byte) 2);
                }
                e63Var2.b(obj);
                return;
        }
    }
}
