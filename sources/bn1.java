// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bn1 extends an1 {
    public final /* synthetic */ byte a;
    public final char b;

    public /* synthetic */ bn1(char c, byte b) {
        this.a = b;
        this.b = c;
    }

    @Override // en1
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

    @Override // an1, en1
    public final en1 c() {
        switch (this.a) {
            case 0:
                return new bn1(this.b, (byte) 1);
            default:
                return new bn1(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + en1.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + en1.d(c) + "')";
        }
    }
}
