// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class gl3 extends jca {
    public final /* synthetic */ zba[] f2;
    public final /* synthetic */ om3 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl3(om3 om3Var, om3 om3Var2, Activity activity, Integer num, k0c k0cVar, zba[] zbaVarArr) {
        super(om3Var2, activity, true, num, 0, k0cVar);
        this.g2 = om3Var;
        this.f2 = zbaVarArr;
    }

    @Override // jca
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return a9b.v(i, false).k(tL_starGiftUnique.id) == null || pk7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // jca
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        int i3;
        k0c k0cVar;
        TLRPC.EmojiStatus emojiStatus;
        zba[] zbaVarArr = this.f2;
        om3 om3Var = this.g2;
        if (l == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) om3Var).currentAccount;
            TL_stars.SavedStarGift k = a9b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && pk7.e1().getInt("statusgiftpage", 0) < 2) {
                pk7.e1().edit().putInt("statusgiftpage", pk7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) om3Var).currentAccount;
                i3 = ((e) om3Var).currentAccount;
                long e = znc.h(i3).e();
                k0cVar = ((e) om3Var).resourceProvider;
                o6b o6bVar = new o6b(context, i2, e, k0cVar, null);
                o6bVar.n2(k, null);
                o6bVar.t2();
                o6bVar.show();
                zba zbaVar = zbaVarArr[0];
                if (zbaVar != null) {
                    om3Var.N0 = null;
                    zbaVar.dismiss();
                    return;
                }
                return;
            }
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = tL_starGiftUnique.id;
            emojiStatus = tL_inputEmojiStatusCollectible;
            if (num != null) {
                tL_inputEmojiStatusCollectible.flags |= 1;
                tL_inputEmojiStatusCollectible.until = num.intValue();
                emojiStatus = tL_inputEmojiStatusCollectible;
            }
        } else {
            TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
            tL_emojiStatus.document_id = l.longValue();
            emojiStatus = tL_emojiStatus;
            if (num != null) {
                tL_emojiStatus.flags |= 1;
                tL_emojiStatus.until = num.intValue();
                emojiStatus = tL_emojiStatus;
            }
        }
        om3Var.getMessagesController().y5(emojiStatus, tL_starGiftUnique);
        if (l != null) {
            yn ynVar = om3Var.G3;
            vf9 vf9Var = new vf9();
            long longValue = l.longValue();
            vf9Var.g = longValue;
            vf9Var.h = longValue;
            ynVar.a(vf9Var);
        }
        zba zbaVar2 = zbaVarArr[0];
        if (zbaVar2 != null) {
            om3Var.N0 = null;
            zbaVar2.dismiss();
        }
    }
}
