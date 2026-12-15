// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class p47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u47 b;
    public final /* synthetic */ ip8 c;

    public /* synthetic */ p47(u47 u47Var, ip8 ip8Var, byte b) {
        this.a = b;
        this.b = u47Var;
        this.c = ip8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ip8 ip8Var = this.c;
        u47 u47Var = this.b;
        switch (b) {
            case 0:
                u47Var.p.S(u47Var.f0(ip8Var));
                u47Var.l.w(ip8Var.q().a(17) ? ip8Var.y0() : h2c.a);
                break;
            default:
                u47Var.p.S(u47Var.f0(ip8Var));
                break;
        }
    }
}
