// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hy4 extends gy4 {
    public final /* synthetic */ iy4 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hy4(iy4 iy4Var, ysb ysbVar) {
        super(ysbVar);
        this.r = iy4Var;
    }

    @Override // gy4
    public final void E() {
        iy4 iy4Var = this.r;
        String str = iy4Var.R1;
        new p31(iy4Var.c, iy4Var.H0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && iy4Var.O1.to_id == -1) ? ve6.M0(2131753319, null) : ve6.M0(2131753318, null)).k(true);
    }

    @Override // gy4
    public final void F(TLObject tLObject) {
        iy4 iy4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = iy4Var.O1;
        e eVar = iy4Var.n1;
        iy4Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(ov1.fa(-((TLRPC.Chat) tLObject).id));
            return;
        }
        if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(ov1.fa(((TLRPC.User) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -bh3.n(tL_payments_checkedGiftCode.from_id));
        bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
        eVar.presentFragment(new ov1(bundle));
    }
}
