// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sl1 extends rl1 {
    public final /* synthetic */ byte a;
    public final char b;

    public /* synthetic */ sl1(char c, byte b) {
        this.a = b;
        this.b = c;
    }

    @Override // vl1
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

    @Override // rl1, vl1
    public final vl1 c() {
        switch (this.a) {
            case 0:
                return new sl1(this.b, (byte) 1);
            default:
                return new sl1(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + vl1.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + vl1.d(c) + "')";
        }
    }
}
