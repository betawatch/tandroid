// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class n05 extends m05 {
    public final /* synthetic */ o05 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n05(o05 o05Var, cyb cybVar) {
        super(cybVar);
        this.r = o05Var;
    }

    @Override // m05
    public final void E() {
        o05 o05Var = this.r;
        String str = o05Var.R1;
        new m41(o05Var.c, o05Var.H0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && o05Var.O1.to_id == -1) ? ki6.M0(2131753321, null) : ki6.M0(2131753320, null)).k(true);
    }

    @Override // m05
    public final void F(TLObject tLObject) {
        o05 o05Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = o05Var.O1;
        e eVar = o05Var.n1;
        o05Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(gw1.da(-((TLRPC.Chat) tLObject).id));
            return;
        }
        if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(gw1.da(((TLRPC.User) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -si3.n(tL_payments_checkedGiftCode.from_id));
        bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
        eVar.presentFragment(new gw1(bundle));
    }
}
