// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jx5 extends cv1 {
    public boolean Kd;
    public final /* synthetic */ boolean Ld;
    public final /* synthetic */ long Md;
    public final /* synthetic */ kx5 Nd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jx5(kx5 kx5Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Nd = kx5Var;
        this.Ld = z;
        this.Md = j;
        this.Kd = false;
    }

    public final void Gd(long j, TLRPC.Chat chat) {
        if (gl.D1(getParentActivity())) {
            hmb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.Nd.J0);
        }
    }

    @Override // cv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Kd || !this.Ld) {
            return;
        }
        this.Kd = true;
        ce7 messagesController = getMessagesController();
        long j = this.Md;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (fd2.h(M0)) {
            w21 K = e31.b0(this).K(R.raw.contact_check, sc6.M0(2131748817, null), sc6.M0(2131748816, null), new df2(this, j, M0, (byte) 25));
            K.s = false;
            K.k(true);
        } else {
            w21 Q = e31.b0(this).Q(R.raw.contact_check, 36, sc6.M0(2131748817, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
