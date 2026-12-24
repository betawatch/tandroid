// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fn1 extends hn1 {
    public static final fn1 c = new fn1("CharMatcher.any()", (byte) 0);
    public static final fn1 d = new fn1("CharMatcher.ascii()", (byte) 1);
    public static final fn1 e = new fn1("CharMatcher.javaIsoControl()", (byte) 2);
    public static final fn1 f = new fn1("CharMatcher.none()", (byte) 3);
    public final String a;
    public final /* synthetic */ byte b;

    public fn1(String str, byte b) {
        this.b = b;
        this.a = str;
    }

    @Override // ln1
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

    @Override // hn1, ln1
    public final ln1 c() {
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
