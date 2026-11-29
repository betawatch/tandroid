// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class gp8 {
    public final do4 a;
    public final long b;

    public gp8(ip8 ip8Var, do4 do4Var) {
        long length;
        this.a = do4Var;
        long length2 = ((ip8Var.b.length() + ip8Var.a.length()) << 1) + 128;
        g46 g46Var = (g46) do4Var.b;
        if (g46Var == null) {
            length = 1024;
        } else {
            length = (((int[]) g46Var.c) == null ? 0L : ((int[]) g46Var.c).length << 2) + (((int[]) g46Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}
