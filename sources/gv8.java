// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class gv8 {
    public final dy3 a;
    public final long b;

    public gv8(iv8 iv8Var, dy3 dy3Var) {
        long length;
        this.a = dy3Var;
        long length2 = ((iv8Var.b.length() + iv8Var.a.length()) << 1) + 128;
        e96 e96Var = (e96) dy3Var.b;
        if (e96Var == null) {
            length = 1024;
        } else {
            length = (((int[]) e96Var.c) == null ? 0L : ((int[]) e96Var.c).length << 2) + (((int[]) e96Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}
