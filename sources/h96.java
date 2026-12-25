// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class h96 extends wx1 {
    public boolean ie;
    public final /* synthetic */ boolean je;
    public final /* synthetic */ long ke;
    public final /* synthetic */ i96 le;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h96(i96 i96Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.le = i96Var;
        this.je = z;
        this.ke = j;
        this.ie = false;
    }

    public final void Wd(long j, TLRPC.Chat chat) {
        if (cn.G1(getParentActivity())) {
            v2c.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.le.K0);
        }
    }

    @Override // wx1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.ie || !this.je) {
            return;
        }
        this.ie = true;
        cq7 messagesController = getMessagesController();
        long j = this.ke;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        if (fh2.h(O0)) {
            u51 K = b61.b0(this).K(R.raw.contact_check, uo6.M0(2131748713, null), uo6.M0(2131748712, null), new gj2(this, j, O0, (byte) 27));
            K.s = false;
            K.k(true);
        } else {
            u51 Q = b61.b0(this).Q(R.raw.contact_check, 36, uo6.M0(2131748713, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
