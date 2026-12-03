// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class e06 extends bw1 {
    public boolean Nd;
    public final /* synthetic */ boolean Od;
    public final /* synthetic */ long Pd;
    public final /* synthetic */ f06 Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e06(f06 f06Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Qd = f06Var;
        this.Od = z;
        this.Pd = j;
        this.Nd = false;
    }

    public final void Hd(long j, TLRPC.Chat chat) {
        if (ol.D1(getParentActivity())) {
            opb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.Qd.H0);
        }
    }

    @Override // bw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Nd || !this.Od) {
            return;
        }
        this.Nd = true;
        yg7 messagesController = getMessagesController();
        long j = this.Pd;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (ne2.h(M0)) {
            t31 K = b41.b0(this).K(R.raw.contact_check, of6.M0(2131748817, null), of6.M0(2131748816, null), new kg2(this, j, M0, (byte) 25));
            K.s = false;
            K.k(true);
        } else {
            t31 Q = b41.b0(this).Q(R.raw.contact_check, 36, of6.M0(2131748817, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
