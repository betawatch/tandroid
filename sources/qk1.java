// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qk1 extends pk1 {
    public final /* synthetic */ byte a;
    public final char b;

    public /* synthetic */ qk1(char c, byte b) {
        this.a = b;
        this.b = c;
    }

    @Override // tk1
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

    @Override // pk1, tk1
    public final tk1 c() {
        switch (this.a) {
            case 0:
                return new qk1(this.b, (byte) 1);
            default:
                return new qk1(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + tk1.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + tk1.d(c) + "')";
        }
    }
}
