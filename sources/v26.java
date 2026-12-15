// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class v26 extends gw1 {
    public boolean Yd;
    public final /* synthetic */ boolean Zd;
    public final /* synthetic */ long ae;
    public final /* synthetic */ w26 be;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v26(w26 w26Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.be = w26Var;
        this.Zd = z;
        this.ae = j;
        this.Yd = false;
    }

    public final void Id(long j, TLRPC.Chat chat) {
        if (bm.F1(getParentActivity())) {
            wtb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.be.H0);
        }
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Yd || !this.Zd) {
            return;
        }
        this.Yd = true;
        mj7 messagesController = getMessagesController();
        long j = this.ae;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (bf2.h(M0)) {
            e41 K = m41.b0(this).K(R.raw.contact_check, ii6.M0(2131748792, null), ii6.M0(2131748791, null), new bh2(this, j, M0, (byte) 25));
            K.s = false;
            K.k(true);
        } else {
            e41 Q = m41.b0(this).Q(R.raw.contact_check, 36, ii6.M0(2131748792, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
