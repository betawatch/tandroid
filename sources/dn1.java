// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dn1 extends fn1 {
    public static final dn1 c = new dn1("CharMatcher.any()", (byte) 0);
    public static final dn1 d = new dn1("CharMatcher.ascii()", (byte) 1);
    public static final dn1 e = new dn1("CharMatcher.javaIsoControl()", (byte) 2);
    public static final dn1 f = new dn1("CharMatcher.none()", (byte) 3);
    public final String a;
    public final /* synthetic */ byte b;

    public dn1(String str, byte b) {
        this.b = b;
        this.a = str;
    }

    @Override // jn1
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

    @Override // fn1, jn1
    public final jn1 c() {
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
