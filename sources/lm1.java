// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lm1 extends jm1 {
    public final char a;
    public final char b;

    public lm1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // nm1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + nm1.d(this.a) + nm1.d(this.b) + "\")";
    }
}
