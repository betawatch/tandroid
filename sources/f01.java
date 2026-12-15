// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class f01 implements d01 {
    public final t68 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public f01(jo7 jo7Var) {
        t68 t68Var = jo7Var.e;
        this.a = t68Var;
        t68Var.N(12);
        this.c = t68Var.E() & sv7.d4;
        this.b = t68Var.E();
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
        t68 t68Var = this.a;
        int i = this.c;
        if (i == 8) {
            return t68Var.A();
        }
        if (i == 16) {
            return t68Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = t68Var.A();
        this.e = A;
        return (A & sv7.O3) >> 4;
    }
}
