// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hm1 extends jm1 {
    public static final hm1 c = new hm1("CharMatcher.any()", (byte) 0);
    public static final hm1 d = new hm1("CharMatcher.ascii()", (byte) 1);
    public static final hm1 e = new hm1("CharMatcher.javaIsoControl()", (byte) 2);
    public static final hm1 f = new hm1("CharMatcher.none()", (byte) 3);
    public final String a;
    public final /* synthetic */ byte b;

    public hm1(String str, byte b) {
        this.b = b;
        this.a = str;
    }

    @Override // nm1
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

    @Override // jm1, nm1
    public final nm1 c() {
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
