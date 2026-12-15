// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
