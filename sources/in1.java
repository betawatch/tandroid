// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class in1 extends hn1 {
    public final /* synthetic */ byte a;
    public final char b;

    public /* synthetic */ in1(char c, byte b) {
        this.a = b;
        this.b = c;
    }

    @Override // ln1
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

    @Override // hn1, ln1
    public final ln1 c() {
        switch (this.a) {
            case 0:
                return new in1(this.b, (byte) 1);
            default:
                return new in1(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + ln1.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + ln1.d(c) + "')";
        }
    }
}
