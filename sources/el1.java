// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class el1 extends dl1 {
    public final /* synthetic */ byte a;
    public final char b;

    public /* synthetic */ el1(char c, byte b) {
        this.a = b;
        this.b = c;
    }

    @Override // hl1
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

    @Override // dl1, hl1
    public final hl1 c() {
        switch (this.a) {
            case 0:
                return new el1(this.b, (byte) 1);
            default:
                return new el1(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + hl1.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + hl1.d(c) + "')";
        }
    }
}
