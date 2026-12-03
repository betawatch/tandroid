// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class g06 extends cw1 {
    public boolean Qd;
    public final /* synthetic */ boolean Rd;
    public final /* synthetic */ long Sd;
    public final /* synthetic */ h06 Td;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g06(h06 h06Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Td = h06Var;
        this.Rd = z;
        this.Sd = j;
        this.Qd = false;
    }

    public final void Hd(long j, TLRPC.Chat chat) {
        if (pl.E1(getParentActivity())) {
            ppb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.Td.H0);
        }
    }

    @Override // cw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Qd || !this.Rd) {
            return;
        }
        this.Qd = true;
        ah7 messagesController = getMessagesController();
        long j = this.Sd;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (oe2.h(M0)) {
            u31 K = c41.b0(this).K(R.raw.contact_check, qf6.M0(2131748817, null), qf6.M0(2131748816, null), new lg2(this, j, M0, (byte) 25));
            K.s = false;
            K.k(true);
        } else {
            u31 Q = c41.b0(this).Q(R.raw.contact_check, 36, qf6.M0(2131748817, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
