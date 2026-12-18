// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gm1 extends nm1 {
    public final nm1 a;
    public final nm1 b;

    public gm1(nm1 nm1Var, nm1 nm1Var2) {
        this.a = nm1Var;
        nm1Var2.getClass();
        this.b = nm1Var2;
    }

    @Override // nm1
    public final boolean b(char c) {
        return this.a.b(c) && this.b.b(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.a + ", " + this.b + ")";
    }
}
