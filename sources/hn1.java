// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hn1 extends fn1 {
    public final char a;
    public final char b;

    public hn1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // jn1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + jn1.d(this.a) + jn1.d(this.b) + "\")";
    }
}
