// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class n11 implements l11 {
    public final td8 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public n11(wu7 wu7Var) {
        td8 td8Var = wu7Var.e;
        this.a = td8Var;
        td8Var.N(12);
        this.c = td8Var.E() & q28.d4;
        this.b = td8Var.E();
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
        td8 td8Var = this.a;
        int i = this.c;
        if (i == 8) {
            return td8Var.A();
        }
        if (i == 16) {
            return td8Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = td8Var.A();
        this.e = A;
        return (A & q28.P3) >> 4;
    }
}
