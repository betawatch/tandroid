// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c96 extends rx1 {
    public boolean je;
    public final /* synthetic */ boolean ke;
    public final /* synthetic */ long le;
    public final /* synthetic */ d96 me;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c96(d96 d96Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.me = d96Var;
        this.ke = z;
        this.le = j;
        this.je = false;
    }

    public final void ae(long j, TLRPC.Chat chat) {
        if (an.G1(getParentActivity())) {
            gnd.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.me.K0);
        }
    }

    @Override // rx1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.je || !this.ke) {
            return;
        }
        this.je = true;
        kq7 messagesController = getMessagesController();
        long j = this.le;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        if (yg2.h(O0)) {
            q51 K = x51.b0(this).K(R.raw.contact_check, qo6.M0(2131748713, null), qo6.M0(2131748712, null), new zi2(this, j, O0, (byte) 27));
            K.s = false;
            K.k(true);
        } else {
            q51 Q = x51.b0(this).Q(R.raw.contact_check, 36, qo6.M0(2131748713, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
