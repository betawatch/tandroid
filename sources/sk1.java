// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sk1 extends rk1 {
    public final /* synthetic */ byte a;
    public final char b;

    public /* synthetic */ sk1(char c, byte b) {
        this.a = b;
        this.b = c;
    }

    @Override // vk1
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

    @Override // rk1, vk1
    public final vk1 c() {
        switch (this.a) {
            case 0:
                return new sk1(this.b, (byte) 1);
            default:
                return new sk1(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + vk1.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + vk1.d(c) + "')";
        }
    }
}
