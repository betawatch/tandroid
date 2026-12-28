// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class rl1 extends ql1 {
    public final /* synthetic */ byte a;
    public final char b;

    public /* synthetic */ rl1(char c, byte b) {
        this.a = b;
        this.b = c;
    }

    @Override // ul1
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

    @Override // ql1, ul1
    public final ul1 c() {
        switch (this.a) {
            case 0:
                return new rl1(this.b, (byte) 1);
            default:
                return new rl1(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + ul1.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + ul1.d(c) + "')";
        }
    }
}
