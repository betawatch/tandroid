// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class uhb implements q21 {
    public final float[] a = new float[2];
    public final /* synthetic */ vhb b;

    public uhb(vhb vhbVar) {
        this.b = vhbVar;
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
        hib hibVar = this.b.C0;
        ob8 x = hibVar.x();
        if (x == null) {
            return 0;
        }
        ta8 ta8Var = x.W0;
        vhb vhbVar = hibVar.s;
        float[] fArr = this.a;
        pl.r1(ta8Var, vhbVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + ta8Var.getMeasuredHeight()));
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
