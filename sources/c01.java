// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class c01 implements zz0 {
    public final m88 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public c01(np7 np7Var) {
        m88 m88Var = np7Var.e;
        this.a = m88Var;
        m88Var.N(12);
        this.c = m88Var.E() & xw7.d4;
        this.b = m88Var.E();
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
        m88 m88Var = this.a;
        int i = this.c;
        if (i == 8) {
            return m88Var.A();
        }
        if (i == 16) {
            return m88Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = m88Var.A();
        this.e = A;
        return (A & xw7.P3) >> 4;
    }
}
