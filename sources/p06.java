// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class p06 extends bw1 {
    public boolean Vd;
    public final /* synthetic */ boolean Wd;
    public final /* synthetic */ long Xd;
    public final /* synthetic */ q06 Yd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p06(q06 q06Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Yd = q06Var;
        this.Wd = z;
        this.Xd = j;
        this.Vd = false;
    }

    public final void Id(long j, TLRPC.Chat chat) {
        if (pl.E1(getParentActivity())) {
            crb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.Yd.H0);
        }
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Vd || !this.Wd) {
            return;
        }
        this.Vd = true;
        kh7 messagesController = getMessagesController();
        long j = this.Xd;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (ne2.h(M0)) {
            u31 K = c41.b0(this).K(R.raw.contact_check, ag6.M0(2131748817, null), ag6.M0(2131748816, null), new kg2(this, j, M0, (byte) 25));
            K.s = false;
            K.k(true);
        } else {
            u31 Q = c41.b0(this).Q(R.raw.contact_check, 36, ag6.M0(2131748817, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
