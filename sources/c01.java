// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class c01 implements zz0 {
    public final h48 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public c01(gl7 gl7Var) {
        h48 h48Var = gl7Var.e;
        this.a = h48Var;
        h48Var.N(12);
        this.c = h48Var.E() & ws7.d4;
        this.b = h48Var.E();
    }

    @Override // zz0
    public final int a() {
        return -1;
    }

    @Override // zz0
    public final int b() {
        return this.b;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    @Override // zz0
    public final int c() {
        h48 h48Var = this.a;
        int i = this.c;
        if (i == 8) {
            return h48Var.A();
        }
        if (i == 16) {
            return h48Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = h48Var.A();
        this.e = A;
        return (A & 240) >> 4;
    }
}
