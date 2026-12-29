// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class g36 extends yv1 {
    public boolean je;
    public final /* synthetic */ boolean ke;
    public final /* synthetic */ long le;
    public final /* synthetic */ h36 me;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g36(h36 h36Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.me = h36Var;
        this.ke = z;
        this.le = j;
        this.je = false;
    }

    public final void ce(long j, bxb bxbVar) {
        if (nm.G1(getParentActivity())) {
            phe.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, bxbVar.admin_rights != null, bxbVar.creator, this.me.K0);
        }
    }

    @Override // yv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.je || !this.ke) {
            return;
        }
        this.je = true;
        mk7 messagesController = getMessagesController();
        long j = this.le;
        bxb O0 = messagesController.O0(Long.valueOf(j));
        if (qe2.h(O0)) {
            o41 K = v41.b0(this).K(R.raw.contact_check, fj6.M0(2131748713, null), fj6.M0(2131748712, null), new og2(this, j, O0, (byte) 27));
            K.s = false;
            K.k(true);
        } else {
            o41 Q = v41.b0(this).Q(R.raw.contact_check, 36, fj6.M0(2131748713, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
