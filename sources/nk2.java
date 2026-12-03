// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class nk2 implements rsa {
    public final /* synthetic */ lk2 a;
    public final /* synthetic */ pk2 b;

    public nk2(pk2 pk2Var, lk2 lk2Var) {
        this.b = pk2Var;
        this.a = lk2Var;
    }

    @Override // rsa
    public final void k(int i) {
        pk2 pk2Var = this.b;
        pk2Var.p1 = i;
        pk2Var.z0(true);
    }

    @Override // rsa
    public final void p() {
        int measuredHeight = this.b.j1.getMeasuredHeight();
        lk2 lk2Var = this.a;
        lk2Var.z(0 - lk2Var.getScrollX(), measuredHeight - lk2Var.getScrollY(), false);
    }
}
