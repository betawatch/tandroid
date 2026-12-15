// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class u26 extends gw1 {
    public boolean Yd;
    public final /* synthetic */ boolean Zd;
    public final /* synthetic */ long ae;
    public final /* synthetic */ v26 be;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u26(v26 v26Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.be = v26Var;
        this.Zd = z;
        this.ae = j;
        this.Yd = false;
    }

    public final void Id(long j, TLRPC.Chat chat) {
        if (bm.F1(getParentActivity())) {
            ttb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.be.H0);
        }
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Yd || !this.Zd) {
            return;
        }
        this.Yd = true;
        lj7 messagesController = getMessagesController();
        long j = this.ae;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (bf2.h(M0)) {
            e41 K = m41.b0(this).K(R.raw.contact_check, hi6.M0(2131748792, null), hi6.M0(2131748791, null), new bh2(this, j, M0, (byte) 25));
            K.s = false;
            K.k(true);
        } else {
            e41 Q = m41.b0(this).Q(R.raw.contact_check, 36, hi6.M0(2131748792, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
