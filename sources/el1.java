// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class el1 extends cl1 {
    public final char a;
    public final char b;

    public el1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // gl1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + gl1.d(this.a) + gl1.d(this.b) + "\")";
    }
}
