// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jwa implements z21 {
    public final int[] a = new int[2];
    public final /* synthetic */ jy0 b;
    public final /* synthetic */ zxa c;

    public jwa(zxa zxaVar, jy0 jy0Var) {
        this.c = zxaVar;
        this.b = jy0Var;
    }

    @Override // z21
    public final boolean a() {
        return true;
    }

    @Override // z21
    public final boolean d() {
        return true;
    }

    @Override // z21
    public final int e(int i) {
        jy0 jy0Var = this.b;
        int[] iArr = this.a;
        jy0Var.getLocationInWindow(iArr);
        int height = (jy0Var.getHeight() + iArr[1]) - jy0Var.getPaddingBottom();
        nwa nwaVar = this.c.S1;
        nwaVar.getLocationInWindow(iArr);
        return pm.M(4.0f) + (height - ((int) (nwaVar.b() + iArr[1])));
    }

    @Override // z21
    public final boolean f(int i) {
        return false;
    }

    @Override // z21
    public final int h(int i) {
        return 0;
    }

    @Override // z21
    public final void b(float f) {
    }

    @Override // z21
    public final void c(c41 c41Var) {
    }

    @Override // z21
    public final void g(c41 c41Var) {
    }
}
