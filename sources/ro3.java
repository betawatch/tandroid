// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ro3 extends pia {
    public final /* synthetic */ gia[] i2;
    public final /* synthetic */ yp3 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ro3(yp3 yp3Var, yp3 yp3Var2, Activity activity, Integer num, bqd bqdVar, gia[] giaVarArr) {
        super(yp3Var2, activity, true, num, 0, bqdVar);
        this.j2 = yp3Var;
        this.i2 = giaVarArr;
    }

    @Override // pia
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.j2).currentAccount;
        return tfb.v(i, false).k(tL_starGiftUnique.id) == null || wp7.g1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // pia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        int i3;
        bqd bqdVar;
        TLRPC.EmojiStatus emojiStatus;
        gia[] giaVarArr = this.i2;
        yp3 yp3Var = this.j2;
        if (l == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) yp3Var).currentAccount;
            TL_stars.SavedStarGift k = tfb.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && wp7.g1().getInt("statusgiftpage", 0) < 2) {
                wp7.g1().edit().putInt("statusgiftpage", wp7.g1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) yp3Var).currentAccount;
                i3 = ((e) yp3Var).currentAccount;
                long e = aee.h(i3).e();
                bqdVar = ((e) yp3Var).resourceProvider;
                hdb hdbVar = new hdb(context, i2, e, bqdVar, null);
                hdbVar.n2(k, null);
                hdbVar.t2();
                hdbVar.show();
                gia giaVar = giaVarArr[0];
                if (giaVar != null) {
                    yp3Var.Q0 = null;
                    giaVar.dismiss();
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
        yp3Var.getMessagesController().C5(emojiStatus, tL_starGiftUnique);
        if (l != null) {
            yo yoVar = yp3Var.J3;
            kl9 kl9Var = new kl9();
            long longValue = l.longValue();
            kl9Var.g = longValue;
            kl9Var.h = longValue;
            yoVar.a(kl9Var);
        }
        gia giaVar2 = giaVarArr[0];
        if (giaVar2 != null) {
            yp3Var.Q0 = null;
            giaVar2.dismiss();
        }
    }
}
