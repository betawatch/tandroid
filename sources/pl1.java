// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pl1 extends rl1 {
    public static final pl1 c = new pl1("CharMatcher.any()", (byte) 0);
    public static final pl1 d = new pl1("CharMatcher.ascii()", (byte) 1);
    public static final pl1 e = new pl1("CharMatcher.javaIsoControl()", (byte) 2);
    public static final pl1 f = new pl1("CharMatcher.none()", (byte) 3);
    public final String a;
    public final /* synthetic */ byte b;

    public pl1(String str, byte b) {
        this.b = b;
        this.a = str;
    }

    @Override // vl1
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

    @Override // rl1, vl1
    public final vl1 c() {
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
