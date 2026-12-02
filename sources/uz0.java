// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class uz0 implements sz0 {
    public final d38 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public uz0(yl7 yl7Var) {
        d38 d38Var = yl7Var.e;
        this.a = d38Var;
        d38Var.N(12);
        this.c = d38Var.E() & es7.d4;
        this.b = d38Var.E();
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
        d38 d38Var = this.a;
        int i = this.c;
        if (i == 8) {
            return d38Var.A();
        }
        if (i == 16) {
            return d38Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = d38Var.A();
        this.e = A;
        return (A & es7.O3) >> 4;
    }
}
