// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class al1 extends cl1 {
    public static final al1 c = new al1("CharMatcher.any()", (byte) 0);
    public static final al1 d = new al1("CharMatcher.ascii()", (byte) 1);
    public static final al1 e = new al1("CharMatcher.javaIsoControl()", (byte) 2);
    public static final al1 f = new al1("CharMatcher.none()", (byte) 3);
    public final String a;
    public final /* synthetic */ byte b;

    public al1(String str, byte b) {
        this.b = b;
        this.a = str;
    }

    @Override // gl1
    public final boolean b(char c2) {
        switch (this.b) {
            case 0:
                return true;
            case 1:
                return c2 <= 127;
            case 2:
                return c2 <= 31 || (c2 >= 127 && c2 <= 159);
            default:
                return false;
        }
    }

    @Override // cl1, gl1
    public final gl1 c() {
        switch (this.b) {
            case 0:
                return f;
            case 3:
                return c;
            default:
                return super.c();
        }
    }

    public final String toString() {
        return this.a;
    }
}
