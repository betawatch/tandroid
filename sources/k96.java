// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class k96 extends yx1 {
    public boolean ie;
    public final /* synthetic */ boolean je;
    public final /* synthetic */ long ke;
    public final /* synthetic */ l96 le;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k96(l96 l96Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.le = l96Var;
        this.je = z;
        this.ke = j;
        this.ie = false;
    }

    public final void Vd(long j, TLRPC.Chat chat) {
        if (cn.G1(getParentActivity())) {
            b4c.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.le.K0);
        }
    }

    @Override // yx1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.ie || !this.je) {
            return;
        }
        this.ie = true;
        pq7 messagesController = getMessagesController();
        long j = this.ke;
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
        if (hh2.h(N0)) {
            w51 K = d61.b0(this).K(R.raw.contact_check, xo6.M0(2131748710, null), xo6.M0(2131748709, null), new ij2(this, j, N0, (byte) 27));
            K.s = false;
            K.k(true);
        } else {
            w51 Q = d61.b0(this).Q(R.raw.contact_check, 36, xo6.M0(2131748710, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
