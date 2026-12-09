// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uz4 extends tz4 {
    public final /* synthetic */ vz4 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz4(vz4 vz4Var, iwb iwbVar) {
        super(iwbVar);
        this.r = vz4Var;
    }

    @Override // tz4
    public final void E() {
        vz4 vz4Var = this.r;
        String str = vz4Var.R1;
        new m41(vz4Var.c, vz4Var.H0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && vz4Var.O1.to_id == -1) ? kh6.M0(2131753320, null) : kh6.M0(2131753319, null)).k(true);
    }

    @Override // tz4
    public final void F(TLObject tLObject) {
        vz4 vz4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = vz4Var.O1;
        e eVar = vz4Var.n1;
        vz4Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(kw1.ga(-((TLRPC.Chat) tLObject).id));
            return;
        }
        if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(kw1.ga(((TLRPC.User) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -gi3.n(tL_payments_checkedGiftCode.from_id));
        bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
        eVar.presentFragment(new kw1(bundle));
    }
}
