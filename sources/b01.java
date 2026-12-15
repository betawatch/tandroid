// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class b01 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final p68 f;
    public final p68 g;
    public int h;
    public int i;

    public b01(p68 p68Var, p68 p68Var2, boolean z) {
        this.g = p68Var;
        this.f = p68Var2;
        this.e = z;
        p68Var2.N(12);
        this.a = p68Var2.E();
        p68Var.N(12);
        this.i = p68Var.E();
        tve.a("first_chunk must be 1", p68Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        p68 p68Var = this.f;
        this.d = z ? p68Var.G() : p68Var.C();
        if (this.b == this.h) {
            p68 p68Var2 = this.g;
            this.c = p68Var2.E();
            p68Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? p68Var2.E() - 1 : -1;
        }
        return true;
    }
}
