// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class az4 extends zy4 {
    public final /* synthetic */ bz4 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az4(bz4 bz4Var, rtb rtbVar) {
        super(rtbVar);
        this.r = bz4Var;
    }

    @Override // zy4
    public final void E() {
        bz4 bz4Var = this.r;
        String str = bz4Var.R1;
        new b41(bz4Var.c, bz4Var.H0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && bz4Var.O1.to_id == -1) ? of6.M0(2131753319, null) : of6.M0(2131753318, null)).k(true);
    }

    @Override // zy4
    public final void F(TLObject tLObject) {
        bz4 bz4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = bz4Var.O1;
        e eVar = bz4Var.n1;
        bz4Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(bw1.ga(-((TLRPC.Chat) tLObject).id));
            return;
        }
        if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(bw1.ga(((TLRPC.User) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -uh3.n(tL_payments_checkedGiftCode.from_id));
        bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
        eVar.presentFragment(new bw1(bundle));
    }
}
