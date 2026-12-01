// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
