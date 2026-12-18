// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o45 extends n45 {
    public final /* synthetic */ p45 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o45(p45 p45Var, f6c f6cVar) {
        super(f6cVar);
        this.r = p45Var;
    }

    @Override // n45
    public final void E() {
        p45 p45Var = this.r;
        String str = p45Var.U1;
        new d51(p45Var.c, p45Var.K0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && p45Var.R1.to_id == -1) ? on6.M0(2131753321, null) : on6.M0(2131753320, null)).k(true);
    }

    @Override // n45
    public final void F(TLObject tLObject) {
        p45 p45Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = p45Var.R1;
        e eVar = p45Var.q1;
        p45Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(zw1.ka(-((TLRPC.Chat) tLObject).id));
            return;
        }
        if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(zw1.ka(((TLRPC.User) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -gl3.n(tL_payments_checkedGiftCode.from_id));
        bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
        eVar.presentFragment(new zw1(bundle));
    }
}
