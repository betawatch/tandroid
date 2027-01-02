// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tx5 extends ku1 {
    public boolean je;
    public final /* synthetic */ boolean ke;
    public final /* synthetic */ long le;
    public final /* synthetic */ ux5 me;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tx5(ux5 ux5Var, Bundle bundle, boolean z, long j) {
        super(bundle);
        this.me = ux5Var;
        this.ke = z;
        this.le = j;
        this.je = false;
    }

    public final void ce(long j, jlb jlbVar) {
        if (pm.G1(getParentActivity())) {
            xqe.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, jlbVar.admin_rights != null, jlbVar.creator, this.me.K0);
        }
    }

    @Override // ku1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.je || !this.ke) {
            return;
        }
        this.je = true;
        rd7 messagesController = getMessagesController();
        long j = this.le;
        jlb O0 = messagesController.O0(Long.valueOf(j));
        if (lc2.h(O0)) {
            w31 K = d41.b0(this).K(R.raw.contact_check, md6.M0(2131748713, null), md6.M0(2131748712, null), new ge2(this, j, O0, (byte) 27));
            K.s = false;
            K.k(true);
        } else {
            w31 Q = d41.b0(this).Q(R.raw.contact_check, 36, md6.M0(2131748713, null));
            Q.s = false;
            Q.k(true);
        }
    }
}
