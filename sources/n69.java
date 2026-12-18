// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class n69 extends iia {
    public final /* synthetic */ zha[] i2;
    public final /* synthetic */ ProfileActivity j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n69(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, f6c f6cVar, int i2, zha[] zhaVarArr) {
        super(profileActivity2, activity, true, num, i, true, f6cVar, i2);
        this.j2 = profileActivity;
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
    public final long getDialogId() {
        return this.j2.a();
    }

    @Override // iia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        zha[] zhaVarArr = this.i2;
        ProfileActivity profileActivity = this.j2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = afb.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && ep7.e1().getInt("statusgiftpage", 0) < 2) {
                ep7.e1().edit().putInt("statusgiftpage", ep7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                pcb pcbVar = new pcb(context, i2, ztc.h(i3).e(), profileActivity.D0, null);
                pcbVar.k2(k, null);
                pcbVar.q2();
                pcbVar.show();
                zha zhaVar = zhaVarArr[0];
                if (zhaVar != null) {
                    profileActivity.n6 = null;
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
        } else if (l == null) {
            emojiStatus = new TLRPC.TL_emojiStatusEmpty();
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
        TLRPC.EmojiStatus emojiStatus2 = emojiStatus;
        profileActivity.I = tL_starGiftUnique != null ? Long.valueOf(tL_starGiftUnique.id) : null;
        ep7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.I2;
        messagesController.v5(chat == null ? 0L : -chat.id, emojiStatus2, tL_starGiftUnique, null);
        pm pmVar = profileActivity.J;
        if (pmVar != null) {
            if (l != null) {
                pmVar.j(l.longValue(), true);
            } else if (profileActivity.I2 == null) {
                pmVar.g(profileActivity.z2(), true);
            } else {
                pmVar.g(null, true);
            }
            profileActivity.J.m(tL_starGiftUnique != null, true);
        }
        if (l != null) {
            zn znVar = profileActivity.h0;
            vk9 vk9Var = new vk9();
            long longValue = l.longValue();
            vk9Var.g = longValue;
            vk9Var.h = longValue;
            znVar.a(vk9Var);
        }
        profileActivity.e4();
        profileActivity.g4();
        zha zhaVar2 = zhaVarArr[0];
        if (zhaVar2 != null) {
            profileActivity.n6 = null;
            zhaVar2.dismiss();
        }
    }
}
