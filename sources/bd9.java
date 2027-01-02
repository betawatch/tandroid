// default package

import android.os.Bundle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bd9 extends ku1 {
    public boolean je;
    public final /* synthetic */ kxc ke;
    public final /* synthetic */ long le;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd9(Bundle bundle, kxc kxcVar, long j) {
        super(bundle);
        this.ke = kxcVar;
        this.le = j;
        this.je = false;
    }

    @Override // ku1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.je) {
            return;
        }
        this.je = true;
        w31 M = d41.b0(this).M(vci.b(this.ke), md6.M0(2131752828, null), md6.a0(null, null, 2131752829, pth.r(this.currentAccount, this.le)));
        M.s = false;
        M.j();
        gk4 gk4Var = this.S9;
        if (gk4Var != null) {
            gk4Var.c(true);
        }
    }
}
