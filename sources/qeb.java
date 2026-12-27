// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qeb {
    public aq7 a;
    public krd b;
    public int c;
    public int d;
    public float e;

    public final void a(aq7 aq7Var) {
        this.a = aq7Var;
        if (aq7Var == null) {
            this.c = ord.u0(ord.u8, this.b);
            this.d = ord.u0(ord.m8, this.b);
            this.c = gr2.f(this.e, this.c, 603979776);
            this.d = gr2.f(this.e, this.d, -1);
            return;
        }
        int c = aq7Var.c(ord.I.o());
        int d = aq7Var.d(ord.I.o());
        krd krdVar = this.b;
        int f = gr2.f(0.75f, d, c);
        int u0 = an.B(f) > 0.721f ? ord.u0(ord.p6, krdVar) : ord.a(0.08f, -0.08f, f);
        this.c = u0;
        this.d = an.B(u0) > 0.721f ? -16777216 : -1;
        this.c = gr2.f(this.e, this.c, 603979776);
        this.d = gr2.f(this.e, this.d, -1);
    }
}
