// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class q45 implements wvc {
    public int a;
    public final /* synthetic */ d34 b;
    public final /* synthetic */ x45 c;

    public q45(x45 x45Var, d34 d34Var) {
        this.c = x45Var;
        this.b = d34Var;
        this.a = d34Var.getScrollX();
    }

    @Override // wvc
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // wvc
    public final void c(int i) {
        this.c.g++;
    }

    @Override // wvc
    public final void a(int i) {
    }
}
