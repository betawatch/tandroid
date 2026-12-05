// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kz4 extends jz4 {
    public final /* synthetic */ lz4 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz4(lz4 lz4Var, hvb hvbVar) {
        super(hvbVar);
        this.r = lz4Var;
    }

    @Override // jz4
    public final void E() {
        lz4 lz4Var = this.r;
        String str = lz4Var.R1;
        new c41(lz4Var.c, lz4Var.H0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && lz4Var.O1.to_id == -1) ? ag6.M0(2131753319, null) : ag6.M0(2131753318, null)).k(true);
    }

    @Override // jz4
    public final void F(TLObject tLObject) {
        lz4 lz4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = lz4Var.O1;
        e eVar = lz4Var.n1;
        lz4Var.dismiss();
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
