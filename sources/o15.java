// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class o15 extends n15 {
    public final /* synthetic */ p15 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o15(p15 p15Var, wie wieVar) {
        super(wieVar);
        this.r = p15Var;
    }

    @Override // n15
    public final void E() {
        p15 p15Var = this.r;
        String str = p15Var.U1;
        new u41(p15Var.c, p15Var.K0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && p15Var.R1.to_id == -1) ? ki6.M0(2131753289, null) : ki6.M0(2131753288, null)).k(true);
    }

    @Override // n15
    public final void F(TLObject tLObject) {
        p15 p15Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = p15Var.R1;
        e eVar = p15Var.q1;
        p15Var.dismiss();
        if (tLObject instanceof tub) {
            eVar.presentFragment(yv1.ra(-((tub) tLObject).id));
            return;
        }
        if (tLObject instanceof qzc) {
            eVar.presentFragment(yv1.ra(((qzc) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -fj3.n(tL_payments_checkedGiftCode.from_id));
        bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
        eVar.presentFragment(new yv1(bundle));
    }
}
