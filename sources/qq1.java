// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qq1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ c99 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ p99 n;
    public final /* synthetic */ z77 r;
    public final /* synthetic */ wu1 s;

    public qq1(wu1 wu1Var, boolean z, boolean z2, int i, boolean z3, c99 c99Var, float f, float f2, p99 p99Var, z77 z77Var) {
        this.s = wu1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = c99Var;
        this.f = f;
        this.h = f2;
        this.n = p99Var;
        this.r = z77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        wu1 wu1Var = this.s;
        if (wu1Var.sd != null) {
            wu1Var.sd = null;
            if (this.b) {
                wu1Var.G6(new pq1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                wu1Var.G6(new xi1(this, this.r, (byte) 21));
            }
            wu1Var.T5(true);
        }
    }
}
