// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class k05 extends j05 {
    public final /* synthetic */ l05 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k05(l05 l05Var, yxb yxbVar) {
        super(yxbVar);
        this.r = l05Var;
    }

    @Override // j05
    public final void E() {
        l05 l05Var = this.r;
        String str = l05Var.R1;
        new m41(l05Var.c, l05Var.H0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && l05Var.O1.to_id == -1) ? hi6.M0(2131753321, null) : hi6.M0(2131753320, null)).k(true);
    }

    @Override // j05
    public final void F(TLObject tLObject) {
        l05 l05Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = l05Var.O1;
        e eVar = l05Var.n1;
        l05Var.dismiss();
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
