// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
