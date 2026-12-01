// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ahb implements d21 {
    public final float[] a = new float[2];
    public final /* synthetic */ bhb b;

    public ahb(bhb bhbVar) {
        this.b = bhbVar;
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
        nhb nhbVar = this.b.y0;
        xa8 w = nhbVar.w();
        if (w == null) {
            return 0;
        }
        ca8 ca8Var = w.S0;
        bhb bhbVar = nhbVar.s;
        float[] fArr = this.a;
        gl.q1(ca8Var, bhbVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + ca8Var.getMeasuredHeight()));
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
