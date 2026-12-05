// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ce6 extends de6 implements m76 {
    public final p76 e;
    public final /* synthetic */ do7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce6(do7 do7Var, p76 p76Var, jx7 jx7Var) {
        super(do7Var, jx7Var);
        this.f = do7Var;
        this.e = p76Var;
    }

    @Override // m76
    public final void b(p76 p76Var, f76 f76Var) {
        p76 p76Var2 = this.e;
        g76 g76Var = p76Var2.m().b;
        if (g76Var == g76.a) {
            this.f.h(this.a);
            return;
        }
        g76 g76Var2 = null;
        while (g76Var2 != g76Var) {
            a(e());
            g76Var2 = g76Var;
            g76Var = p76Var2.m().b;
        }
    }

    @Override // de6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // de6
    public final boolean d(p76 p76Var) {
        return this.e == p76Var;
    }

    @Override // de6
    public final boolean e() {
        return this.e.m().b.compareTo(g76.d) >= 0;
    }
}
