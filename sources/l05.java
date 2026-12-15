// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class l05 extends k05 {
    public final /* synthetic */ m05 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l05(m05 m05Var, ayb aybVar) {
        super(aybVar);
        this.r = m05Var;
    }

    @Override // k05
    public final void E() {
        m05 m05Var = this.r;
        String str = m05Var.R1;
        new m41(m05Var.c, m05Var.H0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && m05Var.O1.to_id == -1) ? ii6.M0(2131753321, null) : ii6.M0(2131753320, null)).k(true);
    }

    @Override // k05
    public final void F(TLObject tLObject) {
        m05 m05Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = m05Var.O1;
        e eVar = m05Var.n1;
        m05Var.dismiss();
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
