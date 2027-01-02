// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mra implements u21 {
    public final int[] a = new int[2];
    public final /* synthetic */ ey0 b;
    public final /* synthetic */ bta c;

    public mra(bta btaVar, ey0 ey0Var) {
        this.c = btaVar;
        this.b = ey0Var;
    }

    @Override // u21
    public final boolean a() {
        return true;
    }

    @Override // u21
    public final boolean d() {
        return true;
    }

    @Override // u21
    public final int e(int i) {
        ey0 ey0Var = this.b;
        int[] iArr = this.a;
        ey0Var.getLocationInWindow(iArr);
        int height = (ey0Var.getHeight() + iArr[1]) - ey0Var.getPaddingBottom();
        qra qraVar = this.c.S1;
        qraVar.getLocationInWindow(iArr);
        return pm.M(4.0f) + (height - ((int) (qraVar.b() + iArr[1])));
    }

    @Override // u21
    public final boolean f(int i) {
        return false;
    }

    @Override // u21
    public final int h(int i) {
        return 0;
    }

    @Override // u21
    public final void b(float f) {
    }

    @Override // u21
    public final void c(w31 w31Var) {
    }

    @Override // u21
    public final void g(w31 w31Var) {
    }
}
