// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cn1 extends bn1 {
    public final /* synthetic */ byte a;
    public final char b;

    public /* synthetic */ cn1(char c, byte b) {
        this.a = b;
        this.b = c;
    }

    @Override // fn1
    public final boolean b(char c) {
        switch (this.a) {
            case 0:
                if (c == this.b) {
                }
                break;
            default:
                if (c != this.b) {
                }
                break;
        }
        return false;
    }

    @Override // bn1, fn1
    public final fn1 c() {
        switch (this.a) {
            case 0:
                return new cn1(this.b, (byte) 1);
            default:
                return new cn1(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + fn1.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + fn1.d(c) + "')";
        }
    }
}
