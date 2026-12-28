// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class m01 implements k01 {
    public final z68 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public m01(ho7 ho7Var) {
        z68 z68Var = ho7Var.e;
        this.a = z68Var;
        z68Var.N(12);
        this.c = z68Var.E() & yv7.d4;
        this.b = z68Var.E();
    }

    @Override // k01
    public final int a() {
        return -1;
    }

    @Override // k01
    public final int b() {
        return this.b;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    @Override // k01
    public final int c() {
        z68 z68Var = this.a;
        int i = this.c;
        if (i == 8) {
            return z68Var.A();
        }
        if (i == 16) {
            return z68Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = z68Var.A();
        this.e = A;
        return (A & yv7.P3) >> 4;
    }
}
