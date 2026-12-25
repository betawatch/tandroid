// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class o11 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final yd8 f;
    public final yd8 g;
    public int h;
    public int i;

    public o11(yd8 yd8Var, yd8 yd8Var2, boolean z) {
        this.g = yd8Var;
        this.f = yd8Var2;
        this.e = z;
        yd8Var2.N(12);
        this.a = yd8Var2.E();
        yd8Var.N(12);
        this.i = yd8Var.E();
        p8f.a("first_chunk must be 1", yd8Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        yd8 yd8Var = this.f;
        this.d = z ? yd8Var.G() : yd8Var.C();
        if (this.b == this.h) {
            yd8 yd8Var2 = this.g;
            this.c = yd8Var2.E();
            yd8Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? yd8Var2.E() - 1 : -1;
        }
        return true;
    }
}
