// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class b15 implements jnc {
    public int a;
    public final /* synthetic */ l14 b;
    public final /* synthetic */ j15 c;

    public b15(j15 j15Var, l14 l14Var) {
        this.c = j15Var;
        this.b = l14Var;
        this.a = l14Var.getScrollX();
    }

    @Override // jnc
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // jnc
    public final void c(int i) {
        this.c.g++;
    }

    @Override // jnc
    public final void a(int i) {
    }
}
