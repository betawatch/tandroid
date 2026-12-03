// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class kk3 extends y6a {
    public final /* synthetic */ o6a[] f2;
    public final /* synthetic */ rl3 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk3(rl3 rl3Var, rl3 rl3Var2, Activity activity, Integer num, stb stbVar, o6a[] o6aVarArr) {
        super(rl3Var2, activity, true, num, 0, stbVar);
        this.g2 = rl3Var;
        this.f2 = o6aVarArr;
    }

    @Override // y6a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return c3b.v(i, false).k(tL_starGiftUnique.id) == null || zg7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // y6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        int i3;
        stb stbVar;
        TLRPC.EmojiStatus emojiStatus;
        o6a[] o6aVarArr = this.f2;
        rl3 rl3Var = this.g2;
        if (l == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) rl3Var).currentAccount;
            TL_stars.SavedStarGift k = c3b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && zg7.e1().getInt("statusgiftpage", 0) < 2) {
                zg7.e1().edit().putInt("statusgiftpage", zg7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) rl3Var).currentAccount;
                i3 = ((e) rl3Var).currentAccount;
                long e = ygc.h(i3).e();
                stbVar = ((e) rl3Var).resourceProvider;
                q0b q0bVar = new q0b(context, i2, e, stbVar, null);
                q0bVar.i2(k, null);
                q0bVar.n2();
                q0bVar.show();
                o6a o6aVar = o6aVarArr[0];
                if (o6aVar != null) {
                    rl3Var.N0 = null;
                    o6aVar.dismiss();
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
            fa9 fa9Var = new fa9();
            long longValue = l.longValue();
            fa9Var.g = longValue;
            fa9Var.h = longValue;
            lnVar.a(fa9Var);
        }
        o6a o6aVar2 = o6aVarArr[0];
        if (o6aVar2 != null) {
            rl3Var.N0 = null;
            o6aVar2.dismiss();
        }
    }
}
