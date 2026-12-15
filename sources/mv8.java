// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class mv8 {
    public final vt4 a;
    public final long b;

    public mv8(ov8 ov8Var, vt4 vt4Var) {
        long length;
        this.a = vt4Var;
        long length2 = ((ov8Var.b.length() + ov8Var.a.length()) << 1) + 128;
        w86 w86Var = (w86) vt4Var.b;
        if (w86Var == null) {
            length = 1024;
        } else {
            length = (((int[]) w86Var.c) == null ? 0L : ((int[]) w86Var.c).length << 2) + (((int[]) w86Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}
