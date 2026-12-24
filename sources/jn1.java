// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jn1 extends hn1 {
    public final char a;
    public final char b;

    public jn1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // ln1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + ln1.d(this.a) + ln1.d(this.b) + "\")";
    }
}
