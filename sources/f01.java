// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class f01 implements d01 {
    public final o58 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public f01(in7 in7Var) {
        o58 o58Var = in7Var.e;
        this.a = o58Var;
        o58Var.N(12);
        this.c = o58Var.E() & ru7.d4;
        this.b = o58Var.E();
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
        o58 o58Var = this.a;
        int i = this.c;
        if (i == 8) {
            return o58Var.A();
        }
        if (i == 16) {
            return o58Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = o58Var.A();
        this.e = A;
        return (A & ru7.O3) >> 4;
    }
}
