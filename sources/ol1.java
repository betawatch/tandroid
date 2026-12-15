// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ol1 extends nl1 {
    public final /* synthetic */ byte a;
    public final char b;

    public /* synthetic */ ol1(char c, byte b) {
        this.a = b;
        this.b = c;
    }

    @Override // rl1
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

    @Override // nl1, rl1
    public final rl1 c() {
        switch (this.a) {
            case 0:
                return new ol1(this.b, (byte) 1);
            default:
                return new ol1(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + rl1.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + rl1.d(c) + "')";
        }
    }
}
