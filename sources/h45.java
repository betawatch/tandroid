// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h45 implements psc {
    public int a;
    public final /* synthetic */ e34 b;
    public final /* synthetic */ o45 c;

    public h45(o45 o45Var, e34 e34Var) {
        this.c = o45Var;
        this.b = e34Var;
        this.a = e34Var.getScrollX();
    }

    @Override // psc
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // psc
    public final void c(int i) {
        this.c.g++;
    }

    @Override // psc
    public final void a(int i) {
    }
}
