// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sz0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final r18 f;
    public final r18 g;
    public int h;
    public int i;

    public sz0(r18 r18Var, r18 r18Var2, boolean z) {
        this.g = r18Var;
        this.f = r18Var2;
        this.e = z;
        r18Var2.N(12);
        this.a = r18Var2.E();
        r18Var.N(12);
        this.i = r18Var.E();
        swh.a("first_chunk must be 1", r18Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        r18 r18Var = this.f;
        this.d = z ? r18Var.G() : r18Var.C();
        if (this.b == this.h) {
            r18 r18Var2 = this.g;
            this.c = r18Var2.E();
            r18Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? r18Var2.E() - 1 : -1;
        }
        return true;
    }
}
