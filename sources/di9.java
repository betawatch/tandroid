// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gi9 b;

    public /* synthetic */ di9(gi9 gi9Var, byte b) {
        this.a = b;
        this.b = gi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gi9 gi9Var = this.b;
        switch (b) {
            case 0:
                zh9 zh9Var = gi9Var.c;
                if (!zh9Var.k.isEmpty()) {
                    zh9Var.k.clear();
                    zh9Var.p();
                    break;
                }
                break;
            case 1:
                zh9 zh9Var2 = gi9Var.c;
                if (!zh9Var2.l.isEmpty()) {
                    zh9Var2.l.clear();
                    zh9Var2.p();
                    break;
                }
                break;
            case 2:
                zh9 zh9Var3 = gi9Var.c;
                if (!zh9Var3.m.isEmpty()) {
                    zh9Var3.m.clear();
                    zh9Var3.p();
                    break;
                }
                break;
            case 3:
                gi9Var.c.t(yh9.a);
                break;
            case 4:
                gi9Var.c.t(yh9.b);
                break;
            default:
                gi9Var.c.t(yh9.c);
                break;
        }
    }
}
