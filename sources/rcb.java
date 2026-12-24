// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class rcb implements s41 {
    public final int[] a = new int[2];
    public final /* synthetic */ zz0 b;
    public final /* synthetic */ meb c;

    public rcb(meb mebVar, zz0 zz0Var) {
        this.c = mebVar;
        this.b = zz0Var;
    }

    @Override // s41
    public final boolean a() {
        return true;
    }

    @Override // s41
    public final boolean d() {
        return true;
    }

    @Override // s41
    public final int e(int i) {
        zz0 zz0Var = this.b;
        int[] iArr = this.a;
        zz0Var.getLocationInWindow(iArr);
        int height = (zz0Var.getHeight() + iArr[1]) - zz0Var.getPaddingBottom();
        xcb xcbVar = this.c.S1;
        xcbVar.getLocationInWindow(iArr);
        return cn.M(4.0f) + (height - ((int) (xcbVar.b() + iArr[1])));
    }

    @Override // s41
    public final boolean f(int i) {
        return false;
    }

    @Override // s41
    public final int h(int i) {
        return 0;
    }

    @Override // s41
    public final void b(float f) {
    }

    @Override // s41
    public final void c(w51 w51Var) {
    }

    @Override // s41
    public final void g(w51 w51Var) {
    }
}
