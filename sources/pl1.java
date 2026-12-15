// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pl1 extends nl1 {
    public final char a;
    public final char b;

    public pl1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // rl1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + rl1.d(this.a) + rl1.d(this.b) + "\")";
    }
}
