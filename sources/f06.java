// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class f06 extends bw1 {
    public boolean Nd;
    public final /* synthetic */ boolean Od;
    public final /* synthetic */ long Pd;
    public final /* synthetic */ g06 Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f06(g06 g06Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Qd = g06Var;
        this.Od = z;
        this.Pd = j;
        this.Nd = false;
    }

    public final void Hd(long j, TLRPC.Chat chat) {
        if (ol.D1(getParentActivity())) {
            ppb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.Qd.H0);
        }
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Nd || !this.Od) {
            return;
        }
        this.Nd = true;
        zg7 messagesController = getMessagesController();
        long j = this.Pd;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (ne2.h(M0)) {
            t31 K = b41.b0(this).K(R.raw.contact_check, pf6.M0(2131748817, null), pf6.M0(2131748816, null), new kg2(this, j, M0, (byte) 25));
            K.s = false;
            K.k(true);
        } else {
            t31 Q = b41.b0(this).Q(R.raw.contact_check, 36, pf6.M0(2131748817, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
