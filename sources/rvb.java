// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class rvb implements m41 {
    public final float[] a = new float[2];
    public final /* synthetic */ svb b;

    public rvb(svb svbVar) {
        this.b = svbVar;
    }

    @Override // m41
    public final boolean a() {
        return true;
    }

    @Override // m41
    public final boolean d() {
        return true;
    }

    @Override // m41
    public final int e(int i) {
        ewb ewbVar = this.b.m0;
        fn8 x = ewbVar.x();
        if (x == null) {
            return 0;
        }
        mm8 mm8Var = x.G0;
        svb svbVar = ewbVar.s;
        float[] fArr = this.a;
        an.t1(mm8Var, svbVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + mm8Var.getMeasuredHeight()));
    }

    @Override // m41
    public final boolean f(int i) {
        return false;
    }

    @Override // m41
    public final int h(int i) {
        return 0;
    }

    @Override // m41
    public final void b(float f) {
    }

    @Override // m41
    public final void c(q51 q51Var) {
    }

    @Override // m41
    public final void g(q51 q51Var) {
    }
}
