// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class p07 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v07 b;
    public final /* synthetic */ yj8 c;

    public /* synthetic */ p07(v07 v07Var, yj8 yj8Var, byte b) {
        this.a = b;
        this.b = v07Var;
        this.c = yj8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yj8 yj8Var = this.c;
        v07 v07Var = this.b;
        switch (b) {
            case 0:
                v07Var.p.N(v07Var.f0(yj8Var));
                v07Var.l.w(yj8Var.q().a(17) ? yj8Var.y0() : xvb.a);
                break;
            default:
                v07Var.p.N(v07Var.f0(yj8Var));
                break;
        }
    }
}
