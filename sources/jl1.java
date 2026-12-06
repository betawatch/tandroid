// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jl1 extends il1 {
    public final /* synthetic */ byte a;
    public final char b;

    public /* synthetic */ jl1(char c, byte b) {
        this.a = b;
        this.b = c;
    }

    @Override // ml1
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

    @Override // il1, ml1
    public final ml1 c() {
        switch (this.a) {
            case 0:
                return new jl1(this.b, (byte) 1);
            default:
                return new jl1(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + ml1.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + ml1.d(c) + "')";
        }
    }
}
