// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ek1 extends dk1 {
    public final /* synthetic */ byte a;
    public final char b;

    public /* synthetic */ ek1(char c, byte b) {
        this.a = b;
        this.b = c;
    }

    @Override // hk1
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

    @Override // dk1, hk1
    public final hk1 c() {
        switch (this.a) {
            case 0:
                return new ek1(this.b, (byte) 1);
            default:
                return new ek1(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + hk1.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + hk1.d(c) + "')";
        }
    }
}
