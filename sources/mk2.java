// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
