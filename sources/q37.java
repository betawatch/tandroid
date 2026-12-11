// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class q37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w37 b;
    public final /* synthetic */ fo8 c;

    public /* synthetic */ q37(w37 w37Var, fo8 fo8Var, byte b) {
        this.a = b;
        this.b = w37Var;
        this.c = fo8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fo8 fo8Var = this.c;
        w37 w37Var = this.b;
        switch (b) {
            case 0:
                w37Var.p.S(w37Var.f0(fo8Var));
                w37Var.l.w(fo8Var.q().a(17) ? fo8Var.y0() : j0c.a);
                break;
            default:
                w37Var.p.S(w37Var.f0(fo8Var));
                break;
        }
    }
}
