// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cn1 extends an1 {
    public final char a;
    public final char b;

    public cn1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // en1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + en1.d(this.a) + en1.d(this.b) + "\")";
    }
}
