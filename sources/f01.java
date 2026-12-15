// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class f01 implements d01 {
    public final s68 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public f01(io7 io7Var) {
        s68 s68Var = io7Var.e;
        this.a = s68Var;
        s68Var.N(12);
        this.c = s68Var.E() & rv7.d4;
        this.b = s68Var.E();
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
        s68 s68Var = this.a;
        int i = this.c;
        if (i == 8) {
            return s68Var.A();
        }
        if (i == 16) {
            return s68Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = s68Var.A();
        this.e = A;
        return (A & rv7.O3) >> 4;
    }
}
