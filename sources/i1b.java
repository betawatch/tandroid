// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class i1b implements k31 {
    public final int[] a = new int[2];
    public final /* synthetic */ uy0 b;
    public final /* synthetic */ c3b c;

    public i1b(c3b c3bVar, uy0 uy0Var) {
        this.c = c3bVar;
        this.b = uy0Var;
    }

    @Override // k31
    public final boolean a() {
        return true;
    }

    @Override // k31
    public final boolean d() {
        return true;
    }

    @Override // k31
    public final int e(int i) {
        uy0 uy0Var = this.b;
        int[] iArr = this.a;
        uy0Var.getLocationInWindow(iArr);
        int height = (uy0Var.getHeight() + iArr[1]) - uy0Var.getPaddingBottom();
        o1b o1bVar = this.c.S1;
        o1bVar.getLocationInWindow(iArr);
        return nm.M(4.0f) + (height - ((int) (o1bVar.b() + iArr[1])));
    }

    @Override // k31
    public final boolean f(int i) {
        return false;
    }

    @Override // k31
    public final int h(int i) {
        return 0;
    }

    @Override // k31
    public final void b(float f) {
    }

    @Override // k31
    public final void c(n41 n41Var) {
    }

    @Override // k31
    public final void g(n41 n41Var) {
    }
}
