// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
