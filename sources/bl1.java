// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class bl1 extends dl1 {
    public static final bl1 c = new bl1("CharMatcher.any()", (byte) 0);
    public static final bl1 d = new bl1("CharMatcher.ascii()", (byte) 1);
    public static final bl1 e = new bl1("CharMatcher.javaIsoControl()", (byte) 2);
    public static final bl1 f = new bl1("CharMatcher.none()", (byte) 3);
    public final String a;
    public final /* synthetic */ byte b;

    public bl1(String str, byte b) {
        this.b = b;
        this.a = str;
    }

    @Override // hl1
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

    @Override // dl1, hl1
    public final hl1 c() {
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
