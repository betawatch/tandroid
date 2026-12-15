// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class q47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v47 b;
    public final /* synthetic */ jp8 c;

    public /* synthetic */ q47(v47 v47Var, jp8 jp8Var, byte b) {
        this.a = b;
        this.b = v47Var;
        this.c = jp8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jp8 jp8Var = this.c;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                v47Var.p.S(v47Var.f0(jp8Var));
                v47Var.l.w(jp8Var.q().a(17) ? jp8Var.y0() : j2c.a);
                break;
            default:
                v47Var.p.S(v47Var.f0(jp8Var));
                break;
        }
    }
}
