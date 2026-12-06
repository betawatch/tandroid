// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class pt8 {
    public final et4 a;
    public final long b;

    public pt8(rt8 rt8Var, et4 et4Var) {
        long length;
        this.a = et4Var;
        long length2 = ((rt8Var.b.length() + rt8Var.a.length()) << 1) + 128;
        v66 v66Var = (v66) et4Var.b;
        if (v66Var == null) {
            length = 1024;
        } else {
            length = (((int[]) v66Var.c) == null ? 0L : ((int[]) v66Var.c).length << 2) + (((int[]) v66Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}
