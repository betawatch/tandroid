// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class l25 implements aqc {
    public int a;
    public final /* synthetic */ l24 b;
    public final /* synthetic */ t25 c;

    public l25(t25 t25Var, l24 l24Var) {
        this.c = t25Var;
        this.b = l24Var;
        this.a = l24Var.getScrollX();
    }

    @Override // aqc
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // aqc
    public final void c(int i) {
        this.c.g++;
    }

    @Override // aqc
    public final void a(int i) {
    }
}
