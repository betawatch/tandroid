// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gl3 extends jaa {
    public final /* synthetic */ y9a[] f2;
    public final /* synthetic */ nm3 g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl3(nm3 nm3Var, nm3 nm3Var2, Activity activity, Integer num, rxb rxbVar, y9a[] y9aVarArr) {
        super(nm3Var2, activity, true, num, 0, rxbVar);
        this.g2 = nm3Var;
        this.f2 = y9aVarArr;
    }

    @Override // jaa
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return a7b.v(i, false).k(tL_starGiftUnique.id) == null || ij7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // jaa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        int i3;
        rxb rxbVar;
        TLRPC.EmojiStatus emojiStatus;
        y9a[] y9aVarArr = this.f2;
        nm3 nm3Var = this.g2;
        if (l == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) nm3Var).currentAccount;
            TL_stars.SavedStarGift k = a7b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && ij7.e1().getInt("statusgiftpage", 0) < 2) {
                ij7.e1().edit().putInt("statusgiftpage", ij7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) nm3Var).currentAccount;
                i3 = ((e) nm3Var).currentAccount;
                long e = wkc.h(i3).e();
                rxbVar = ((e) nm3Var).resourceProvider;
                p4b p4bVar = new p4b(context, i2, e, rxbVar, null);
                p4bVar.j2(k, null);
                p4bVar.p2();
                p4bVar.show();
                y9a y9aVar = y9aVarArr[0];
                if (y9aVar != null) {
                    nm3Var.N0 = null;
                    y9aVar.dismiss();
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
        nm3Var.getMessagesController().w5(emojiStatus, tL_starGiftUnique);
        if (l != null) {
            yn ynVar = nm3Var.G3;
            ud9 ud9Var = new ud9();
            long longValue = l.longValue();
            ud9Var.g = longValue;
            ud9Var.h = longValue;
            ynVar.a(ud9Var);
        }
        y9a y9aVar2 = y9aVarArr[0];
        if (y9aVar2 != null) {
            nm3Var.N0 = null;
            y9aVar2.dismiss();
        }
    }
}
