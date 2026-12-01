// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class jr8 {
    public final ap4 a;
    public final long b;

    public jr8(lr8 lr8Var, ap4 ap4Var) {
        long length;
        this.a = ap4Var;
        long length2 = ((lr8Var.b.length() + lr8Var.a.length()) << 1) + 128;
        m56 m56Var = (m56) ap4Var.b;
        if (m56Var == null) {
            length = 1024;
        } else {
            length = (((int[]) m56Var.c) == null ? 0L : ((int[]) m56Var.c).length << 2) + (((int[]) m56Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}
