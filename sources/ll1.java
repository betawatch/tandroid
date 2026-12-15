// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ll1 extends nl1 {
    public static final ll1 c = new ll1("CharMatcher.any()", (byte) 0);
    public static final ll1 d = new ll1("CharMatcher.ascii()", (byte) 1);
    public static final ll1 e = new ll1("CharMatcher.javaIsoControl()", (byte) 2);
    public static final ll1 f = new ll1("CharMatcher.none()", (byte) 3);
    public final String a;
    public final /* synthetic */ byte b;

    public ll1(String str, byte b) {
        this.b = b;
        this.a = str;
    }

    @Override // rl1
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

    @Override // nl1, rl1
    public final rl1 c() {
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
