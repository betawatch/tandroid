// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class en1 extends ln1 {
    public final ln1 a;
    public final ln1 b;

    public en1(ln1 ln1Var, ln1 ln1Var2) {
        this.a = ln1Var;
        ln1Var2.getClass();
        this.b = ln1Var2;
    }

    @Override // ln1
    public final boolean b(char c) {
        return this.a.b(c) && this.b.b(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.a + ", " + this.b + ")";
    }
}
