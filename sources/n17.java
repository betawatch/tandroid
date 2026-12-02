// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class n17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t17 b;
    public final /* synthetic */ el8 c;

    public /* synthetic */ n17(t17 t17Var, el8 el8Var, byte b) {
        this.a = b;
        this.b = t17Var;
        this.c = el8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        el8 el8Var = this.c;
        t17 t17Var = this.b;
        switch (b) {
            case 0:
                t17Var.p.U(t17Var.f0(el8Var));
                t17Var.l.w(el8Var.q().a(17) ? el8Var.y0() : exb.a);
                break;
            default:
                t17Var.p.U(t17Var.f0(el8Var));
                break;
        }
    }
}
