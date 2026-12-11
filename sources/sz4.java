// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sz4 extends rz4 {
    public final /* synthetic */ tz4 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz4(tz4 tz4Var, ewb ewbVar) {
        super(ewbVar);
        this.r = tz4Var;
    }

    @Override // rz4
    public final void E() {
        tz4 tz4Var = this.r;
        String str = tz4Var.R1;
        new m41(tz4Var.c, tz4Var.H0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && tz4Var.O1.to_id == -1) ? jh6.M0(2131753321, null) : jh6.M0(2131753320, null)).k(true);
    }

    @Override // rz4
    public final void F(TLObject tLObject) {
        tz4 tz4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = tz4Var.O1;
        e eVar = tz4Var.n1;
        tz4Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(hw1.ha(-((TLRPC.Chat) tLObject).id));
            return;
        }
        if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(hw1.ha(((TLRPC.User) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -fi3.n(tL_payments_checkedGiftCode.from_id));
        bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
        eVar.presentFragment(new hw1(bundle));
    }
}
