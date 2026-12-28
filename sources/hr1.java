// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hr1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ vc9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ id9 n;
    public final /* synthetic */ xa7 r;
    public final /* synthetic */ yv1 s;

    public hr1(yv1 yv1Var, boolean z, boolean z2, int i, boolean z3, vc9 vc9Var, float f, float f2, id9 id9Var, xa7 xa7Var) {
        this.s = yv1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = vc9Var;
        this.f = f;
        this.h = f2;
        this.n = id9Var;
        this.r = xa7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        yv1 yv1Var = this.s;
        if (yv1Var.sd != null) {
            yv1Var.sd = null;
            if (this.b) {
                yv1Var.G6(new gr1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                yv1Var.G6(new nj1(this, this.r, (byte) 21));
            }
            yv1Var.T5(true);
        }
    }
}
