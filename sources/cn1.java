// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cn1 extends jn1 {
    public final jn1 a;
    public final jn1 b;

    public cn1(jn1 jn1Var, jn1 jn1Var2) {
        this.a = jn1Var;
        jn1Var2.getClass();
        this.b = jn1Var2;
    }

    @Override // jn1
    public final boolean b(char c) {
        return this.a.b(c) && this.b.b(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.a + ", " + this.b + ")";
    }
}
