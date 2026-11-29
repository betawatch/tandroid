// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class h07 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n07 b;
    public final /* synthetic */ zi8 c;

    public /* synthetic */ h07(n07 n07Var, zi8 zi8Var, byte b) {
        this.a = b;
        this.b = n07Var;
        this.c = zi8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zi8 zi8Var = this.c;
        n07 n07Var = this.b;
        switch (b) {
            case 0:
                n07Var.p.M(n07Var.f0(zi8Var));
                n07Var.l.w(zi8Var.q().a(17) ? zi8Var.y0() : cvb.a);
                break;
            default:
                n07Var.p.M(n07Var.f0(zi8Var));
                break;
        }
    }
}
