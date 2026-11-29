// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dl1 extends bl1 {
    public final char a;
    public final char b;

    public dl1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // fl1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + fl1.d(this.a) + fl1.d(this.b) + "\")";
    }
}
