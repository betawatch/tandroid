// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class s26 extends gw1 {
    public boolean Yd;
    public final /* synthetic */ boolean Zd;
    public final /* synthetic */ long ae;
    public final /* synthetic */ t26 be;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s26(t26 t26Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.be = t26Var;
        this.Zd = z;
        this.ae = j;
        this.Yd = false;
    }

    public final void Id(long j, TLRPC.Chat chat) {
        if (bm.F1(getParentActivity())) {
            mtb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.be.H0);
        }
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Yd || !this.Zd) {
            return;
        }
        this.Yd = true;
        ij7 messagesController = getMessagesController();
        long j = this.ae;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (bf2.h(M0)) {
            e41 K = m41.b0(this).K(R.raw.contact_check, fi6.M0(2131748792, null), fi6.M0(2131748791, null), new bh2(this, j, M0, (byte) 25));
            K.s = false;
            K.k(true);
        } else {
            e41 Q = m41.b0(this).Q(R.raw.contact_check, 36, fi6.M0(2131748792, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
