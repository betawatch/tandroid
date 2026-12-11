// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class hkb implements a31 {
    public final float[] a = new float[2];
    public final /* synthetic */ ikb b;

    public hkb(ikb ikbVar) {
        this.b = ikbVar;
    }

    @Override // a31
    public final boolean a() {
        return true;
    }

    @Override // a31
    public final boolean d() {
        return true;
    }

    @Override // a31
    public final int e(int i) {
        ukb ukbVar = this.b.i0;
        zd8 w = ukbVar.w();
        if (w == null) {
            return 0;
        }
        fd8 fd8Var = w.C0;
        ikb ikbVar = ukbVar.s;
        float[] fArr = this.a;
        am.s1(fd8Var, ikbVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + fd8Var.getMeasuredHeight()));
    }

    @Override // a31
    public final boolean f(int i) {
        return false;
    }

    @Override // a31
    public final int h(int i) {
        return 0;
    }

    @Override // a31
    public final void b(float f) {
    }

    @Override // a31
    public final void c(e41 e41Var) {
    }

    @Override // a31
    public final void g(e41 e41Var) {
    }
}
