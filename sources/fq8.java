// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class fq8 {
    public final wn4 a;
    public final long b;

    public fq8(hq8 hq8Var, wn4 wn4Var) {
        long length;
        this.a = wn4Var;
        long length2 = ((hq8Var.b.length() + hq8Var.a.length()) << 1) + 128;
        o46 o46Var = (o46) wn4Var.b;
        if (o46Var == null) {
            length = 1024;
        } else {
            length = (((int[]) o46Var.c) == null ? 0L : ((int[]) o46Var.c).length << 2) + (((int[]) o46Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}
