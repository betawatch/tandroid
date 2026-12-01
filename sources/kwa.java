// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kwa implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wza b;

    public /* synthetic */ kwa(wza wzaVar, byte b) {
        this.a = b;
        this.b = wzaVar;
    }

    @Override // shc
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                wzaVar.dismiss();
                break;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    wzaVar.M0 = true;
                }
                wzaVar.dismiss();
                break;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview != null) {
                    wzaVar.i3 = stargiftupgradepreview.sample_attributes;
                    wzaVar.j3 = stargiftupgradepreview.prices;
                    wzaVar.k3 = stargiftupgradepreview.next_prices;
                    wzaVar.Z1();
                    break;
                } else {
                    wzaVar.getClass();
                    break;
                }
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                wzaVar.E2 = false;
                wzaVar.F2 = true;
                if (savedStarGift != null) {
                    wzaVar.g3 = Boolean.valueOf(savedStarGift.unsaved);
                    a87 a87Var = wzaVar.y2;
                    if (a87Var != null && (message = a87Var.k) != null) {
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
                        wzaVar.g2(a87Var, null);
                        break;
                    }
                }
                break;
        }
    }
}
