// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class sl1 extends ql1 {
    public final char a;
    public final char b;

    public sl1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // ul1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + ul1.d(this.a) + ul1.d(this.b) + "\")";
    }
}
