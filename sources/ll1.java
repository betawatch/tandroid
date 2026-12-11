// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ll1 extends kl1 {
    public final /* synthetic */ byte a;
    public final char b;

    public /* synthetic */ ll1(char c, byte b) {
        this.a = b;
        this.b = c;
    }

    @Override // ol1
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

    @Override // kl1, ol1
    public final ol1 c() {
        switch (this.a) {
            case 0:
                return new ll1(this.b, (byte) 1);
            default:
                return new ll1(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + ol1.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + ol1.d(c) + "')";
        }
    }
}
