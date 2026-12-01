// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
