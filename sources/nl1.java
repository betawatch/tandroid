// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class nl1 extends ul1 {
    public final ul1 a;
    public final ul1 b;

    public nl1(ul1 ul1Var, ul1 ul1Var2) {
        this.a = ul1Var;
        ul1Var2.getClass();
        this.b = ul1Var2;
    }

    @Override // ul1
    public final boolean b(char c) {
        return this.a.b(c) && this.b.b(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.a + ", " + this.b + ")";
    }
}
