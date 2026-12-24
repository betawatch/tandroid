// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class u11 implements r11 {
    public final ye8 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public u11(ov7 ov7Var) {
        ye8 ye8Var = ov7Var.e;
        this.a = ye8Var;
        ye8Var.N(12);
        this.c = ye8Var.E() & j38.d4;
        this.b = ye8Var.E();
    }

    @Override // r11
    public final int a() {
        return -1;
    }

    @Override // r11
    public final int b() {
        return this.b;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    @Override // r11
    public final int c() {
        ye8 ye8Var = this.a;
        int i = this.c;
        if (i == 8) {
            return ye8Var.A();
        }
        if (i == 16) {
            return ye8Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = ye8Var.A();
        this.e = A;
        return (A & 240) >> 4;
    }
}
