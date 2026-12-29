// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class b3b implements l31 {
    public final int[] a = new int[2];
    public final /* synthetic */ uy0 b;
    public final /* synthetic */ v4b c;

    public b3b(v4b v4bVar, uy0 uy0Var) {
        this.c = v4bVar;
        this.b = uy0Var;
    }

    @Override // l31
    public final boolean a() {
        return true;
    }

    @Override // l31
    public final boolean d() {
        return true;
    }

    @Override // l31
    public final int e(int i) {
        uy0 uy0Var = this.b;
        int[] iArr = this.a;
        uy0Var.getLocationInWindow(iArr);
        int height = (uy0Var.getHeight() + iArr[1]) - uy0Var.getPaddingBottom();
        h3b h3bVar = this.c.S1;
        h3bVar.getLocationInWindow(iArr);
        return nm.M(4.0f) + (height - ((int) (h3bVar.b() + iArr[1])));
    }

    @Override // l31
    public final boolean f(int i) {
        return false;
    }

    @Override // l31
    public final int h(int i) {
        return 0;
    }

    @Override // l31
    public final void b(float f) {
    }

    @Override // l31
    public final void c(o41 o41Var) {
    }

    @Override // l31
    public final void g(o41 o41Var) {
    }
}
