// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ar1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ s99 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ ga9 n;
    public final /* synthetic */ u87 r;
    public final /* synthetic */ cw1 s;

    public ar1(cw1 cw1Var, boolean z, boolean z2, int i, boolean z3, s99 s99Var, float f, float f2, ga9 ga9Var, u87 u87Var) {
        this.s = cw1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = s99Var;
        this.f = f;
        this.h = f2;
        this.n = ga9Var;
        this.r = u87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        cw1 cw1Var = this.s;
        if (cw1Var.bd != null) {
            cw1Var.bd = null;
            if (this.b) {
                cw1Var.z6(new zq1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                cw1Var.z6(new lk1(this, this.r, (byte) 20));
            }
            cw1Var.M5(true);
        }
    }
}
