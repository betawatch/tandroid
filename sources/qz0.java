// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class qz0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final d38 f;
    public final d38 g;
    public int h;
    public int i;

    public qz0(d38 d38Var, d38 d38Var2, boolean z) {
        this.g = d38Var;
        this.f = d38Var2;
        this.e = z;
        d38Var2.N(12);
        this.a = d38Var2.E();
        d38Var.N(12);
        this.i = d38Var.E();
        qre.a("first_chunk must be 1", d38Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        d38 d38Var = this.f;
        this.d = z ? d38Var.G() : d38Var.C();
        if (this.b == this.h) {
            d38 d38Var2 = this.g;
            this.c = d38Var2.E();
            d38Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? d38Var2.E() - 1 : -1;
        }
        return true;
    }
}
