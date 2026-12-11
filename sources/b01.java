// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class b01 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final o58 f;
    public final o58 g;
    public int h;
    public int i;

    public b01(o58 o58Var, o58 o58Var2, boolean z) {
        this.g = o58Var;
        this.f = o58Var2;
        this.e = z;
        o58Var2.N(12);
        this.a = o58Var2.E();
        o58Var.N(12);
        this.i = o58Var.E();
        vte.a("first_chunk must be 1", o58Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        o58 o58Var = this.f;
        this.d = z ? o58Var.G() : o58Var.C();
        if (this.b == this.h) {
            o58 o58Var2 = this.g;
            this.c = o58Var2.E();
            o58Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? o58Var2.E() - 1 : -1;
        }
        return true;
    }
}
