// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
