// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class dmb implements a31 {
    public final float[] a = new float[2];
    public final /* synthetic */ emb b;

    public dmb(emb embVar) {
        this.b = embVar;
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
        qmb qmbVar = this.b.j0;
        ff8 w = qmbVar.w();
        if (w == null) {
            return 0;
        }
        le8 le8Var = w.D0;
        emb embVar = qmbVar.s;
        float[] fArr = this.a;
        bm.s1(le8Var, embVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + le8Var.getMeasuredHeight()));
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
