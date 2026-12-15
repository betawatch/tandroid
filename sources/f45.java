// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class f45 implements nsc {
    public int a;
    public final /* synthetic */ e34 b;
    public final /* synthetic */ m45 c;

    public f45(m45 m45Var, e34 e34Var) {
        this.c = m45Var;
        this.b = e34Var;
        this.a = e34Var.getScrollX();
    }

    @Override // nsc
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // nsc
    public final void c(int i) {
        this.c.g++;
    }

    @Override // nsc
    public final void a(int i) {
    }
}
