// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class seb implements z21 {
    public final float[] a = new float[2];
    public final /* synthetic */ teb b;

    public seb(teb tebVar) {
        this.b = tebVar;
    }

    @Override // z21
    public final boolean a() {
        return true;
    }

    @Override // z21
    public final boolean d() {
        return true;
    }

    @Override // z21
    public final int e(int i) {
        efb efbVar = this.b.m0;
        xb8 x = efbVar.x();
        if (x == null) {
            return 0;
        }
        eb8 eb8Var = x.G0;
        teb tebVar = efbVar.s;
        float[] fArr = this.a;
        pm.t1(eb8Var, tebVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + eb8Var.getMeasuredHeight()));
    }

    @Override // z21
    public final boolean f(int i) {
        return false;
    }

    @Override // z21
    public final int h(int i) {
        return 0;
    }

    @Override // z21
    public final void b(float f) {
    }

    @Override // z21
    public final void c(c41 c41Var) {
    }

    @Override // z21
    public final void g(c41 c41Var) {
    }
}
