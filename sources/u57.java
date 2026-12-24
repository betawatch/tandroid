// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class u57 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z57 b;
    public final /* synthetic */ br8 c;

    public /* synthetic */ u57(z57 z57Var, br8 br8Var, byte b) {
        this.a = b;
        this.b = z57Var;
        this.c = br8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        br8 br8Var = this.c;
        z57 z57Var = this.b;
        switch (b) {
            case 0:
                z57Var.p.X(z57Var.f0(br8Var));
                z57Var.l.w(br8Var.q().a(17) ? br8Var.y0() : y4c.a);
                break;
            default:
                z57Var.p.X(z57Var.f0(br8Var));
                break;
        }
    }
}
