// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
