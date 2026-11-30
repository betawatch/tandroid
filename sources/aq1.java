// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class aq1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ w79 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ k89 n;
    public final /* synthetic */ a77 r;
    public final /* synthetic */ cv1 s;

    public aq1(cv1 cv1Var, boolean z, boolean z2, int i, boolean z3, w79 w79Var, float f, float f2, k89 k89Var, a77 a77Var) {
        this.s = cv1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = w79Var;
        this.f = f;
        this.h = f2;
        this.n = k89Var;
        this.r = a77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        cv1 cv1Var = this.s;
        if (cv1Var.bd != null) {
            cv1Var.bd = null;
            if (this.b) {
                cv1Var.y6(new zp1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                cv1Var.y6(new lj1(this, this.r, (byte) 20));
            }
            cv1Var.L5(true);
        }
    }
}
