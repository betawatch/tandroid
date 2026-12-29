// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class p15 extends o15 {
    public final /* synthetic */ q15 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p15(q15 q15Var, ule uleVar) {
        super(uleVar);
        this.r = q15Var;
    }

    @Override // o15
    public final void E() {
        q15 q15Var = this.r;
        String str = q15Var.U1;
        new v41(q15Var.c, q15Var.K0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && q15Var.R1.to_id == -1) ? fj6.M0(2131753289, null) : fj6.M0(2131753288, null)).k(true);
    }

    @Override // o15
    public final void F(TLObject tLObject) {
        q15 q15Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = q15Var.R1;
        e eVar = q15Var.q1;
        q15Var.dismiss();
        if (tLObject instanceof bxb) {
            eVar.presentFragment(yv1.ra(-((bxb) tLObject).id));
            return;
        }
        if (tLObject instanceof k2d) {
            eVar.presentFragment(yv1.ra(((k2d) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -gj3.n(tL_payments_checkedGiftCode.from_id));
        bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
        eVar.presentFragment(new yv1(bundle));
    }
}
