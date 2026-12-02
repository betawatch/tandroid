// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class mk2 implements rsa {
    public final /* synthetic */ kk2 a;
    public final /* synthetic */ ok2 b;

    public mk2(ok2 ok2Var, kk2 kk2Var) {
        this.b = ok2Var;
        this.a = kk2Var;
    }

    @Override // rsa
    public final void k(int i) {
        ok2 ok2Var = this.b;
        ok2Var.p1 = i;
        ok2Var.z0(true);
    }

    @Override // rsa
    public final void p() {
        int measuredHeight = this.b.j1.getMeasuredHeight();
        kk2 kk2Var = this.a;
        kk2Var.z(0 - kk2Var.getScrollX(), measuredHeight - kk2Var.getScrollY(), false);
    }
}
