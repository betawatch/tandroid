// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class lbb implements l41 {
    public final int[] a = new int[2];
    public final /* synthetic */ uz0 b;
    public final /* synthetic */ hdb c;

    public lbb(hdb hdbVar, uz0 uz0Var) {
        this.c = hdbVar;
        this.b = uz0Var;
    }

    @Override // l41
    public final boolean a() {
        return true;
    }

    @Override // l41
    public final boolean d() {
        return true;
    }

    @Override // l41
    public final int e(int i) {
        uz0 uz0Var = this.b;
        int[] iArr = this.a;
        uz0Var.getLocationInWindow(iArr);
        int height = (uz0Var.getHeight() + iArr[1]) - uz0Var.getPaddingBottom();
        rbb rbbVar = this.c.S1;
        rbbVar.getLocationInWindow(iArr);
        return an.M(4.0f) + (height - ((int) (rbbVar.b() + iArr[1])));
    }

    @Override // l41
    public final boolean f(int i) {
        return false;
    }

    @Override // l41
    public final int h(int i) {
        return 0;
    }

    @Override // l41
    public final void b(float f) {
    }

    @Override // l41
    public final void c(p51 p51Var) {
    }

    @Override // l41
    public final void g(p51 p51Var) {
    }
}
