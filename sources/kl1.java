// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
