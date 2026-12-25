// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s55 extends r55 {
    public final /* synthetic */ t55 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s55(t55 t55Var, z6c z6cVar) {
        super(z6cVar);
        this.r = t55Var;
    }

    @Override // r55
    public final void E() {
        t55 t55Var = this.r;
        String str = t55Var.U1;
        new b61(t55Var.c, t55Var.K0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && t55Var.R1.to_id == -1) ? uo6.M0(2131753289, null) : uo6.M0(2131753288, null)).k(true);
    }

    @Override // r55
    public final void F(TLObject tLObject) {
        t55 t55Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = t55Var.R1;
        e eVar = t55Var.q1;
        t55Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(wx1.oa(-((TLRPC.Chat) tLObject).id));
            return;
        }
        if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(wx1.oa(((TLRPC.User) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -im3.n(tL_payments_checkedGiftCode.from_id));
        bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
        eVar.presentFragment(new wx1(bundle));
    }
}
