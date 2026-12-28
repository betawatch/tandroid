// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ul3 extends v9a {
    public final /* synthetic */ m9a[] i2;
    public final /* synthetic */ zm3 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul3(zm3 zm3Var, zm3 zm3Var2, Activity activity, Integer num, wie wieVar, m9a[] m9aVarArr) {
        super(zm3Var2, activity, true, num, 0, wieVar);
        this.j2 = zm3Var;
        this.i2 = m9aVarArr;
    }

    @Override // v9a
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.j2).currentAccount;
        return o5b.v(i, false).k(tL_starGiftUnique.id) == null || gj7.g1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // v9a
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        int i3;
        wie wieVar;
        TLRPC.EmojiStatus emojiStatus;
        m9a[] m9aVarArr = this.i2;
        zm3 zm3Var = this.j2;
        if (l == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) zm3Var).currentAccount;
            dmc k = o5b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && gj7.g1().getInt("statusgiftpage", 0) < 2) {
                gj7.g1().edit().putInt("statusgiftpage", gj7.g1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) zm3Var).currentAccount;
                i3 = ((e) zm3Var).currentAccount;
                long e = b6f.h(i3).e();
                wieVar = ((e) zm3Var).resourceProvider;
                c3b c3bVar = new c3b(context, i2, e, wieVar, null);
                c3bVar.m2(k, null);
                c3bVar.t2();
                c3bVar.show();
                m9a m9aVar = m9aVarArr[0];
                if (m9aVar != null) {
                    zm3Var.Q0 = null;
                    m9aVar.dismiss();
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
        zm3Var.getMessagesController().C5(emojiStatus, tL_starGiftUnique);
        if (l != null) {
            lo loVar = zm3Var.J3;
            id9 id9Var = new id9();
            long longValue = l.longValue();
            id9Var.g = longValue;
            id9Var.h = longValue;
            loVar.a(id9Var);
        }
        m9a m9aVar2 = m9aVarArr[0];
        if (m9aVar2 != null) {
            zm3Var.Q0 = null;
            m9aVar2.dismiss();
        }
    }
}
