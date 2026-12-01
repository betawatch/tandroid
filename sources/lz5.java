// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lz5 extends ov1 {
    public boolean Nd;
    public final /* synthetic */ boolean Od;
    public final /* synthetic */ long Pd;
    public final /* synthetic */ mz5 Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz5(mz5 mz5Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Qd = mz5Var;
        this.Od = z;
        this.Pd = j;
        this.Nd = false;
    }

    public final void Fd(long j, TLRPC.Chat chat) {
        if (gl.D1(getParentActivity())) {
            vob.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.Qd.H0);
        }
    }

    @Override // ov1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Nd || !this.Od) {
            return;
        }
        this.Nd = true;
        fg7 messagesController = getMessagesController();
        long j = this.Pd;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (ae2.h(M0)) {
            h31 K = p31.b0(this).K(R.raw.contact_check, ve6.M0(2131748817, null), ve6.M0(2131748816, null), new xf2(this, j, M0, (byte) 25));
            K.s = false;
            K.k(true);
        } else {
            h31 Q = p31.b0(this).Q(R.raw.contact_check, 36, ve6.M0(2131748817, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
