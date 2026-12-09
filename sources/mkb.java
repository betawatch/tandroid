// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class mkb implements a31 {
    public final float[] a = new float[2];
    public final /* synthetic */ nkb b;

    public mkb(nkb nkbVar) {
        this.b = nkbVar;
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
        zkb zkbVar = this.b.i0;
        ie8 w = zkbVar.w();
        if (w == null) {
            return 0;
        }
        od8 od8Var = w.C0;
        nkb nkbVar = zkbVar.s;
        float[] fArr = this.a;
        bm.s1(od8Var, nkbVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + od8Var.getMeasuredHeight()));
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
