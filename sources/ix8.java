// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class ix8 {
    public final xq4 a;
    public final long b;

    public ix8(kx8 kx8Var, xq4 xq4Var) {
        long length;
        this.a = xq4Var;
        long length2 = ((kx8Var.b.length() + kx8Var.a.length()) << 1) + 128;
        n96 n96Var = (n96) xq4Var.b;
        if (n96Var == null) {
            length = 1024;
        } else {
            length = (((int[]) n96Var.c) == null ? 0L : ((int[]) n96Var.c).length << 2) + (((int[]) n96Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}
