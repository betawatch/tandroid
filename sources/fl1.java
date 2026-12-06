// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fl1 extends ml1 {
    public final ml1 a;
    public final ml1 b;

    public fl1(ml1 ml1Var, ml1 ml1Var2) {
        this.a = ml1Var;
        ml1Var2.getClass();
        this.b = ml1Var2;
    }

    @Override // ml1
    public final boolean b(char c) {
        return this.a.b(c) && this.b.b(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.a + ", " + this.b + ")";
    }
}
