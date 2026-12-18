// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class l29 {
    public final lu4 a;
    public final long b;

    public l29(n29 n29Var, lu4 lu4Var) {
        long length;
        this.a = lu4Var;
        long length2 = ((n29Var.b.length() + n29Var.a.length()) << 1) + 128;
        fe6 fe6Var = (fe6) lu4Var.b;
        if (fe6Var == null) {
            length = 1024;
        } else {
            length = (((int[]) fe6Var.c) == null ? 0L : ((int[]) fe6Var.c).length << 2) + (((int[]) fe6Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}
