// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kk3 extends x6a {
    public final /* synthetic */ n6a[] f2;
    public final /* synthetic */ rl3 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk3(rl3 rl3Var, rl3 rl3Var2, Activity activity, Integer num, rtb rtbVar, n6a[] n6aVarArr) {
        super(rl3Var2, activity, true, num, 0, rtbVar);
        this.g2 = rl3Var;
        this.f2 = n6aVarArr;
    }

    @Override // x6a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return b3b.v(i, false).k(tL_starGiftUnique.id) == null || yg7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // x6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        int i3;
        rtb rtbVar;
        TLRPC.EmojiStatus emojiStatus;
        n6a[] n6aVarArr = this.f2;
        rl3 rl3Var = this.g2;
        if (l == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) rl3Var).currentAccount;
            TL_stars.SavedStarGift k = b3b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && yg7.e1().getInt("statusgiftpage", 0) < 2) {
                yg7.e1().edit().putInt("statusgiftpage", yg7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) rl3Var).currentAccount;
                i3 = ((e) rl3Var).currentAccount;
                long e = xgc.h(i3).e();
                rtbVar = ((e) rl3Var).resourceProvider;
                p0b p0bVar = new p0b(context, i2, e, rtbVar, null);
                p0bVar.i2(k, null);
                p0bVar.n2();
                p0bVar.show();
                n6a n6aVar = n6aVarArr[0];
                if (n6aVar != null) {
                    rl3Var.N0 = null;
                    n6aVar.dismiss();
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
        rl3Var.getMessagesController().u5(emojiStatus, tL_starGiftUnique);
        if (l != null) {
            ln lnVar = rl3Var.G3;
            ea9 ea9Var = new ea9();
            long longValue = l.longValue();
            ea9Var.g = longValue;
            ea9Var.h = longValue;
            lnVar.a(ea9Var);
        }
        n6a n6aVar2 = n6aVarArr[0];
        if (n6aVar2 != null) {
            rl3Var.N0 = null;
            n6aVar2.dismiss();
        }
    }
}
