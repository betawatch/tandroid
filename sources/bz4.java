// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class bz4 extends az4 {
    public final /* synthetic */ cz4 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bz4(cz4 cz4Var, stb stbVar) {
        super(stbVar);
        this.r = cz4Var;
    }

    @Override // az4
    public final void E() {
        cz4 cz4Var = this.r;
        String str = cz4Var.R1;
        new b41(cz4Var.c, cz4Var.H0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && cz4Var.O1.to_id == -1) ? pf6.M0(2131753319, null) : pf6.M0(2131753318, null)).k(true);
    }

    @Override // az4
    public final void F(TLObject tLObject) {
        cz4 cz4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = cz4Var.O1;
        e eVar = cz4Var.n1;
        cz4Var.dismiss();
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
