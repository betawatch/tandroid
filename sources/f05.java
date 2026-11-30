// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class f05 implements cmc {
    public int a;
    public final /* synthetic */ p04 b;
    public final /* synthetic */ n05 c;

    public f05(n05 n05Var, p04 p04Var) {
        this.c = n05Var;
        this.b = p04Var;
        this.a = p04Var.getScrollX();
    }

    @Override // cmc
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // cmc
    public final void c(int i) {
        this.c.g++;
    }

    @Override // cmc
    public final void a(int i) {
    }
}
