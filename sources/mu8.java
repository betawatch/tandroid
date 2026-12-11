// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class mu8 {
    public final it4 a;
    public final long b;

    public mu8(ou8 ou8Var, it4 it4Var) {
        long length;
        this.a = it4Var;
        long length2 = ((ou8Var.b.length() + ou8Var.a.length()) << 1) + 128;
        a86 a86Var = (a86) it4Var.b;
        if (a86Var == null) {
            length = 1024;
        } else {
            length = (((int[]) a86Var.c) == null ? 0L : ((int[]) a86Var.c).length << 2) + (((int[]) a86Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}
