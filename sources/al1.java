// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class al1 extends hl1 {
    public final hl1 a;
    public final hl1 b;

    public al1(hl1 hl1Var, hl1 hl1Var2) {
        this.a = hl1Var;
        hl1Var2.getClass();
        this.b = hl1Var2;
    }

    @Override // hl1
    public final boolean b(char c) {
        return this.a.b(c) && this.b.b(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.a + ", " + this.b + ")";
    }
}
