// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class v15 implements doc {
    public int a;
    public final /* synthetic */ g24 b;
    public final /* synthetic */ d25 c;

    public v15(d25 d25Var, g24 g24Var) {
        this.c = d25Var;
        this.b = g24Var;
        this.a = g24Var.getScrollX();
    }

    @Override // doc
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // doc
    public final void c(int i) {
        this.c.g++;
    }

    @Override // doc
    public final void a(int i) {
    }
}
