// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q9b implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;

    public /* synthetic */ q9b(hdb hdbVar, byte b) {
        this.a = b;
        this.b = hdbVar;
    }

    @Override // ege
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        hdb hdbVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                hdbVar.dismiss();
                break;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    hdbVar.P0 = true;
                }
                hdbVar.dismiss();
                break;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview != null) {
                    hdbVar.s3 = stargiftupgradepreview.sample_attributes;
                    hdbVar.t3 = stargiftupgradepreview.prices;
                    hdbVar.u3 = stargiftupgradepreview.next_prices;
                    hdbVar.e2();
                    break;
                } else {
                    hdbVar.getClass();
                    break;
                }
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                hdbVar.K2 = false;
                hdbVar.L2 = true;
                if (savedStarGift != null) {
                    hdbVar.q3 = Boolean.valueOf(savedStarGift.unsaved);
                    hh7 hh7Var = hdbVar.E2;
                    if (hh7Var != null && (message = hh7Var.k) != null) {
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
                        hdbVar.l2(hh7Var, null);
                        break;
                    }
                }
                break;
        }
    }
}
