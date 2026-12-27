// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class t39 {
    public final us4 a;
    public final long b;

    public t39(v39 v39Var, us4 us4Var) {
        long length;
        this.a = us4Var;
        long length2 = ((v39Var.b.length() + v39Var.a.length()) << 1) + 128;
        gf6 gf6Var = (gf6) us4Var.b;
        if (gf6Var == null) {
            length = 1024;
        } else {
            length = (((int[]) gf6Var.c) == null ? 0L : ((int[]) gf6Var.c).length << 2) + (((int[]) gf6Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}
