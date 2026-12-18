// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ct9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gt9 b;

    public /* synthetic */ ct9(gt9 gt9Var, byte b) {
        this.a = b;
        this.b = gt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gt9 gt9Var = this.b;
        switch (b) {
            case 0:
                ys9 ys9Var = gt9Var.c;
                if (!ys9Var.l.isEmpty()) {
                    ys9Var.l.clear();
                    ys9Var.r();
                    break;
                }
                break;
            case 1:
                ys9 ys9Var2 = gt9Var.c;
                if (!ys9Var2.m.isEmpty()) {
                    ys9Var2.m.clear();
                    ys9Var2.r();
                    break;
                }
                break;
            case 2:
                ys9 ys9Var3 = gt9Var.c;
                if (!ys9Var3.n.isEmpty()) {
                    ys9Var3.n.clear();
                    ys9Var3.r();
                    break;
                }
                break;
            case 3:
                gt9Var.c.w(xs9.b);
                break;
            case 4:
                gt9Var.c.w(xs9.d);
                break;
            default:
                gt9Var.c.w(xs9.e);
                break;
        }
    }
}
