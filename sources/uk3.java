// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uk3 extends m9a {
    public final /* synthetic */ c9a[] f2;
    public final /* synthetic */ bm3 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk3(bm3 bm3Var, bm3 bm3Var2, Activity activity, Integer num, iwb iwbVar, c9a[] c9aVarArr) {
        super(bm3Var2, activity, true, num, 0, iwbVar);
        this.g2 = bm3Var;
        this.f2 = c9aVarArr;
    }

    @Override // m9a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return s5b.v(i, false).k(tL_starGiftUnique.id) == null || xi7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // m9a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        int i3;
        iwb iwbVar;
        TLRPC.EmojiStatus emojiStatus;
        c9a[] c9aVarArr = this.f2;
        bm3 bm3Var = this.g2;
        if (l == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) bm3Var).currentAccount;
            TL_stars.SavedStarGift k = s5b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && xi7.e1().getInt("statusgiftpage", 0) < 2) {
                xi7.e1().edit().putInt("statusgiftpage", xi7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) bm3Var).currentAccount;
                i3 = ((e) bm3Var).currentAccount;
                long e = njc.h(i3).e();
                iwbVar = ((e) bm3Var).resourceProvider;
                h3b h3bVar = new h3b(context, i2, e, iwbVar, null);
                h3bVar.i2(k, null);
                h3bVar.o2();
                h3bVar.show();
                c9a c9aVar = c9aVarArr[0];
                if (c9aVar != null) {
                    bm3Var.N0 = null;
                    c9aVar.dismiss();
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
        bm3Var.getMessagesController().w5(emojiStatus, tL_starGiftUnique);
        if (l != null) {
            yn ynVar = bm3Var.G3;
            bd9 bd9Var = new bd9();
            long longValue = l.longValue();
            bd9Var.g = longValue;
            bd9Var.h = longValue;
            ynVar.a(bd9Var);
        }
        c9a c9aVar2 = c9aVarArr[0];
        if (c9aVar2 != null) {
            bm3Var.N0 = null;
            c9aVar2.dismiss();
        }
    }
}
