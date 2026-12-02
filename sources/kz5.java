// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class kz5 extends ov1 {
    public boolean Nd;
    public final /* synthetic */ boolean Od;
    public final /* synthetic */ long Pd;
    public final /* synthetic */ lz5 Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz5(lz5 lz5Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Qd = lz5Var;
        this.Od = z;
        this.Pd = j;
        this.Nd = false;
    }

    public final void Gd(long j, TLRPC.Chat chat) {
        if (gl.D1(getParentActivity())) {
            wob.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.Qd.H0);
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
            h31 K = p31.b0(this).K(R.raw.contact_check, ue6.M0(2131748817, null), ue6.M0(2131748816, null), new xf2(this, j, M0, (byte) 25));
            K.s = false;
            K.k(true);
        } else {
            h31 Q = p31.b0(this).Q(R.raw.contact_check, 36, ue6.M0(2131748817, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
