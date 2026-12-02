// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class mk1 extends tk1 {
    public final tk1 a;
    public final tk1 b;

    public mk1(tk1 tk1Var, tk1 tk1Var2) {
        this.a = tk1Var;
        tk1Var2.getClass();
        this.b = tk1Var2;
    }

    @Override // tk1
    public final boolean b(char c) {
        return this.a.b(c) && this.b.b(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.a + ", " + this.b + ")";
    }
}
