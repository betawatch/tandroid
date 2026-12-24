// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ml1 extends kl1 {
    public final char a;
    public final char b;

    public ml1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // ol1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + ol1.d(this.a) + ol1.d(this.b) + "\")";
    }
}
