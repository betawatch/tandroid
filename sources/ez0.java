// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ez0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final n28 f;
    public final n28 g;
    public int h;
    public int i;

    public ez0(n28 n28Var, n28 n28Var2, boolean z) {
        this.g = n28Var;
        this.f = n28Var2;
        this.e = z;
        n28Var2.N(12);
        this.a = n28Var2.E();
        n28Var.N(12);
        this.i = n28Var.E();
        rqe.a("first_chunk must be 1", n28Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        n28 n28Var = this.f;
        this.d = z ? n28Var.G() : n28Var.C();
        if (this.b == this.h) {
            n28 n28Var2 = this.g;
            this.c = n28Var2.E();
            n28Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? n28Var2.E() - 1 : -1;
        }
        return true;
    }
}
