// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jq1 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ o59 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float h;
    public final /* synthetic */ a69 n;
    public final /* synthetic */ n57 r;
    public final /* synthetic */ ku1 s;

    public jq1(ku1 ku1Var, boolean z, boolean z2, int i, boolean z3, o59 o59Var, float f, float f2, a69 a69Var, n57 n57Var) {
        this.s = ku1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = o59Var;
        this.f = f;
        this.h = f2;
        this.n = a69Var;
        this.r = n57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        ku1 ku1Var = this.s;
        if (ku1Var.sd != null) {
            ku1Var.sd = null;
            if (this.b) {
                ku1Var.G6(new iq1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
            } else {
                ku1Var.G6(new qi1(this, this.r, (byte) 21));
            }
            ku1Var.T5(true);
        }
    }
}
