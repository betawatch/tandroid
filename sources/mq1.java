// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mq1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ y89 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ m99 n;
    public final /* synthetic */ a87 r;
    public final /* synthetic */ ov1 s;

    public mq1(ov1 ov1Var, boolean z, boolean z2, int i, boolean z3, y89 y89Var, float f, float f2, m99 m99Var, a87 a87Var) {
        this.s = ov1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = y89Var;
        this.f = f;
        this.h = f2;
        this.n = m99Var;
        this.r = a87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        ov1 ov1Var = this.s;
        if (ov1Var.bd != null) {
            ov1Var.bd = null;
            if (this.b) {
                ov1Var.y6(new lq1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                ov1Var.y6(new xj1(this, this.r, (byte) 20));
            }
            ov1Var.L5(true);
        }
    }
}
