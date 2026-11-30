// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class oz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz6 b;
    public final /* synthetic */ qi8 c;

    public /* synthetic */ oz6(uz6 uz6Var, qi8 qi8Var, byte b) {
        this.a = b;
        this.b = uz6Var;
        this.c = qi8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qi8 qi8Var = this.c;
        uz6 uz6Var = this.b;
        switch (b) {
            case 0:
                uz6Var.p.N(uz6Var.f0(qi8Var));
                uz6Var.l.w(qi8Var.q().a(17) ? qi8Var.y0() : qub.a);
                break;
            default:
                uz6Var.p.N(uz6Var.f0(qi8Var));
                break;
        }
    }
}
