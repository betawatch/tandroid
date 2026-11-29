// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cl1 extends bl1 {
    public final /* synthetic */ byte a;
    public final char b;

    public /* synthetic */ cl1(char c, byte b) {
        this.a = b;
        this.b = c;
    }

    @Override // fl1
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

    @Override // bl1, fl1
    public final fl1 c() {
        switch (this.a) {
            case 0:
                return new cl1(this.b, (byte) 1);
            default:
                return new cl1(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + fl1.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + fl1.d(c) + "')";
        }
    }
}
