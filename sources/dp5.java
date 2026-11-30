// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class dp5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gp5 b;

    public /* synthetic */ dp5(gp5 gp5Var, byte b) {
        this.a = b;
        this.b = gp5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gp5 gp5Var = this.b;
        switch (b) {
            case 0:
                lp5 lp5Var = gp5Var.h;
                ThreadLocal threadLocal = lp5.I;
                lp5Var.Q(true);
                break;
            case 1:
                gp5Var.h.u.remove(gp5Var.a.e);
                hl.d3(new dp5(gp5Var, (byte) 3));
                break;
            case 2:
                lp5 lp5Var2 = gp5Var.h;
                ThreadLocal threadLocal2 = lp5.I;
                lp5Var2.Q(true);
                break;
            default:
                zo5 zo5Var = gp5Var.a;
                lq7.f(zo5Var.o).k(lq7.Z1, zo5Var.e, 1);
                break;
        }
    }
}
