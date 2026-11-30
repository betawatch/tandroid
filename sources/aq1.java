// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class aq1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ q69 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ e79 n;
    public final /* synthetic */ y57 r;
    public final /* synthetic */ cv1 s;

    public aq1(cv1 cv1Var, boolean z, boolean z2, int i, boolean z3, q69 q69Var, float f, float f2, e79 e79Var, y57 y57Var) {
        this.s = cv1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = q69Var;
        this.f = f;
        this.h = f2;
        this.n = e79Var;
        this.r = y57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        cv1 cv1Var = this.s;
        if (cv1Var.Yc != null) {
            cv1Var.Yc = null;
            if (this.b) {
                cv1Var.y6(new zp1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                cv1Var.y6(new lj1(this, this.r, (byte) 20));
            }
            cv1Var.L5(true);
        }
    }
}
