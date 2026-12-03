// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class uz0 implements sz0 {
    public final c38 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public uz0(xl7 xl7Var) {
        c38 c38Var = xl7Var.e;
        this.a = c38Var;
        c38Var.N(12);
        this.c = c38Var.E() & ds7.d4;
        this.b = c38Var.E();
    }

    @Override // sz0
    public final int a() {
        return -1;
    }

    @Override // sz0
    public final int b() {
        return this.b;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    @Override // sz0
    public final int c() {
        c38 c38Var = this.a;
        int i = this.c;
        if (i == 8) {
            return c38Var.A();
        }
        if (i == 16) {
            return c38Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = c38Var.A();
        this.e = A;
        return (A & ds7.O3) >> 4;
    }
}
