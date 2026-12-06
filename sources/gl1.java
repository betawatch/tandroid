// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gl1 extends il1 {
    public static final gl1 c = new gl1("CharMatcher.any()", (byte) 0);
    public static final gl1 d = new gl1("CharMatcher.ascii()", (byte) 1);
    public static final gl1 e = new gl1("CharMatcher.javaIsoControl()", (byte) 2);
    public static final gl1 f = new gl1("CharMatcher.none()", (byte) 3);
    public final String a;
    public final /* synthetic */ byte b;

    public gl1(String str, byte b) {
        this.b = b;
        this.a = str;
    }

    @Override // ml1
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

    @Override // il1, ml1
    public final ml1 c() {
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
