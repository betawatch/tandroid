// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tk3 extends e9a {
    public final /* synthetic */ u8a[] f2;
    public final /* synthetic */ am3 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk3(am3 am3Var, am3 am3Var2, Activity activity, Integer num, ewb ewbVar, u8a[] u8aVarArr) {
        super(am3Var2, activity, true, num, 0, ewbVar);
        this.g2 = am3Var;
        this.f2 = u8aVarArr;
    }

    @Override // e9a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return o5b.v(i, false).k(tL_starGiftUnique.id) == null || li7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // e9a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        int i3;
        ewb ewbVar;
        TLRPC.EmojiStatus emojiStatus;
        u8a[] u8aVarArr = this.f2;
        am3 am3Var = this.g2;
        if (l == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) am3Var).currentAccount;
            TL_stars.SavedStarGift k = o5b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && li7.e1().getInt("statusgiftpage", 0) < 2) {
                li7.e1().edit().putInt("statusgiftpage", li7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) am3Var).currentAccount;
                i3 = ((e) am3Var).currentAccount;
                long e = djc.h(i3).e();
                ewbVar = ((e) am3Var).resourceProvider;
                d3b d3bVar = new d3b(context, i2, e, ewbVar, null);
                d3bVar.k2(k, null);
                d3bVar.q2();
                d3bVar.show();
                u8a u8aVar = u8aVarArr[0];
                if (u8aVar != null) {
                    am3Var.N0 = null;
                    u8aVar.dismiss();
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
        am3Var.getMessagesController().w5(emojiStatus, tL_starGiftUnique);
        if (l != null) {
            xn xnVar = am3Var.G3;
            sc9 sc9Var = new sc9();
            long longValue = l.longValue();
            sc9Var.g = longValue;
            sc9Var.h = longValue;
            xnVar.a(sc9Var);
        }
        u8a u8aVar2 = u8aVarArr[0];
        if (u8aVar2 != null) {
            am3Var.N0 = null;
            u8aVar2.dismiss();
        }
    }
}
