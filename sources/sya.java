// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sya implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d2b b;

    public /* synthetic */ sya(d2b d2bVar, byte b) {
        this.a = b;
        this.b = d2bVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                d2bVar.dismiss();
                break;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    d2bVar.M0 = true;
                }
                d2bVar.dismiss();
                break;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview != null) {
                    d2bVar.i3 = stargiftupgradepreview.sample_attributes;
                    d2bVar.j3 = stargiftupgradepreview.prices;
                    d2bVar.k3 = stargiftupgradepreview.next_prices;
                    d2bVar.Z1();
                    break;
                } else {
                    d2bVar.getClass();
                    break;
                }
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                d2bVar.E2 = false;
                d2bVar.F2 = true;
                if (savedStarGift != null) {
                    d2bVar.g3 = Boolean.valueOf(savedStarGift.unsaved);
                    e97 e97Var = d2bVar.y2;
                    if (e97Var != null && (message = e97Var.k) != null) {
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
                        d2bVar.g2(e97Var, null);
                        break;
                    }
                }
                break;
        }
    }
}
