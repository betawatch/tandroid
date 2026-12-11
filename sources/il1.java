// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class il1 extends kl1 {
    public static final il1 c = new il1("CharMatcher.any()", (byte) 0);
    public static final il1 d = new il1("CharMatcher.ascii()", (byte) 1);
    public static final il1 e = new il1("CharMatcher.javaIsoControl()", (byte) 2);
    public static final il1 f = new il1("CharMatcher.none()", (byte) 3);
    public final String a;
    public final /* synthetic */ byte b;

    public il1(String str, byte b) {
        this.b = b;
        this.a = str;
    }

    @Override // ol1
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

    @Override // kl1, ol1
    public final ol1 c() {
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
