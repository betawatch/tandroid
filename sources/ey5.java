// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ey5 extends zv1 {
    public boolean Md;
    public final /* synthetic */ boolean Nd;
    public final /* synthetic */ long Od;
    public final /* synthetic */ fy5 Pd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey5(fy5 fy5Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Pd = fy5Var;
        this.Nd = z;
        this.Od = j;
        this.Md = false;
    }

    public final void Id(long j, TLRPC.Chat chat) {
        if (hm.C1(getParentActivity())) {
            tmb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.Pd.J0);
        }
    }

    @Override // zv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Md || !this.Nd) {
            return;
        }
        this.Md = true;
        ye7 messagesController = getMessagesController();
        long j = this.Od;
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
        if (de2.h(N0)) {
            v31 K = d41.b0(this).K(R.raw.contact_check, nd6.M0(2131748793, null), nd6.M0(2131748792, null), new ag2(this, j, N0, (byte) 25));
            K.s = false;
            K.k(true);
        } else {
            v31 Q = d41.b0(this).Q(R.raw.contact_check, 36, nd6.M0(2131748793, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
