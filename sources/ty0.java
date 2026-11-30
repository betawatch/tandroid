// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ty0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final b08 f;
    public final b08 g;
    public int h;
    public int i;

    public ty0(b08 b08Var, b08 b08Var2, boolean z) {
        this.g = b08Var;
        this.f = b08Var2;
        this.e = z;
        b08Var2.N(12);
        this.a = b08Var2.E();
        b08Var.N(12);
        this.i = b08Var.E();
        mne.a("first_chunk must be 1", b08Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        b08 b08Var = this.f;
        this.d = z ? b08Var.G() : b08Var.C();
        if (this.b == this.h) {
            b08 b08Var2 = this.g;
            this.c = b08Var2.E();
            b08Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? b08Var2.E() - 1 : -1;
        }
        return true;
    }
}
