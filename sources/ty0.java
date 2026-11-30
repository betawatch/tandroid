// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ty0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final i18 f;
    public final i18 g;
    public int h;
    public int i;

    public ty0(i18 i18Var, i18 i18Var2, boolean z) {
        this.g = i18Var;
        this.f = i18Var2;
        this.e = z;
        i18Var2.N(12);
        this.a = i18Var2.E();
        i18Var.N(12);
        this.i = i18Var.E();
        kpe.a("first_chunk must be 1", i18Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        i18 i18Var = this.f;
        this.d = z ? i18Var.G() : i18Var.C();
        if (this.b == this.h) {
            i18 i18Var2 = this.g;
            this.c = i18Var2.E();
            i18Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? i18Var2.E() - 1 : -1;
        }
        return true;
    }
}
