// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class qjb implements v21 {
    public final float[] a = new float[2];
    public final /* synthetic */ rjb b;

    public qjb(rjb rjbVar) {
        this.b = rjbVar;
    }

    @Override // v21
    public final boolean a() {
        return true;
    }

    @Override // v21
    public final boolean d() {
        return true;
    }

    @Override // v21
    public final int e(int i) {
        dkb dkbVar = this.b.i0;
        dd8 w = dkbVar.w();
        if (w == null) {
            return 0;
        }
        kc8 kc8Var = w.C0;
        rjb rjbVar = dkbVar.s;
        float[] fArr = this.a;
        ul.r1(kc8Var, rjbVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + kc8Var.getMeasuredHeight()));
    }

    @Override // v21
    public final boolean f(int i) {
        return false;
    }

    @Override // v21
    public final int h(int i) {
        return 0;
    }

    @Override // v21
    public final void b(float f) {
    }

    @Override // v21
    public final void c(z31 z31Var) {
    }

    @Override // v21
    public final void g(z31 z31Var) {
    }
}
