// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class fl1 extends dl1 {
    public final char a;
    public final char b;

    public fl1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // hl1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + hl1.d(this.a) + hl1.d(this.b) + "\")";
    }
}
