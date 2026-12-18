// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g00 b;

    public /* synthetic */ rq1(g00 g00Var, byte b) {
        this.a = b;
        this.b = g00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g00 g00Var = this.b;
        switch (b) {
            case 0:
                cm.H3(g00Var);
                break;
            default:
                lw8 lw8Var = (lw8) g00Var.j2;
                bf2 bf2Var = lw8Var.n;
                if (bf2Var != null && bf2Var.getDelegate() != null) {
                    lw8Var.n.getDelegate().k1(lw8Var.n, false);
                    break;
                }
                break;
        }
    }
}
