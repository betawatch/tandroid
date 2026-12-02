// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class rk1 extends pk1 {
    public final char a;
    public final char b;

    public rk1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // tk1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + tk1.d(this.a) + tk1.d(this.b) + "\")";
    }
}
