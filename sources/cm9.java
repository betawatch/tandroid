// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gm9 b;

    public /* synthetic */ cm9(gm9 gm9Var, byte b) {
        this.a = b;
        this.b = gm9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gm9 gm9Var = this.b;
        switch (b) {
            case 0:
                yl9 yl9Var = gm9Var.c;
                if (!yl9Var.k.isEmpty()) {
                    yl9Var.k.clear();
                    yl9Var.r();
                    break;
                }
                break;
            case 1:
                yl9 yl9Var2 = gm9Var.c;
                if (!yl9Var2.l.isEmpty()) {
                    yl9Var2.l.clear();
                    yl9Var2.r();
                    break;
                }
                break;
            case 2:
                yl9 yl9Var3 = gm9Var.c;
                if (!yl9Var3.m.isEmpty()) {
                    yl9Var3.m.clear();
                    yl9Var3.r();
                    break;
                }
                break;
            case 3:
                gm9Var.c.w(xl9.b);
                break;
            case 4:
                gm9Var.c.w(xl9.d);
                break;
            default:
                gm9Var.c.w(xl9.e);
                break;
        }
    }
}
