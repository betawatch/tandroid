// default package

import android.os.Bundle;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ug9 extends wu1 {
    public boolean je;
    public final /* synthetic */ nxc ke;
    public final /* synthetic */ long le;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug9(Bundle bundle, nxc nxcVar, long j) {
        super(bundle);
        this.ke = nxcVar;
        this.le = j;
        this.je = false;
    }

    @Override // wu1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.je) {
            return;
        }
        this.je = true;
        c41 O = j41.b0(this).O(roe.b(this.ke), rf6.M0(2131752828, null), rf6.a0(null, null, 2131752829, nth.r(this.currentAccount, this.le)));
        O.s = false;
        O.j();
        zl4 zl4Var = this.S9;
        if (zl4Var != null) {
            zl4Var.c(true);
        }
    }
}
