// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
