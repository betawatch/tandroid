// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class peb implements s11 {
    public final float[] a = new float[2];
    public final /* synthetic */ qeb b;

    public peb(qeb qebVar) {
        this.b = qebVar;
    }

    @Override // s11
    public final boolean a() {
        return true;
    }

    @Override // s11
    public final boolean d() {
        return true;
    }

    @Override // s11
    public final int e(int i) {
        cfb cfbVar = this.b.s0;
        m88 w = cfbVar.w();
        if (w == null) {
            return 0;
        }
        s78 s78Var = w.M0;
        qeb qebVar = cfbVar.s;
        float[] fArr = this.a;
        gl.q1(s78Var, qebVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + s78Var.getMeasuredHeight()));
    }

    @Override // s11
    public final boolean f(int i) {
        return false;
    }

    @Override // s11
    public final int h(int i) {
        return 0;
    }

    @Override // s11
    public final void b(float f) {
    }

    @Override // s11
    public final void c(w21 w21Var) {
    }

    @Override // s11
    public final void g(w21 w21Var) {
    }
}
