// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dl1 extends cl1 {
    public final /* synthetic */ byte a;
    public final char b;

    public /* synthetic */ dl1(char c, byte b) {
        this.a = b;
        this.b = c;
    }

    @Override // gl1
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

    @Override // cl1, gl1
    public final gl1 c() {
        switch (this.a) {
            case 0:
                return new dl1(this.b, (byte) 1);
            default:
                return new dl1(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + gl1.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + gl1.d(c) + "')";
        }
    }
}
