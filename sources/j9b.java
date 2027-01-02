// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class j9b implements u21 {
    public final float[] a = new float[2];
    public final /* synthetic */ k9b b;

    public j9b(k9b k9bVar) {
        this.b = k9bVar;
    }

    @Override // u21
    public final boolean a() {
        return true;
    }

    @Override // u21
    public final boolean d() {
        return true;
    }

    @Override // u21
    public final int e(int i) {
        v9b v9bVar = this.b.m0;
        f98 x = v9bVar.x();
        if (x == null) {
            return 0;
        }
        m88 m88Var = x.G0;
        k9b k9bVar = v9bVar.s;
        float[] fArr = this.a;
        pm.t1(m88Var, k9bVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + m88Var.getMeasuredHeight()));
    }

    @Override // u21
    public final boolean f(int i) {
        return false;
    }

    @Override // u21
    public final int h(int i) {
        return 0;
    }

    @Override // u21
    public final void b(float f) {
    }

    @Override // u21
    public final void c(w31 w31Var) {
    }

    @Override // u21
    public final void g(w31 w31Var) {
    }
}
