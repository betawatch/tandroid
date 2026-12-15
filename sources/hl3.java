// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hl3 extends maa {
    public final /* synthetic */ baa[] f2;
    public final /* synthetic */ om3 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl3(om3 om3Var, om3 om3Var2, Activity activity, Integer num, yxb yxbVar, baa[] baaVarArr) {
        super(om3Var2, activity, true, num, 0, yxbVar);
        this.g2 = om3Var;
        this.f2 = baaVarArr;
    }

    @Override // maa
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return d7b.v(i, false).k(tL_starGiftUnique.id) == null || lj7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // maa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        int i3;
        yxb yxbVar;
        TLRPC.EmojiStatus emojiStatus;
        baa[] baaVarArr = this.f2;
        om3 om3Var = this.g2;
        if (l == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) om3Var).currentAccount;
            TL_stars.SavedStarGift k = d7b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && lj7.e1().getInt("statusgiftpage", 0) < 2) {
                lj7.e1().edit().putInt("statusgiftpage", lj7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) om3Var).currentAccount;
                i3 = ((e) om3Var).currentAccount;
                long e = dlc.h(i3).e();
                yxbVar = ((e) om3Var).resourceProvider;
                s4b s4bVar = new s4b(context, i2, e, yxbVar, null);
                s4bVar.j2(k, null);
                s4bVar.p2();
                s4bVar.show();
                baa baaVar = baaVarArr[0];
                if (baaVar != null) {
                    om3Var.N0 = null;
                    baaVar.dismiss();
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
            xd9 xd9Var = new xd9();
            long longValue = l.longValue();
            xd9Var.g = longValue;
            xd9Var.h = longValue;
            ynVar.a(xd9Var);
        }
        baa baaVar2 = baaVarArr[0];
        if (baaVar2 != null) {
            om3Var.N0 = null;
            baaVar2.dismiss();
        }
    }
}
