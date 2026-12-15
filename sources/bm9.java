// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm9 b;

    public /* synthetic */ bm9(fm9 fm9Var, byte b) {
        this.a = b;
        this.b = fm9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fm9 fm9Var = this.b;
        switch (b) {
            case 0:
                xl9 xl9Var = fm9Var.c;
                if (!xl9Var.k.isEmpty()) {
                    xl9Var.k.clear();
                    xl9Var.r();
                    break;
                }
                break;
            case 1:
                xl9 xl9Var2 = fm9Var.c;
                if (!xl9Var2.l.isEmpty()) {
                    xl9Var2.l.clear();
                    xl9Var2.r();
                    break;
                }
                break;
            case 2:
                xl9 xl9Var3 = fm9Var.c;
                if (!xl9Var3.m.isEmpty()) {
                    xl9Var3.m.clear();
                    xl9Var3.r();
                    break;
                }
                break;
            case 3:
                fm9Var.c.w(wl9.b);
                break;
            case 4:
                fm9Var.c.w(wl9.d);
                break;
            default:
                fm9Var.c.w(wl9.e);
                break;
        }
    }
}
