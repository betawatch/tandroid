// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class dob implements x21 {
    public final float[] a = new float[2];
    public final /* synthetic */ eob b;

    public dob(eob eobVar) {
        this.b = eobVar;
    }

    @Override // x21
    public final boolean a() {
        return true;
    }

    @Override // x21
    public final boolean d() {
        return true;
    }

    @Override // x21
    public final int e(int i) {
        qob qobVar = this.b.j0;
        vg8 x = qobVar.x();
        if (x == null) {
            return 0;
        }
        cg8 cg8Var = x.D0;
        eob eobVar = qobVar.s;
        float[] fArr = this.a;
        bm.t1(cg8Var, eobVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + cg8Var.getMeasuredHeight()));
    }

    @Override // x21
    public final boolean f(int i) {
        return false;
    }

    @Override // x21
    public final int h(int i) {
        return 0;
    }

    @Override // x21
    public final void b(float f) {
    }

    @Override // x21
    public final void c(b41 b41Var) {
    }

    @Override // x21
    public final void g(b41 b41Var) {
    }
}
