// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class i05 extends h05 {
    public final /* synthetic */ j05 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i05(j05 j05Var, rxb rxbVar) {
        super(rxbVar);
        this.r = j05Var;
    }

    @Override // h05
    public final void E() {
        j05 j05Var = this.r;
        String str = j05Var.R1;
        new m41(j05Var.c, j05Var.H0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && j05Var.O1.to_id == -1) ? fi6.M0(2131753321, null) : fi6.M0(2131753320, null)).k(true);
    }

    @Override // h05
    public final void F(TLObject tLObject) {
        j05 j05Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = j05Var.O1;
        e eVar = j05Var.n1;
        j05Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(gw1.da(-((TLRPC.Chat) tLObject).id));
            return;
        }
        if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(gw1.da(((TLRPC.User) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -ri3.n(tL_payments_checkedGiftCode.from_id));
        bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
        eVar.presentFragment(new gw1(bundle));
    }
}
