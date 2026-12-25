// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class tbb implements q41 {
    public final int[] a = new int[2];
    public final /* synthetic */ yz0 b;
    public final /* synthetic */ ndb c;

    public tbb(ndb ndbVar, yz0 yz0Var) {
        this.c = ndbVar;
        this.b = yz0Var;
    }

    @Override // q41
    public final boolean a() {
        return true;
    }

    @Override // q41
    public final boolean d() {
        return true;
    }

    @Override // q41
    public final int e(int i) {
        yz0 yz0Var = this.b;
        int[] iArr = this.a;
        yz0Var.getLocationInWindow(iArr);
        int height = (yz0Var.getHeight() + iArr[1]) - yz0Var.getPaddingBottom();
        zbb zbbVar = this.c.S1;
        zbbVar.getLocationInWindow(iArr);
        return cn.M(4.0f) + (height - ((int) (zbbVar.b() + iArr[1])));
    }

    @Override // q41
    public final boolean f(int i) {
        return false;
    }

    @Override // q41
    public final int h(int i) {
        return 0;
    }

    @Override // q41
    public final void b(float f) {
    }

    @Override // q41
    public final void c(u51 u51Var) {
    }

    @Override // q41
    public final void g(u51 u51Var) {
    }
}
