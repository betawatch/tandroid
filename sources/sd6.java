// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class sd6 extends td6 implements d76 {
    public final g76 e;
    public final /* synthetic */ sn7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd6(sn7 sn7Var, g76 g76Var, aw7 aw7Var) {
        super(sn7Var, aw7Var);
        this.f = sn7Var;
        this.e = g76Var;
    }

    @Override // d76
    public final void b(g76 g76Var, w66 w66Var) {
        g76 g76Var2 = this.e;
        x66 x66Var = g76Var2.m().b;
        if (x66Var == x66.a) {
            this.f.h(this.a);
            return;
        }
        x66 x66Var2 = null;
        while (x66Var2 != x66Var) {
            a(e());
            x66Var2 = x66Var;
            x66Var = g76Var2.m().b;
        }
    }

    @Override // td6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // td6
    public final boolean d(g76 g76Var) {
        return this.e == g76Var;
    }

    @Override // td6
    public final boolean e() {
        return this.e.m().b.compareTo(x66.d) >= 0;
    }
}
