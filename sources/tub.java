// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class tub implements l41 {
    public final float[] a = new float[2];
    public final /* synthetic */ uub b;

    public tub(uub uubVar) {
        this.b = uubVar;
    }

    @Override // l41
    public final boolean a() {
        return true;
    }

    @Override // l41
    public final boolean d() {
        return true;
    }

    @Override // l41
    public final int e(int i) {
        gvb gvbVar = this.b.m0;
        fm8 x = gvbVar.x();
        if (x == null) {
            return 0;
        }
        ml8 ml8Var = x.G0;
        uub uubVar = gvbVar.s;
        float[] fArr = this.a;
        an.t1(ml8Var, uubVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + ml8Var.getMeasuredHeight()));
    }

    @Override // l41
    public final boolean f(int i) {
        return false;
    }

    @Override // l41
    public final int h(int i) {
        return 0;
    }

    @Override // l41
    public final void b(float f) {
    }

    @Override // l41
    public final void c(p51 p51Var) {
    }

    @Override // l41
    public final void g(p51 p51Var) {
    }
}
