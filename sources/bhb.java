// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class bhb implements d21 {
    public final float[] a = new float[2];
    public final /* synthetic */ chb b;

    public bhb(chb chbVar) {
        this.b = chbVar;
    }

    @Override // d21
    public final boolean a() {
        return true;
    }

    @Override // d21
    public final boolean d() {
        return true;
    }

    @Override // d21
    public final int e(int i) {
        ohb ohbVar = this.b.y0;
        ya8 w = ohbVar.w();
        if (w == null) {
            return 0;
        }
        da8 da8Var = w.S0;
        chb chbVar = ohbVar.s;
        float[] fArr = this.a;
        gl.q1(da8Var, chbVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + da8Var.getMeasuredHeight()));
    }

    @Override // d21
    public final boolean f(int i) {
        return false;
    }

    @Override // d21
    public final int h(int i) {
        return 0;
    }

    @Override // d21
    public final void b(float f) {
    }

    @Override // d21
    public final void c(h31 h31Var) {
    }

    @Override // d21
    public final void g(h31 h31Var) {
    }
}
