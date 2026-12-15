// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
