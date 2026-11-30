// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ak1 extends hk1 {
    public final hk1 a;
    public final hk1 b;

    public ak1(hk1 hk1Var, hk1 hk1Var2) {
        this.a = hk1Var;
        hk1Var2.getClass();
        this.b = hk1Var2;
    }

    @Override // hk1
    public final boolean b(char c) {
        return this.a.b(c) && this.b.b(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.a + ", " + this.b + ")";
    }
}
