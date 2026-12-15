// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class pv8 {
    public final xt4 a;
    public final long b;

    public pv8(rv8 rv8Var, xt4 xt4Var) {
        long length;
        this.a = xt4Var;
        long length2 = ((rv8Var.b.length() + rv8Var.a.length()) << 1) + 128;
        y86 y86Var = (y86) xt4Var.b;
        if (y86Var == null) {
            length = 1024;
        } else {
            length = (((int[]) y86Var.c) == null ? 0L : ((int[]) y86Var.c).length << 2) + (((int[]) y86Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}
