// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class s11 implements q11 {
    public final yd8 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public s11(av7 av7Var) {
        yd8 yd8Var = av7Var.e;
        this.a = yd8Var;
        yd8Var.N(12);
        this.c = yd8Var.E() & v28.d4;
        this.b = yd8Var.E();
    }

    @Override // q11
    public final int a() {
        return -1;
    }

    @Override // q11
    public final int b() {
        return this.b;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    @Override // q11
    public final int c() {
        yd8 yd8Var = this.a;
        int i = this.c;
        if (i == 8) {
            return yd8Var.A();
        }
        if (i == 16) {
            return yd8Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = yd8Var.A();
        this.e = A;
        return (A & v28.P3) >> 4;
    }
}
