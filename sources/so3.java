// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class so3 extends pja {
    public final /* synthetic */ gja[] i2;
    public final /* synthetic */ zp3 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so3(zp3 zp3Var, zp3 zp3Var2, Activity activity, Integer num, krd krdVar, gja[] gjaVarArr) {
        super(zp3Var2, activity, true, num, 0, krdVar);
        this.j2 = zp3Var;
        this.i2 = gjaVarArr;
    }

    @Override // pja
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.j2).currentAccount;
        return sgb.v(i, false).k(tL_starGiftUnique.id) == null || kq7.g1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // pja
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        int i3;
        krd krdVar;
        TLRPC.EmojiStatus emojiStatus;
        gja[] gjaVarArr = this.i2;
        zp3 zp3Var = this.j2;
        if (l == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) zp3Var).currentAccount;
            TL_stars.SavedStarGift k = sgb.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && kq7.g1().getInt("statusgiftpage", 0) < 2) {
                kq7.g1().edit().putInt("statusgiftpage", kq7.g1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) zp3Var).currentAccount;
                i3 = ((e) zp3Var).currentAccount;
                long e = mfe.h(i3).e();
                krdVar = ((e) zp3Var).resourceProvider;
                geb gebVar = new geb(context, i2, e, krdVar, null);
                gebVar.n2(k, null);
                gebVar.t2();
                gebVar.show();
                gja gjaVar = gjaVarArr[0];
                if (gjaVar != null) {
                    zp3Var.Q0 = null;
                    gjaVar.dismiss();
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
        zp3Var.getMessagesController().C5(emojiStatus, tL_starGiftUnique);
        if (l != null) {
            yo yoVar = zp3Var.J3;
            jm9 jm9Var = new jm9();
            long longValue = l.longValue();
            jm9Var.g = longValue;
            jm9Var.h = longValue;
            yoVar.a(jm9Var);
        }
        gja gjaVar2 = gjaVarArr[0];
        if (gjaVar2 != null) {
            zp3Var.Q0 = null;
            gjaVar2.dismiss();
        }
    }
}
