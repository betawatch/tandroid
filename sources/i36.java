// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class i36 extends zv1 {
    public boolean be;
    public final /* synthetic */ boolean ce;
    public final /* synthetic */ long de;
    public final /* synthetic */ j36 ee;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i36(j36 j36Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.ee = j36Var;
        this.ce = z;
        this.de = j;
        this.be = false;
    }

    public final void Md(long j, TLRPC.Chat chat) {
        if (bm.G1(getParentActivity())) {
            gwb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.ee.H0);
        }
    }

    @Override // zv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.be || !this.ce) {
            return;
        }
        this.be = true;
        pk7 messagesController = getMessagesController();
        long j = this.de;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (bf2.h(M0)) {
            b41 K = j41.b0(this).K(R.raw.contact_check, wi6.M0(2131748743, null), wi6.M0(2131748742, null), new bh2(this, j, M0, (byte) 25));
            K.s = false;
            K.k(true);
        } else {
            b41 Q = j41.b0(this).Q(R.raw.contact_check, 36, wi6.M0(2131748743, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
