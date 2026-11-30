// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kz4 implements ukc {
    public int a;
    public final /* synthetic */ m04 b;
    public final /* synthetic */ sz4 c;

    public kz4(sz4 sz4Var, m04 m04Var) {
        this.c = sz4Var;
        this.b = m04Var;
        this.a = m04Var.getScrollX();
    }

    @Override // ukc
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // ukc
    public final void c(int i) {
        this.c.g++;
    }

    @Override // ukc
    public final void a(int i) {
    }
}
