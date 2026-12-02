// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class kr8 {
    public final zo4 a;
    public final long b;

    public kr8(mr8 mr8Var, zo4 zo4Var) {
        long length;
        this.a = zo4Var;
        long length2 = ((mr8Var.b.length() + mr8Var.a.length()) << 1) + 128;
        l56 l56Var = (l56) zo4Var.b;
        if (l56Var == null) {
            length = 1024;
        } else {
            length = (((int[]) l56Var.c) == null ? 0L : ((int[]) l56Var.c).length << 2) + (((int[]) l56Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}
