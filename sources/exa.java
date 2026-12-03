// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class exa implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;

    public /* synthetic */ exa(q0b q0bVar, byte b) {
        this.a = b;
        this.b = q0bVar;
    }

    @Override // qic
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                q0bVar.dismiss();
                break;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    q0bVar.M0 = true;
                }
                q0bVar.dismiss();
                break;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview != null) {
                    q0bVar.i3 = stargiftupgradepreview.sample_attributes;
                    q0bVar.j3 = stargiftupgradepreview.prices;
                    q0bVar.k3 = stargiftupgradepreview.next_prices;
                    q0bVar.Z1();
                    break;
                } else {
                    q0bVar.getClass();
                    break;
                }
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                q0bVar.E2 = false;
                q0bVar.F2 = true;
                if (savedStarGift != null) {
                    q0bVar.g3 = Boolean.valueOf(savedStarGift.unsaved);
                    u87 u87Var = q0bVar.y2;
                    if (u87Var != null && (message = u87Var.k) != null) {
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
                        q0bVar.g2(u87Var, null);
                        break;
                    }
                }
                break;
        }
    }
}
