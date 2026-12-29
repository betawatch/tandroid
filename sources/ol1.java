// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ol1 extends vl1 {
    public final vl1 a;
    public final vl1 b;

    public ol1(vl1 vl1Var, vl1 vl1Var2) {
        this.a = vl1Var;
        vl1Var2.getClass();
        this.b = vl1Var2;
    }

    @Override // vl1
    public final boolean b(char c) {
        return this.a.b(c) && this.b.b(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.a + ", " + this.b + ")";
    }
}
