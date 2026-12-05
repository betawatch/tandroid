// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class hjb implements q21 {
    public final float[] a = new float[2];
    public final /* synthetic */ ijb b;

    public hjb(ijb ijbVar) {
        this.b = ijbVar;
    }

    @Override // q21
    public final boolean a() {
        return true;
    }

    @Override // q21
    public final boolean d() {
        return true;
    }

    @Override // q21
    public final int e(int i) {
        ujb ujbVar = this.b.C0;
        wc8 x = ujbVar.x();
        if (x == null) {
            return 0;
        }
        dc8 dc8Var = x.W0;
        ijb ijbVar = ujbVar.s;
        float[] fArr = this.a;
        pl.r1(dc8Var, ijbVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + dc8Var.getMeasuredHeight()));
    }

    @Override // q21
    public final boolean f(int i) {
        return false;
    }

    @Override // q21
    public final int h(int i) {
        return 0;
    }

    @Override // q21
    public final void b(float f) {
    }

    @Override // q21
    public final void c(u31 u31Var) {
    }

    @Override // q21
    public final void g(u31 u31Var) {
    }
}
