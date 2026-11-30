// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bk1 extends dk1 {
    public static final bk1 c = new bk1("CharMatcher.any()", (byte) 0);
    public static final bk1 d = new bk1("CharMatcher.ascii()", (byte) 1);
    public static final bk1 e = new bk1("CharMatcher.javaIsoControl()", (byte) 2);
    public static final bk1 f = new bk1("CharMatcher.none()", (byte) 3);
    public final String a;
    public final /* synthetic */ byte b;

    public bk1(String str, byte b) {
        this.b = b;
        this.a = str;
    }

    @Override // hk1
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

    @Override // dk1, hk1
    public final hk1 c() {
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
