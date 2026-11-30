// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fk1 extends dk1 {
    public final char a;
    public final char b;

    public fk1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // hk1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + hk1.d(this.a) + hk1.d(this.b) + "\")";
    }
}
