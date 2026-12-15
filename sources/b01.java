// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class b01 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final v68 f;
    public final v68 g;
    public int h;
    public int i;

    public b01(v68 v68Var, v68 v68Var2, boolean z) {
        this.g = v68Var;
        this.f = v68Var2;
        this.e = z;
        v68Var2.N(12);
        this.a = v68Var2.E();
        v68Var.N(12);
        this.i = v68Var.E();
        hwe.a("first_chunk must be 1", v68Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        v68 v68Var = this.f;
        this.d = z ? v68Var.G() : v68Var.C();
        if (this.b == this.h) {
            v68 v68Var2 = this.g;
            this.c = v68Var2.E();
            v68Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? v68Var2.E() - 1 : -1;
        }
        return true;
    }
}
