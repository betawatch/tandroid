// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class n01 implements k01 {
    public final r88 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public n01(mp7 mp7Var) {
        r88 r88Var = mp7Var.e;
        this.a = r88Var;
        r88Var.N(12);
        this.c = r88Var.E() & ex7.d4;
        this.b = r88Var.E();
    }

    @Override // k01
    public final int a() {
        return -1;
    }

    @Override // k01
    public final int b() {
        return this.b;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    @Override // k01
    public final int c() {
        r88 r88Var = this.a;
        int i = this.c;
        if (i == 8) {
            return r88Var.A();
        }
        if (i == 16) {
            return r88Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = r88Var.A();
        this.e = A;
        return (A & 240) >> 4;
    }
}
