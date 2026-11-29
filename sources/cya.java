// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cya {
    public oe7 a;
    public wqb b;
    public int c;
    public int d;
    public float e;

    public final void a(oe7 oe7Var) {
        this.a = oe7Var;
        if (oe7Var == null) {
            this.c = brb.v0(brb.A8, this.b);
            this.d = brb.v0(brb.s8, this.b);
            this.c = co2.f(this.e, this.c, 603979776);
            this.d = co2.f(this.e, this.d, -1);
            return;
        }
        int c = oe7Var.c(brb.I.o());
        int d = oe7Var.d(brb.I.o());
        wqb wqbVar = this.b;
        int f = co2.f(0.75f, d, c);
        int v0 = hm.B(f) > 0.721f ? brb.v0(brb.v6, wqbVar) : brb.a(0.08f, -0.08f, f);
        this.c = v0;
        this.d = hm.B(v0) > 0.721f ? -16777216 : -1;
        this.c = co2.f(this.e, this.c, 603979776);
        this.d = co2.f(this.e, this.d, -1);
    }
}
