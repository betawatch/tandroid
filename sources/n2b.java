// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class n2b {
    public ah7 a;
    public hvb b;
    public int c;
    public int d;
    public float e;

    public final void a(ah7 ah7Var) {
        this.a = ah7Var;
        if (ah7Var == null) {
            this.c = lvb.v0(lvb.A8, this.b);
            this.d = lvb.v0(lvb.s8, this.b);
            this.c = mo2.f(this.e, this.c, 603979776);
            this.d = mo2.f(this.e, this.d, -1);
            return;
        }
        int c = ah7Var.c(lvb.I.o());
        int d = ah7Var.d(lvb.I.o());
        hvb hvbVar = this.b;
        int f = mo2.f(0.75f, d, c);
        int v0 = pl.B(f) > 0.721f ? lvb.v0(lvb.v6, hvbVar) : lvb.a(0.08f, -0.08f, f);
        this.c = v0;
        this.d = pl.B(v0) > 0.721f ? -16777216 : -1;
        this.c = mo2.f(this.e, this.c, 603979776);
        this.d = mo2.f(this.e, this.d, -1);
    }
}
