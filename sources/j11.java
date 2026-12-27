// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class j11 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final td8 f;
    public final td8 g;
    public int h;
    public int i;

    public j11(td8 td8Var, td8 td8Var2, boolean z) {
        this.g = td8Var;
        this.f = td8Var2;
        this.e = z;
        td8Var2.N(12);
        this.a = td8Var2.E();
        td8Var.N(12);
        this.i = td8Var.E();
        esg.a("first_chunk must be 1", td8Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        td8 td8Var = this.f;
        this.d = z ? td8Var.G() : td8Var.C();
        if (this.b == this.h) {
            td8 td8Var2 = this.g;
            this.c = td8Var2.E();
            td8Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? td8Var2.E() - 1 : -1;
        }
        return true;
    }
}
