// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class c45 implements dsc {
    public int a;
    public final /* synthetic */ b34 b;
    public final /* synthetic */ j45 c;

    public c45(j45 j45Var, b34 b34Var) {
        this.c = j45Var;
        this.b = b34Var;
        this.a = b34Var.getScrollX();
    }

    @Override // dsc
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // dsc
    public final void c(int i) {
        this.c.g++;
    }

    @Override // dsc
    public final void a(int i) {
    }
}
