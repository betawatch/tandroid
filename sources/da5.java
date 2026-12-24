// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class da5 implements h5d {
    public int a;
    public final /* synthetic */ f74 b;
    public final /* synthetic */ ka5 c;

    public da5(ka5 ka5Var, f74 f74Var) {
        this.c = ka5Var;
        this.b = f74Var;
        this.a = f74Var.getScrollX();
    }

    @Override // h5d
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // h5d
    public final void c(int i) {
        this.c.g++;
    }

    @Override // h5d
    public final void a(int i) {
    }
}
