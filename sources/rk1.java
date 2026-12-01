// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rk1 extends pk1 {
    public final char a;
    public final char b;

    public rk1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // tk1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + tk1.d(this.a) + tk1.d(this.b) + "\")";
    }
}
