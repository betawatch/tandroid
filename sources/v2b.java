// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class v2b implements a31 {
    public final int[] a = new int[2];
    public final /* synthetic */ my0 b;
    public final /* synthetic */ p4b c;

    public v2b(p4b p4bVar, my0 my0Var) {
        this.c = p4bVar;
        this.b = my0Var;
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
        my0 my0Var = this.b;
        int[] iArr = this.a;
        my0Var.getLocationInWindow(iArr);
        int height = (my0Var.getHeight() + iArr[1]) - my0Var.getPaddingBottom();
        a3b a3bVar = this.c.P1;
        a3bVar.getLocationInWindow(iArr);
        return bm.M(4.0f) + (height - ((int) (a3bVar.b() + iArr[1])));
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
