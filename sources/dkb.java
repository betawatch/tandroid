// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class dkb implements k31 {
    public final float[] a = new float[2];
    public final /* synthetic */ ekb b;

    public dkb(ekb ekbVar) {
        this.b = ekbVar;
    }

    @Override // k31
    public final boolean a() {
        return true;
    }

    @Override // k31
    public final boolean d() {
        return true;
    }

    @Override // k31
    public final int e(int i) {
        qkb qkbVar = this.b.m0;
        bf8 x = qkbVar.x();
        if (x == null) {
            return 0;
        }
        ie8 ie8Var = x.G0;
        ekb ekbVar = qkbVar.s;
        float[] fArr = this.a;
        nm.t1(ie8Var, ekbVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + ie8Var.getMeasuredHeight()));
    }

    @Override // k31
    public final boolean f(int i) {
        return false;
    }

    @Override // k31
    public final int h(int i) {
        return 0;
    }

    @Override // k31
    public final void b(float f) {
    }

    @Override // k31
    public final void c(n41 n41Var) {
    }

    @Override // k31
    public final void g(n41 n41Var) {
    }
}
