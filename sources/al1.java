// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class al1 extends yk1 {
    public final char a;
    public final char b;

    public al1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // cl1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + cl1.d(this.a) + cl1.d(this.b) + "\")";
    }
}
