// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dn1 extends bn1 {
    public final char a;
    public final char b;

    public dn1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // fn1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + fn1.d(this.a) + fn1.d(this.b) + "\")";
    }
}
