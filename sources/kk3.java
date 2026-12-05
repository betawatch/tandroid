// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kk3 extends g8a {
    public final /* synthetic */ w7a[] f2;
    public final /* synthetic */ rl3 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk3(rl3 rl3Var, rl3 rl3Var2, Activity activity, Integer num, hvb hvbVar, w7a[] w7aVarArr) {
        super(rl3Var2, activity, true, num, 0, hvbVar);
        this.g2 = rl3Var;
        this.f2 = w7aVarArr;
    }

    @Override // g8a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return o4b.v(i, false).k(tL_starGiftUnique.id) == null || kh7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // g8a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        int i3;
        hvb hvbVar;
        TLRPC.EmojiStatus emojiStatus;
        w7a[] w7aVarArr = this.f2;
        rl3 rl3Var = this.g2;
        if (l == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) rl3Var).currentAccount;
            TL_stars.SavedStarGift k = o4b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && kh7.e1().getInt("statusgiftpage", 0) < 2) {
                kh7.e1().edit().putInt("statusgiftpage", kh7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) rl3Var).currentAccount;
                i3 = ((e) rl3Var).currentAccount;
                long e = nic.h(i3).e();
                hvbVar = ((e) rl3Var).resourceProvider;
                d2b d2bVar = new d2b(context, i2, e, hvbVar, null);
                d2bVar.i2(k, null);
                d2bVar.n2();
                d2bVar.show();
                w7a w7aVar = w7aVarArr[0];
                if (w7aVar != null) {
                    rl3Var.N0 = null;
                    w7aVar.dismiss();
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
        rl3Var.getMessagesController().w5(emojiStatus, tL_starGiftUnique);
        if (l != null) {
            mn mnVar = rl3Var.G3;
            nb9 nb9Var = new nb9();
            long longValue = l.longValue();
            nb9Var.g = longValue;
            nb9Var.h = longValue;
            mnVar.a(nb9Var);
        }
        w7a w7aVar2 = w7aVarArr[0];
        if (w7aVar2 != null) {
            rl3Var.N0 = null;
            w7aVar2.dismiss();
        }
    }
}
