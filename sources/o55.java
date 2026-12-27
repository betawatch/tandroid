// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class o55 extends n55 {
    public final /* synthetic */ p55 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o55(p55 p55Var, bqd bqdVar) {
        super(bqdVar);
        this.r = p55Var;
    }

    @Override // n55
    public final void E() {
        p55 p55Var = this.r;
        String str = p55Var.U1;
        new w51(p55Var.c, p55Var.K0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && p55Var.R1.to_id == -1) ? oo6.M0(2131753289, null) : oo6.M0(2131753288, null)).k(true);
    }

    @Override // n55
    public final void F(TLObject tLObject) {
        p55 p55Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = p55Var.R1;
        e eVar = p55Var.q1;
        p55Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(qx1.ra(-((TLRPC.Chat) tLObject).id));
            return;
        }
        if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(qx1.ra(((TLRPC.User) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -cm3.n(tL_payments_checkedGiftCode.from_id));
        bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
        eVar.presentFragment(new qx1(bundle));
    }
}
