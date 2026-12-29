// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tl1 extends rl1 {
    public final char a;
    public final char b;

    public tl1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // vl1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + vl1.d(this.a) + vl1.d(this.b) + "\")";
    }
}
