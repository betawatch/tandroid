// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class amb implements a31 {
    public final float[] a = new float[2];
    public final /* synthetic */ bmb b;

    public amb(bmb bmbVar) {
        this.b = bmbVar;
    }

    @Override // a31
    public final boolean a() {
        return true;
    }

    @Override // a31
    public final boolean d() {
        return true;
    }

    @Override // a31
    public final int e(int i) {
        nmb nmbVar = this.b.j0;
        ef8 w = nmbVar.w();
        if (w == null) {
            return 0;
        }
        ke8 ke8Var = w.D0;
        bmb bmbVar = nmbVar.s;
        float[] fArr = this.a;
        bm.s1(ke8Var, bmbVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + ke8Var.getMeasuredHeight()));
    }

    @Override // a31
    public final boolean f(int i) {
        return false;
    }

    @Override // a31
    public final int h(int i) {
        return 0;
    }

    @Override // a31
    public final void b(float f) {
    }

    @Override // a31
    public final void c(e41 e41Var) {
    }

    @Override // a31
    public final void g(e41 e41Var) {
    }
}
