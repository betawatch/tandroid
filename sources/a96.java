// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a96 extends qx1 {
    public boolean je;
    public final /* synthetic */ boolean ke;
    public final /* synthetic */ long le;
    public final /* synthetic */ b96 me;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a96(b96 b96Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.me = b96Var;
        this.ke = z;
        this.le = j;
        this.je = false;
    }

    public final void ae(long j, TLRPC.Chat chat) {
        if (an.G1(getParentActivity())) {
            xld.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.me.K0);
        }
    }

    @Override // qx1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.je || !this.ke) {
            return;
        }
        this.je = true;
        wp7 messagesController = getMessagesController();
        long j = this.le;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        if (xg2.h(O0)) {
            p51 K = w51.b0(this).K(R.raw.contact_check, oo6.M0(2131748713, null), oo6.M0(2131748712, null), new yi2(this, j, O0, (byte) 27));
            K.s = false;
            K.k(true);
        } else {
            p51 Q = w51.b0(this).Q(R.raw.contact_check, 36, oo6.M0(2131748713, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
