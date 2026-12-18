// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class u85 implements x2d {
    public int a;
    public final /* synthetic */ y54 b;
    public final /* synthetic */ b95 c;

    public u85(b95 b95Var, y54 y54Var) {
        this.c = b95Var;
        this.b = y54Var;
        this.a = y54Var.getScrollX();
    }

    @Override // x2d
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // x2d
    public final void c(int i) {
        this.c.g++;
    }

    @Override // x2d
    public final void a(int i) {
    }
}
