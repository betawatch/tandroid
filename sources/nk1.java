// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class nk1 extends pk1 {
    public static final nk1 c = new nk1("CharMatcher.any()", (byte) 0);
    public static final nk1 d = new nk1("CharMatcher.ascii()", (byte) 1);
    public static final nk1 e = new nk1("CharMatcher.javaIsoControl()", (byte) 2);
    public static final nk1 f = new nk1("CharMatcher.none()", (byte) 3);
    public final String a;
    public final /* synthetic */ byte b;

    public nk1(String str, byte b) {
        this.b = b;
        this.a = str;
    }

    @Override // tk1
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

    @Override // pk1, tk1
    public final tk1 c() {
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
