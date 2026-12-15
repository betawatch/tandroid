// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class m47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r47 b;
    public final /* synthetic */ fp8 c;

    public /* synthetic */ m47(r47 r47Var, fp8 fp8Var, byte b) {
        this.a = b;
        this.b = r47Var;
        this.c = fp8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fp8 fp8Var = this.c;
        r47 r47Var = this.b;
        switch (b) {
            case 0:
                r47Var.p.S(r47Var.f0(fp8Var));
                r47Var.l.w(fp8Var.q().a(17) ? fp8Var.y0() : a2c.a);
                break;
            default:
                r47Var.p.S(r47Var.f0(fp8Var));
                break;
        }
    }
}
