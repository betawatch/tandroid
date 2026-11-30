// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
