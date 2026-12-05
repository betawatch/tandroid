// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class jt8 {
    public final cq4 a;
    public final long b;

    public jt8(lt8 lt8Var, cq4 cq4Var) {
        long length;
        this.a = cq4Var;
        long length2 = ((lt8Var.b.length() + lt8Var.a.length()) << 1) + 128;
        q66 q66Var = (q66) cq4Var.b;
        if (q66Var == null) {
            length = 1024;
        } else {
            length = (((int[]) q66Var.c) == null ? 0L : ((int[]) q66Var.c).length << 2) + (((int[]) q66Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}
