// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class a01 implements yz0 {
    public final r48 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public a01(pm7 pm7Var) {
        r48 r48Var = pm7Var.e;
        this.a = r48Var;
        r48Var.N(12);
        this.c = r48Var.E() & yt7.d4;
        this.b = r48Var.E();
    }

    @Override // yz0
    public final int a() {
        return -1;
    }

    @Override // yz0
    public final int b() {
        return this.b;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    @Override // yz0
    public final int c() {
        r48 r48Var = this.a;
        int i = this.c;
        if (i == 8) {
            return r48Var.A();
        }
        if (i == 16) {
            return r48Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = r48Var.A();
        this.e = A;
        return (A & yt7.O3) >> 4;
    }
}
