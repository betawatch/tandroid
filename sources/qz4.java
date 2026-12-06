// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qz4 extends pz4 {
    public final /* synthetic */ rz4 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz4(rz4 rz4Var, nvb nvbVar) {
        super(nvbVar);
        this.r = rz4Var;
    }

    @Override // pz4
    public final void E() {
        rz4 rz4Var = this.r;
        String str = rz4Var.R1;
        new h41(rz4Var.c, rz4Var.H0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && rz4Var.O1.to_id == -1) ? fg6.M0(2131753320, null) : fg6.M0(2131753319, null)).k(true);
    }

    @Override // pz4
    public final void F(TLObject tLObject) {
        rz4 rz4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = rz4Var.O1;
        e eVar = rz4Var.n1;
        rz4Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(gw1.ga(-((TLRPC.Chat) tLObject).id));
            return;
        }
        if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(gw1.ga(((TLRPC.User) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -ai3.n(tL_payments_checkedGiftCode.from_id));
        bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
        eVar.presentFragment(new gw1(bundle));
    }
}
