// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class t05 extends s05 {
    public final /* synthetic */ u05 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t05(u05 u05Var, k0c k0cVar) {
        super(k0cVar);
        this.r = u05Var;
    }

    @Override // s05
    public final void E() {
        u05 u05Var = this.r;
        String str = u05Var.R1;
        new j41(u05Var.c, u05Var.H0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && u05Var.O1.to_id == -1) ? wi6.M0(2131753321, null) : wi6.M0(2131753320, null)).k(true);
    }

    @Override // s05
    public final void F(TLObject tLObject) {
        u05 u05Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = u05Var.O1;
        e eVar = u05Var.n1;
        u05Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(zv1.fa(-((TLRPC.Chat) tLObject).id));
            return;
        }
        if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(zv1.fa(((TLRPC.User) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -qi3.n(tL_payments_checkedGiftCode.from_id));
        bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
        eVar.presentFragment(new zv1(bundle));
    }
}
