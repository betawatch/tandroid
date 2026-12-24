// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u55 extends t55 {
    public final /* synthetic */ v55 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u55(v55 v55Var, h8c h8cVar) {
        super(h8cVar);
        this.r = v55Var;
    }

    @Override // t55
    public final void E() {
        v55 v55Var = this.r;
        String str = v55Var.U1;
        new d61(v55Var.c, v55Var.K0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && v55Var.R1.to_id == -1) ? xo6.M0(2131753289, null) : xo6.M0(2131753288, null)).k(true);
    }

    @Override // t55
    public final void F(TLObject tLObject) {
        v55 v55Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = v55Var.R1;
        e eVar = v55Var.q1;
        v55Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(yx1.na(-((TLRPC.Chat) tLObject).id));
            return;
        }
        if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(yx1.na(((TLRPC.User) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -km3.n(tL_payments_checkedGiftCode.from_id));
        bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
        eVar.presentFragment(new yx1(bundle));
    }
}
