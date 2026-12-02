// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lwa implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xza b;

    public /* synthetic */ lwa(xza xzaVar, byte b) {
        this.a = b;
        this.b = xzaVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                xzaVar.dismiss();
                break;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    xzaVar.M0 = true;
                }
                xzaVar.dismiss();
                break;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview != null) {
                    xzaVar.i3 = stargiftupgradepreview.sample_attributes;
                    xzaVar.j3 = stargiftupgradepreview.prices;
                    xzaVar.k3 = stargiftupgradepreview.next_prices;
                    xzaVar.Z1();
                    break;
                } else {
                    xzaVar.getClass();
                    break;
                }
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                xzaVar.E2 = false;
                xzaVar.F2 = true;
                if (savedStarGift != null) {
                    xzaVar.g3 = Boolean.valueOf(savedStarGift.unsaved);
                    z77 z77Var = xzaVar.y2;
                    if (z77Var != null && (message = z77Var.k) != null) {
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
                        xzaVar.g2(z77Var, null);
                        break;
                    }
                }
                break;
        }
    }
}
