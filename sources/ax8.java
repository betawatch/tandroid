// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ax8 {
    public final ey3 a;
    public final long b;

    public ax8(cx8 cx8Var, ey3 ey3Var) {
        long length;
        this.a = ey3Var;
        long length2 = ((cx8Var.b.length() + cx8Var.a.length()) << 1) + 128;
        i96 i96Var = (i96) ey3Var.b;
        if (i96Var == null) {
            length = 1024;
        } else {
            length = (((int[]) i96Var.c) == null ? 0L : ((int[]) i96Var.c).length << 2) + (((int[]) i96Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}
