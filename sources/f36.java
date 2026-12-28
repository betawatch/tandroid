// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class f36 extends yv1 {
    public boolean je;
    public final /* synthetic */ boolean ke;
    public final /* synthetic */ long le;
    public final /* synthetic */ g36 me;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f36(g36 g36Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.me = g36Var;
        this.ke = z;
        this.le = j;
        this.je = false;
    }

    public final void ae(long j, tub tubVar) {
        if (nm.G1(getParentActivity())) {
            tee.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, tubVar.admin_rights != null, tubVar.creator, this.me.K0);
        }
    }

    @Override // yv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.je || !this.ke) {
            return;
        }
        this.je = true;
        gj7 messagesController = getMessagesController();
        long j = this.le;
        tub O0 = messagesController.O0(Long.valueOf(j));
        if (pe2.h(O0)) {
            n41 K = u41.b0(this).K(R.raw.contact_check, ki6.M0(2131748713, null), ki6.M0(2131748712, null), new ng2(this, j, O0, (byte) 27));
            K.s = false;
            K.k(true);
        } else {
            n41 Q = u41.b0(this).Q(R.raw.contact_check, 36, ki6.M0(2131748713, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
