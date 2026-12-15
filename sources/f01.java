// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class f01 implements d01 {
    public final p68 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public f01(fo7 fo7Var) {
        p68 p68Var = fo7Var.e;
        this.a = p68Var;
        p68Var.N(12);
        this.c = p68Var.E() & ov7.d4;
        this.b = p68Var.E();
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
        p68 p68Var = this.a;
        int i = this.c;
        if (i == 8) {
            return p68Var.A();
        }
        if (i == 16) {
            return p68Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = p68Var.A();
        this.e = A;
        return (A & ov7.O3) >> 4;
    }
}
