// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kx4 extends jx4 {
    public final /* synthetic */ lx4 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kx4(lx4 lx4Var, trb trbVar) {
        super(trbVar);
        this.r = lx4Var;
    }

    @Override // jx4
    public final void E() {
        lx4 lx4Var = this.r;
        String str = lx4Var.V1;
        new e31(lx4Var.c, lx4Var.J0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && lx4Var.S1.to_id == -1) ? xd6.M0(2131753319, null) : xd6.M0(2131753318, null)).k(true);
    }

    @Override // jx4
    public final void F(TLObject tLObject) {
        lx4 lx4Var = this.r;
        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = lx4Var.S1;
        e eVar = lx4Var.r1;
        lx4Var.dismiss();
        if (tLObject instanceof TLRPC.Chat) {
            eVar.presentFragment(cv1.fa(-((TLRPC.Chat) tLObject).id));
            return;
        }
        if (tLObject instanceof TLRPC.User) {
            eVar.presentFragment(cv1.fa(((TLRPC.User) tLObject).id));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -ig3.n(tL_payments_checkedGiftCode.from_id));
        bundle.putInt("message_id", tL_payments_checkedGiftCode.giveaway_msg_id);
        eVar.presentFragment(new cv1(bundle));
    }
}
