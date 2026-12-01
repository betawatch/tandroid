// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class iz0 implements gz0 {
    public final m28 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public iz0(il7 il7Var) {
        m28 m28Var = il7Var.e;
        this.a = m28Var;
        m28Var.N(12);
        this.c = m28Var.E() & nr7.d4;
        this.b = m28Var.E();
    }

    @Override // gz0
    public final int a() {
        return -1;
    }

    @Override // gz0
    public final int b() {
        return this.b;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    @Override // gz0
    public final int c() {
        m28 m28Var = this.a;
        int i = this.c;
        if (i == 8) {
            return m28Var.A();
        }
        if (i == 16) {
            return m28Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = m28Var.A();
        this.e = A;
        return (A & nr7.O3) >> 4;
    }
}
