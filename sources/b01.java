// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class b01 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final z58 f;
    public final z58 g;
    public int h;
    public int i;

    public b01(z58 z58Var, z58 z58Var2, boolean z) {
        this.g = z58Var;
        this.f = z58Var2;
        this.e = z;
        z58Var2.N(12);
        this.a = z58Var2.E();
        z58Var.N(12);
        this.i = z58Var.E();
        due.a("first_chunk must be 1", z58Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        z58 z58Var = this.f;
        this.d = z ? z58Var.G() : z58Var.C();
        if (this.b == this.h) {
            z58 z58Var2 = this.g;
            this.c = z58Var2.E();
            z58Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? z58Var2.E() - 1 : -1;
        }
        return true;
    }
}
