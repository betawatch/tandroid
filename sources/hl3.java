// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hl3 extends paa {
    public final /* synthetic */ eaa[] f2;
    public final /* synthetic */ om3 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl3(om3 om3Var, om3 om3Var2, Activity activity, Integer num, cyb cybVar, eaa[] eaaVarArr) {
        super(om3Var2, activity, true, num, 0, cybVar);
        this.g2 = om3Var;
        this.f2 = eaaVarArr;
    }

    @Override // paa
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return g7b.v(i, false).k(tL_starGiftUnique.id) == null || oj7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // paa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        int i3;
        cyb cybVar;
        TLRPC.EmojiStatus emojiStatus;
        eaa[] eaaVarArr = this.f2;
        om3 om3Var = this.g2;
        if (l == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) om3Var).currentAccount;
            TL_stars.SavedStarGift k = g7b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && oj7.e1().getInt("statusgiftpage", 0) < 2) {
                oj7.e1().edit().putInt("statusgiftpage", oj7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) om3Var).currentAccount;
                i3 = ((e) om3Var).currentAccount;
                long e = ilc.h(i3).e();
                cybVar = ((e) om3Var).resourceProvider;
                v4b v4bVar = new v4b(context, i2, e, cybVar, null);
                v4bVar.j2(k, null);
                v4bVar.p2();
                v4bVar.show();
                eaa eaaVar = eaaVarArr[0];
                if (eaaVar != null) {
                    om3Var.N0 = null;
                    eaaVar.dismiss();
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
        om3Var.getMessagesController().w5(emojiStatus, tL_starGiftUnique);
        if (l != null) {
            yn ynVar = om3Var.G3;
            ae9 ae9Var = new ae9();
            long longValue = l.longValue();
            ae9Var.g = longValue;
            ae9Var.h = longValue;
            ynVar.a(ae9Var);
        }
        eaa eaaVar2 = eaaVarArr[0];
        if (eaaVar2 != null) {
            om3Var.N0 = null;
            eaaVar2.dismiss();
        }
    }
}
