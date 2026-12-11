// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hl1 extends ol1 {
    public final ol1 a;
    public final ol1 b;

    public hl1(ol1 ol1Var, ol1 ol1Var2) {
        this.a = ol1Var;
        ol1Var2.getClass();
        this.b = ol1Var2;
    }

    @Override // ol1
    public final boolean b(char c) {
        return this.a.b(c) && this.b.b(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.a + ", " + this.b + ")";
    }
}
