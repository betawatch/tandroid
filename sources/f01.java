// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class f01 implements d01 {
    public final v68 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public f01(lo7 lo7Var) {
        v68 v68Var = lo7Var.e;
        this.a = v68Var;
        v68Var.N(12);
        this.c = v68Var.E() & uv7.d4;
        this.b = v68Var.E();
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
        v68 v68Var = this.a;
        int i = this.c;
        if (i == 8) {
            return v68Var.A();
        }
        if (i == 16) {
            return v68Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = v68Var.A();
        this.e = A;
        return (A & uv7.O3) >> 4;
    }
}
