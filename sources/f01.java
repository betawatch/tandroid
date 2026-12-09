// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class f01 implements d01 {
    public final z58 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public f01(vn7 vn7Var) {
        z58 z58Var = vn7Var.e;
        this.a = z58Var;
        z58Var.N(12);
        this.c = z58Var.E() & dv7.d4;
        this.b = z58Var.E();
    }

    @Override // d01
    public final int a() {
        return -1;
    }

    @Override // d01
    public final int b() {
        return this.b;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    @Override // d01
    public final int c() {
        z58 z58Var = this.a;
        int i = this.c;
        if (i == 8) {
            return z58Var.A();
        }
        if (i == 16) {
            return z58Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = z58Var.A();
        this.e = A;
        return (A & dv7.O3) >> 4;
    }
}
