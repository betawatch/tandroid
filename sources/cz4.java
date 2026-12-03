// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class cz4 extends bz4 {
    public final /* synthetic */ dz4 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz4(dz4 dz4Var, stb stbVar) {
        super(stbVar);
        this.r = dz4Var;
    }

    @Override // bz4
    public final void E() {
        dz4 dz4Var = this.r;
        String str = dz4Var.R1;
        new c41(dz4Var.c, dz4Var.H0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && dz4Var.O1.to_id == -1) ? qf6.M0(2131753319, null) : qf6.M0(2131753318, null)).k(true);
    }

    @Override // bz4
    public final void F(TLObject tLObject) {
        dz4 dz4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = dz4Var.O1;
        e eVar = dz4Var.n1;
        dz4Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(cw1.ga(-((TLRPC.Chat) tLObject).id));
            return;
        }
        if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(cw1.ga(((TLRPC.User) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -vh3.n(tL_payments_checkedGiftCode.from_id));
        bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
        eVar.presentFragment(new cw1(bundle));
    }
}
