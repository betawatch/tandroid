// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class km2 implements n4b {
    public final /* synthetic */ im2 a;
    public final /* synthetic */ mm2 b;

    public km2(mm2 mm2Var, im2 im2Var) {
        this.b = mm2Var;
        this.a = im2Var;
    }

    @Override // n4b
    public final void n(int i) {
        mm2 mm2Var = this.b;
        mm2Var.s1 = i;
        mm2Var.y0(true);
    }

    @Override // n4b
    public final void q() {
        int measuredHeight = this.b.m1.getMeasuredHeight();
        im2 im2Var = this.a;
        im2Var.z(0 - im2Var.getScrollX(), measuredHeight - im2Var.getScrollY(), false);
    }
}
