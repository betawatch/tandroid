// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pk1 extends rk1 {
    public static final pk1 c = new pk1("CharMatcher.any()", (byte) 0);
    public static final pk1 d = new pk1("CharMatcher.ascii()", (byte) 1);
    public static final pk1 e = new pk1("CharMatcher.javaIsoControl()", (byte) 2);
    public static final pk1 f = new pk1("CharMatcher.none()", (byte) 3);
    public final String a;
    public final /* synthetic */ byte b;

    public pk1(String str, byte b) {
        this.b = b;
        this.a = str;
    }

    @Override // vk1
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

    @Override // rk1, vk1
    public final vk1 c() {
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
