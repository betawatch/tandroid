// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class el1 extends cl1 {
    public final char a;
    public final char b;

    public el1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // gl1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + gl1.d(this.a) + gl1.d(this.b) + "\")";
    }
}
