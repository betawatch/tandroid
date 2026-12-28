// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ol1 extends ql1 {
    public static final ol1 c = new ol1("CharMatcher.any()", (byte) 0);
    public static final ol1 d = new ol1("CharMatcher.ascii()", (byte) 1);
    public static final ol1 e = new ol1("CharMatcher.javaIsoControl()", (byte) 2);
    public static final ol1 f = new ol1("CharMatcher.none()", (byte) 3);
    public final String a;
    public final /* synthetic */ byte b;

    public ol1(String str, byte b) {
        this.b = b;
        this.a = str;
    }

    @Override // ul1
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

    @Override // ql1, ul1
    public final ul1 c() {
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
