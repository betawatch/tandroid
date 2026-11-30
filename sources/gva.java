// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gva implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sya b;

    public /* synthetic */ gva(sya syaVar, byte b) {
        this.a = b;
        this.b = syaVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                syaVar.dismiss();
                break;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    syaVar.O0 = true;
                }
                syaVar.dismiss();
                break;
            case 2:
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) obj;
                if (stargiftupgradepreview != null) {
                    syaVar.m3 = stargiftupgradepreview.sample_attributes;
                    syaVar.n3 = stargiftupgradepreview.prices;
                    syaVar.o3 = stargiftupgradepreview.next_prices;
                    syaVar.f2();
                    break;
                } else {
                    syaVar.getClass();
                    break;
                }
            default:
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                syaVar.I2 = false;
                syaVar.J2 = true;
                if (savedStarGift != null) {
                    syaVar.k3 = Boolean.valueOf(savedStarGift.unsaved);
                    a77 a77Var = syaVar.C2;
                    if (a77Var != null && (message = a77Var.k) != null) {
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
                        syaVar.m2(a77Var, null);
                        break;
                    }
                }
                break;
        }
    }
}
