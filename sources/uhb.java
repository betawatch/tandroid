// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class uhb implements p21 {
    public final float[] a = new float[2];
    public final /* synthetic */ vhb b;

    public uhb(vhb vhbVar) {
        this.b = vhbVar;
    }

    @Override // p21
    public final boolean a() {
        return true;
    }

    @Override // p21
    public final boolean d() {
        return true;
    }

    @Override // p21
    public final int e(int i) {
        hib hibVar = this.b.C0;
        ob8 x = hibVar.x();
        if (x == null) {
            return 0;
        }
        ta8 ta8Var = x.W0;
        vhb vhbVar = hibVar.s;
        float[] fArr = this.a;
        ol.q1(ta8Var, vhbVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + ta8Var.getMeasuredHeight()));
    }

    @Override // p21
    public final boolean f(int i) {
        return false;
    }

    @Override // p21
    public final int h(int i) {
        return 0;
    }

    @Override // p21
    public final void b(float f) {
    }

    @Override // p21
    public final void c(t31 t31Var) {
    }

    @Override // p21
    public final void g(t31 t31Var) {
    }
}
