// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ss1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ wk9 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ kl9 n;
    public final /* synthetic */ hh7 r;
    public final /* synthetic */ qx1 s;

    public ss1(qx1 qx1Var, boolean z, boolean z2, int i, boolean z3, wk9 wk9Var, float f, float f2, kl9 kl9Var, hh7 hh7Var) {
        this.s = qx1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = wk9Var;
        this.f = f;
        this.h = f2;
        this.n = kl9Var;
        this.r = hh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        qx1 qx1Var = this.s;
        if (qx1Var.sd != null) {
            qx1Var.sd = null;
            if (this.b) {
                qx1Var.G6(new rs1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                qx1Var.G6(new wk1(this, this.r, (byte) 21));
            }
            qx1Var.T5(true);
        }
    }
}
