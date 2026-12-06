// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class u06 extends gw1 {
    public boolean Vd;
    public final /* synthetic */ boolean Wd;
    public final /* synthetic */ long Xd;
    public final /* synthetic */ v06 Yd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u06(v06 v06Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.Yd = v06Var;
        this.Wd = z;
        this.Xd = j;
        this.Vd = false;
    }

    public final void Jd(long j, TLRPC.Chat chat) {
        if (ul.E1(getParentActivity())) {
            jrb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, chat.admin_rights != null, chat.creator, this.Yd.H0);
        }
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.Vd || !this.Wd) {
            return;
        }
        this.Vd = true;
        qh7 messagesController = getMessagesController();
        long j = this.Xd;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (se2.h(M0)) {
            z31 K = h41.b0(this).K(R.raw.contact_check, fg6.M0(2131748818, null), fg6.M0(2131748817, null), new pg2(this, j, M0, (byte) 25));
            K.s = false;
            K.k(true);
        } else {
            z31 Q = h41.b0(this).Q(R.raw.contact_check, 36, fg6.M0(2131748818, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
