// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class e45 implements lsc {
    public int a;
    public final /* synthetic */ d34 b;
    public final /* synthetic */ l45 c;

    public e45(l45 l45Var, d34 d34Var) {
        this.c = l45Var;
        this.b = d34Var;
        this.a = d34Var.getScrollX();
    }

    @Override // lsc
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // lsc
    public final void c(int i) {
        this.c.g++;
    }

    @Override // lsc
    public final void a(int i) {
    }
}
