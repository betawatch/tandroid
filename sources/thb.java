// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class thb implements p21 {
    public final float[] a = new float[2];
    public final /* synthetic */ uhb b;

    public thb(uhb uhbVar) {
        this.b = uhbVar;
    }

    @Override // p21
    public final boolean a() {
        return true;
    }

    @Override // p21
    public final boolean d() {
        return true;
    }

    @Override // p21
    public final int e(int i) {
        gib gibVar = this.b.C0;
        nb8 x = gibVar.x();
        if (x == null) {
            return 0;
        }
        sa8 sa8Var = x.W0;
        uhb uhbVar = gibVar.s;
        float[] fArr = this.a;
        ol.q1(sa8Var, uhbVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + sa8Var.getMeasuredHeight()));
    }

    @Override // p21
    public final boolean f(int i) {
        return false;
    }

    @Override // p21
    public final int h(int i) {
        return 0;
    }

    @Override // p21
    public final void b(float f) {
    }

    @Override // p21
    public final void c(t31 t31Var) {
    }

    @Override // p21
    public final void g(t31 t31Var) {
    }
}
