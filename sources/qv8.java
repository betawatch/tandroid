// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class qv8 {
    public final yt4 a;
    public final long b;

    public qv8(sv8 sv8Var, yt4 yt4Var) {
        long length;
        this.a = yt4Var;
        long length2 = ((sv8Var.b.length() + sv8Var.a.length()) << 1) + 128;
        z86 z86Var = (z86) yt4Var.b;
        if (z86Var == null) {
            length = 1024;
        } else {
            length = (((int[]) z86Var.c) == null ? 0L : ((int[]) z86Var.c).length << 2) + (((int[]) z86Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}
