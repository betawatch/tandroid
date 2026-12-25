// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class avb implements q41 {
    public final float[] a = new float[2];
    public final /* synthetic */ bvb b;

    public avb(bvb bvbVar) {
        this.b = bvbVar;
    }

    @Override // q41
    public final boolean a() {
        return true;
    }

    @Override // q41
    public final boolean d() {
        return true;
    }

    @Override // q41
    public final int e(int i) {
        nvb nvbVar = this.b.m0;
        jm8 w = nvbVar.w();
        if (w == null) {
            return 0;
        }
        ql8 ql8Var = w.G0;
        bvb bvbVar = nvbVar.s;
        float[] fArr = this.a;
        cn.t1(ql8Var, bvbVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + ql8Var.getMeasuredHeight()));
    }

    @Override // q41
    public final boolean f(int i) {
        return false;
    }

    @Override // q41
    public final int h(int i) {
        return 0;
    }

    @Override // q41
    public final void b(float f) {
    }

    @Override // q41
    public final void c(u51 u51Var) {
    }

    @Override // q41
    public final void g(u51 u51Var) {
    }
}
