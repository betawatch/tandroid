// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sz0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final n08 f;
    public final n08 g;
    public int h;
    public int i;

    public sz0(n08 n08Var, n08 n08Var2, boolean z) {
        this.g = n08Var;
        this.f = n08Var2;
        this.e = z;
        n08Var2.N(12);
        this.a = n08Var2.E();
        n08Var.N(12);
        this.i = n08Var.E();
        zne.a("first_chunk must be 1", n08Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        n08 n08Var = this.f;
        this.d = z ? n08Var.G() : n08Var.C();
        if (this.b == this.h) {
            n08 n08Var2 = this.g;
            this.c = n08Var2.E();
            n08Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? n08Var2.E() - 1 : -1;
        }
        return true;
    }
}
