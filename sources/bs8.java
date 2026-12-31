// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class bs8 {
    public final oj3 a;
    public final long b;

    public bs8(ds8 ds8Var, oj3 oj3Var) {
        long length;
        this.a = oj3Var;
        long length2 = ((ds8Var.b.length() + ds8Var.a.length()) << 1) + 128;
        x56 x56Var = (x56) oj3Var.b;
        if (x56Var == null) {
            length = 1024;
        } else {
            length = (((int[]) x56Var.c) == null ? 0L : ((int[]) x56Var.c).length << 2) + (((int[]) x56Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}
