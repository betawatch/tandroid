// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class t29 {
    public final ts4 a;
    public final long b;

    public t29(v29 v29Var, ts4 ts4Var) {
        long length;
        this.a = ts4Var;
        long length2 = ((v29Var.b.length() + v29Var.a.length()) << 1) + 128;
        ef6 ef6Var = (ef6) ts4Var.b;
        if (ef6Var == null) {
            length = 1024;
        } else {
            length = (((int[]) ef6Var.c) == null ? 0L : ((int[]) ef6Var.c).length << 2) + (((int[]) ef6Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}
