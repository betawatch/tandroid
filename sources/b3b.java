// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class b3b implements a31 {
    public final int[] a = new int[2];
    public final /* synthetic */ my0 b;
    public final /* synthetic */ v4b c;

    public b3b(v4b v4bVar, my0 my0Var) {
        this.c = v4bVar;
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
        g3b g3bVar = this.c.P1;
        g3bVar.getLocationInWindow(iArr);
        return bm.M(4.0f) + (height - ((int) (g3bVar.b() + iArr[1])));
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
