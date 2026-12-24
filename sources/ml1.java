// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
