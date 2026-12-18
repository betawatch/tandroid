// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class c86 extends zw1 {
    public boolean ce;
    public final /* synthetic */ boolean de;
    public final /* synthetic */ long ee;
    public final /* synthetic */ d86 fe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c86(d86 d86Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.fe = d86Var;
        this.de = z;
        this.ee = j;
        this.ce = false;
    }

    public final void Pd(long j, TLRPC.Chat chat) {
        if (cm.F1(getParentActivity())) {
            a2c.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.fe.K0);
        }
    }

    @Override // zw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.ce || !this.de) {
            return;
        }
        this.ce = true;
        ep7 messagesController = getMessagesController();
        long j = this.ee;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (dg2.h(M0)) {
            w41 K = d51.b0(this).K(R.raw.contact_check, on6.M0(2131748756, null), on6.M0(2131748755, null), new ei2(this, j, M0, (byte) 27));
            K.s = false;
            K.k(true);
        } else {
            w41 Q = d51.b0(this).Q(R.raw.contact_check, 36, on6.M0(2131748756, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
