// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class un3 extends iia {
    public final /* synthetic */ zha[] i2;
    public final /* synthetic */ bp3 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un3(bp3 bp3Var, bp3 bp3Var2, Activity activity, Integer num, f6c f6cVar, zha[] zhaVarArr) {
        super(bp3Var2, activity, true, num, 0, f6cVar);
        this.j2 = bp3Var;
        this.i2 = zhaVarArr;
    }

    @Override // iia
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.j2).currentAccount;
        return afb.v(i, false).k(tL_starGiftUnique.id) == null || ep7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // iia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        int i3;
        f6c f6cVar;
        TLRPC.EmojiStatus emojiStatus;
        zha[] zhaVarArr = this.i2;
        bp3 bp3Var = this.j2;
        if (l == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
        } else if (tL_starGiftUnique != null) {
            i = ((e) bp3Var).currentAccount;
            TL_stars.SavedStarGift k = afb.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && ep7.e1().getInt("statusgiftpage", 0) < 2) {
                ep7.e1().edit().putInt("statusgiftpage", ep7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) bp3Var).currentAccount;
                i3 = ((e) bp3Var).currentAccount;
                long e = ztc.h(i3).e();
                f6cVar = ((e) bp3Var).resourceProvider;
                pcb pcbVar = new pcb(context, i2, e, f6cVar, null);
                pcbVar.k2(k, null);
                pcbVar.q2();
                pcbVar.show();
                zha zhaVar = zhaVarArr[0];
                if (zhaVar != null) {
                    bp3Var.Q0 = null;
                    zhaVar.dismiss();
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
        bp3Var.getMessagesController().w5(emojiStatus, tL_starGiftUnique);
        if (l != null) {
            zn znVar = bp3Var.J3;
            vk9 vk9Var = new vk9();
            long longValue = l.longValue();
            vk9Var.g = longValue;
            vk9Var.h = longValue;
            znVar.a(vk9Var);
        }
        zha zhaVar2 = zhaVarArr[0];
        if (zhaVar2 != null) {
            bp3Var.Q0 = null;
            zhaVar2.dismiss();
        }
    }
}
