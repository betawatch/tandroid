// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class my5 extends cv1 {
    public boolean Nd;
    public final /* synthetic */ boolean Od;
    public final /* synthetic */ long Pd;
    public final /* synthetic */ ny5 Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my5(ny5 ny5Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Qd = ny5Var;
        this.Od = z;
        this.Pd = j;
        this.Nd = false;
    }

    public final void Gd(long j, TLRPC.Chat chat) {
        if (hl.D1(getParentActivity())) {
            pnb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.Qd.J0);
        }
    }

    @Override // cv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Nd || !this.Od) {
            return;
        }
        this.Nd = true;
        ef7 messagesController = getMessagesController();
        long j = this.Pd;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (gd2.h(M0)) {
            w21 K = e31.b0(this).K(R.raw.contact_check, xd6.M0(2131748817, null), xd6.M0(2131748816, null), new ef2(this, j, M0, (byte) 25));
            K.s = false;
            K.k(true);
        } else {
            w21 Q = e31.b0(this).Q(R.raw.contact_check, 36, xd6.M0(2131748817, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
