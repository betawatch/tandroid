// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class kl1 extends rl1 {
    public final rl1 a;
    public final rl1 b;

    public kl1(rl1 rl1Var, rl1 rl1Var2) {
        this.a = rl1Var;
        rl1Var2.getClass();
        this.b = rl1Var2;
    }

    @Override // rl1
    public final boolean b(char c) {
        return this.a.b(c) && this.b.b(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.a + ", " + this.b + ")";
    }
}
