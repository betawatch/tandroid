// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi9 b;

    public /* synthetic */ si9(vi9 vi9Var, byte b) {
        this.a = b;
        this.b = vi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vi9 vi9Var = this.b;
        switch (b) {
            case 0:
                oi9 oi9Var = vi9Var.c;
                if (!oi9Var.k.isEmpty()) {
                    oi9Var.k.clear();
                    oi9Var.p();
                    break;
                }
                break;
            case 1:
                oi9 oi9Var2 = vi9Var.c;
                if (!oi9Var2.l.isEmpty()) {
                    oi9Var2.l.clear();
                    oi9Var2.p();
                    break;
                }
                break;
            case 2:
                oi9 oi9Var3 = vi9Var.c;
                if (!oi9Var3.m.isEmpty()) {
                    oi9Var3.m.clear();
                    oi9Var3.p();
                    break;
                }
                break;
            case 3:
                vi9Var.c.t(ni9.a);
                break;
            case 4:
                vi9Var.c.t(ni9.b);
                break;
            default:
                vi9Var.c.t(ni9.c);
                break;
        }
    }
}
