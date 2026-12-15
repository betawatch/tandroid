// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class sv8 {
    public final yt4 a;
    public final long b;

    public sv8(uv8 uv8Var, yt4 yt4Var) {
        long length;
        this.a = yt4Var;
        long length2 = ((uv8Var.b.length() + uv8Var.a.length()) << 1) + 128;
        b96 b96Var = (b96) yt4Var.b;
        if (b96Var == null) {
            length = 1024;
        } else {
            length = (((int[]) b96Var.c) == null ? 0L : ((int[]) b96Var.c).length << 2) + (((int[]) b96Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}
