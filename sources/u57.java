// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
