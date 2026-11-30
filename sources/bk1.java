// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
