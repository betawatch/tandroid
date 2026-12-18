// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class db9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gb9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ db9(gb9 gb9Var, int i, byte b) {
        this.a = b;
        this.b = gb9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gb9 gb9Var = this.b;
        switch (b) {
            case 0:
                gb9Var.b.f(i, gb9Var.d.i(i));
                break;
            default:
                gb9Var.b.f(i, gb9Var.d.i(i));
                break;
        }
    }
}
