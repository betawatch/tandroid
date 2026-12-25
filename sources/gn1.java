// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gn1 extends fn1 {
    public final /* synthetic */ byte a;
    public final char b;

    public /* synthetic */ gn1(char c, byte b) {
        this.a = b;
        this.b = c;
    }

    @Override // jn1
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

    @Override // fn1, jn1
    public final jn1 c() {
        switch (this.a) {
            case 0:
                return new gn1(this.b, (byte) 1);
            default:
                return new gn1(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + jn1.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + jn1.d(c) + "')";
        }
    }
}
