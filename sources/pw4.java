// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pw4 extends ow4 {
    public final /* synthetic */ qw4 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw4(qw4 qw4Var, kqb kqbVar) {
        super(kqbVar);
        this.r = qw4Var;
    }

    @Override // ow4
    public final void E() {
        qw4 qw4Var = this.r;
        String str = qw4Var.V1;
        new e31(qw4Var.c, qw4Var.J0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && qw4Var.S1.to_id == -1) ? sc6.M0(2131753319, null) : sc6.M0(2131753318, null)).k(true);
    }

    @Override // ow4
    public final void F(TLObject tLObject) {
        qw4 qw4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = qw4Var.S1;
        e eVar = qw4Var.r1;
        qw4Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(cv1.ga(-((TLRPC.Chat) tLObject).id));
            return;
        }
        if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(cv1.ga(((TLRPC.User) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -fg3.n(tL_payments_checkedGiftCode.from_id));
        bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
        eVar.presentFragment(new cv1(bundle));
    }
}
