// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hua implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sxa b;

    public /* synthetic */ hua(sxa sxaVar, byte b) {
        this.a = b;
        this.b = sxaVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                sxaVar.dismiss();
                break;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    sxaVar.O0 = true;
                }
                sxaVar.dismiss();
                break;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview != null) {
                    sxaVar.m3 = stargiftupgradepreview.sample_attributes;
                    sxaVar.n3 = stargiftupgradepreview.prices;
                    sxaVar.o3 = stargiftupgradepreview.next_prices;
                    sxaVar.f2();
                    break;
                } else {
                    sxaVar.getClass();
                    break;
                }
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                sxaVar.I2 = false;
                sxaVar.J2 = true;
                if (savedStarGift != null) {
                    sxaVar.k3 = Boolean.valueOf(savedStarGift.unsaved);
                    s67 s67Var = sxaVar.C2;
                    if (s67Var != null && (message = s67Var.k) != null) {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                            boolean z = tL_messageActionStarGiftUnique.saved;
                            boolean z2 = !savedStarGift.unsaved;
                            if (z != z2) {
                                tL_messageActionStarGiftUnique.saved = z2;
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                            boolean z3 = tL_messageActionStarGift.saved;
                            boolean z4 = !savedStarGift.unsaved;
                            if (z3 != z4) {
                                tL_messageActionStarGift.saved = z4;
                            }
                        }
                        sxaVar.m2(s67Var, null);
                        break;
                    }
                }
                break;
        }
    }
}
