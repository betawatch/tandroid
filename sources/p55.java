// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p55 extends o55 {
    public final /* synthetic */ q55 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p55(q55 q55Var, krd krdVar) {
        super(krdVar);
        this.r = q55Var;
    }

    @Override // o55
    public final void E() {
        q55 q55Var = this.r;
        String str = q55Var.U1;
        new x51(q55Var.c, q55Var.K0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && q55Var.R1.to_id == -1) ? qo6.M0(2131753289, null) : qo6.M0(2131753288, null)).k(true);
    }

    @Override // o55
    public final void F(TLObject tLObject) {
        q55 q55Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = q55Var.R1;
        e eVar = q55Var.q1;
        q55Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(rx1.ra(-((TLRPC.Chat) tLObject).id));
            return;
        }
        if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(rx1.ra(((TLRPC.User) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -dm3.n(tL_payments_checkedGiftCode.from_id));
        bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
        eVar.presentFragment(new rx1(bundle));
    }
}
