// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
