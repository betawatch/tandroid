// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class gy4 extends fy4 {
    public final /* synthetic */ hy4 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy4(hy4 hy4Var, atb atbVar) {
        super(atbVar);
        this.r = hy4Var;
    }

    @Override // fy4
    public final void E() {
        hy4 hy4Var = this.r;
        String str = hy4Var.R1;
        new p31(hy4Var.c, hy4Var.H0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && hy4Var.O1.to_id == -1) ? ue6.M0(2131753319, null) : ue6.M0(2131753318, null)).k(true);
    }

    @Override // fy4
    public final void F(TLObject tLObject) {
        hy4 hy4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = hy4Var.O1;
        e eVar = hy4Var.n1;
        hy4Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(ov1.ga(-((TLRPC.Chat) tLObject).id));
            return;
        }
        if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(ov1.ga(((TLRPC.User) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -bh3.n(tL_payments_checkedGiftCode.from_id));
        bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
        eVar.presentFragment(new ov1(bundle));
    }
}
