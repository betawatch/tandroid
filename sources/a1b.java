// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class a1b {
    public qg7 a;
    public stb b;
    public int c;
    public int d;
    public float e;

    public final void a(qg7 qg7Var) {
        this.a = qg7Var;
        if (qg7Var == null) {
            this.c = wtb.v0(wtb.A8, this.b);
            this.d = wtb.v0(wtb.s8, this.b);
            this.c = mo2.f(this.e, this.c, 603979776);
            this.d = mo2.f(this.e, this.d, -1);
            return;
        }
        int c = qg7Var.c(wtb.I.o());
        int d = qg7Var.d(wtb.I.o());
        stb stbVar = this.b;
        int f = mo2.f(0.75f, d, c);
        int v0 = pl.B(f) > 0.721f ? wtb.v0(wtb.v6, stbVar) : wtb.a(0.08f, -0.08f, f);
        this.c = v0;
        this.d = pl.B(v0) > 0.721f ? -16777216 : -1;
        this.c = mo2.f(this.e, this.c, 603979776);
        this.d = mo2.f(this.e, this.d, -1);
    }
}
