// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class kcb implements m41 {
    public final int[] a = new int[2];
    public final /* synthetic */ uz0 b;
    public final /* synthetic */ geb c;

    public kcb(geb gebVar, uz0 uz0Var) {
        this.c = gebVar;
        this.b = uz0Var;
    }

    @Override // m41
    public final boolean a() {
        return true;
    }

    @Override // m41
    public final boolean d() {
        return true;
    }

    @Override // m41
    public final int e(int i) {
        uz0 uz0Var = this.b;
        int[] iArr = this.a;
        uz0Var.getLocationInWindow(iArr);
        int height = (uz0Var.getHeight() + iArr[1]) - uz0Var.getPaddingBottom();
        qcb qcbVar = this.c.S1;
        qcbVar.getLocationInWindow(iArr);
        return an.M(4.0f) + (height - ((int) (qcbVar.b() + iArr[1])));
    }

    @Override // m41
    public final boolean f(int i) {
        return false;
    }

    @Override // m41
    public final int h(int i) {
        return 0;
    }

    @Override // m41
    public final void b(float f) {
    }

    @Override // m41
    public final void c(q51 q51Var) {
    }

    @Override // m41
    public final void g(q51 q51Var) {
    }
}
