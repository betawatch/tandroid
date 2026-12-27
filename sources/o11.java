// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class o11 implements l11 {
    public final te8 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public o11(kv7 kv7Var) {
        te8 te8Var = kv7Var.e;
        this.a = te8Var;
        te8Var.N(12);
        this.c = te8Var.E() & e38.d4;
        this.b = te8Var.E();
    }

    @Override // l11
    public final int a() {
        return -1;
    }

    @Override // l11
    public final int b() {
        return this.b;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    @Override // l11
    public final int c() {
        te8 te8Var = this.a;
        int i = this.c;
        if (i == 8) {
            return te8Var.A();
        }
        if (i == 16) {
            return te8Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = te8Var.A();
        this.e = A;
        return (A & 240) >> 4;
    }
}
