// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class tlb implements a31 {
    public final float[] a = new float[2];
    public final /* synthetic */ ulb b;

    public tlb(ulb ulbVar) {
        this.b = ulbVar;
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
        gmb gmbVar = this.b.j0;
        bf8 w = gmbVar.w();
        if (w == null) {
            return 0;
        }
        he8 he8Var = w.D0;
        ulb ulbVar = gmbVar.s;
        float[] fArr = this.a;
        bm.s1(he8Var, ulbVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + he8Var.getMeasuredHeight()));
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
