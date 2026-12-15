// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pl1 extends nl1 {
    public final char a;
    public final char b;

    public pl1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // rl1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + rl1.d(this.a) + rl1.d(this.b) + "\")";
    }
}
