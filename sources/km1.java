// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class km1 extends jm1 {
    public final /* synthetic */ byte a;
    public final char b;

    public /* synthetic */ km1(char c, byte b) {
        this.a = b;
        this.b = c;
    }

    @Override // nm1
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

    @Override // jm1, nm1
    public final nm1 c() {
        switch (this.a) {
            case 0:
                return new km1(this.b, (byte) 1);
            default:
                return new km1(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + nm1.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + nm1.d(c) + "')";
        }
    }
}
