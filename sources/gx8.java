// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gx8 extends g8a {
    public final /* synthetic */ w7a[] f2;
    public final /* synthetic */ ProfileActivity g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, hvb hvbVar, int i2, w7a[] w7aVarArr) {
        super(profileActivity2, activity, true, num, i, true, hvbVar, i2);
        this.g2 = profileActivity;
        this.f2 = w7aVarArr;
    }

    @Override // g8a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return o4b.v(i, false).k(tL_starGiftUnique.id) == null || kh7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // g8a
    public final long getDialogId() {
        return this.g2.a();
    }

    @Override // g8a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        w7a[] w7aVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = o4b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && kh7.e1().getInt("statusgiftpage", 0) < 2) {
                kh7.e1().edit().putInt("statusgiftpage", kh7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                d2b d2bVar = new d2b(context, i2, nic.h(i3).e(), profileActivity.A0, null);
                d2bVar.i2(k, null);
                d2bVar.n2();
                d2bVar.show();
                w7a w7aVar = w7aVarArr[0];
                if (w7aVar != null) {
                    profileActivity.T5 = null;
                    w7aVar.dismiss();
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
        profileActivity.F = tL_starGiftUnique != null ? Long.valueOf(tL_starGiftUnique.id) : null;
        kh7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.F2;
        messagesController.v5(chat == null ? 0L : -chat.id, emojiStatus, tL_starGiftUnique);
        cm cmVar = profileActivity.G;
        if (cmVar != null) {
            if (l != null) {
                cmVar.j(l.longValue(), true);
            } else if (profileActivity.F2 == null) {
                cmVar.g(profileActivity.i2(), true);
            } else {
                cmVar.g(null, true);
            }
            profileActivity.G.m(tL_starGiftUnique != null, true);
        }
        if (l != null) {
            mn mnVar = profileActivity.e0;
            nb9 nb9Var = new nb9();
            long longValue = l.longValue();
            nb9Var.g = longValue;
            nb9Var.h = longValue;
            mnVar.a(nb9Var);
        }
        profileActivity.M3();
        profileActivity.O3();
        w7a w7aVar2 = w7aVarArr[0];
        if (w7aVar2 != null) {
            profileActivity.T5 = null;
            w7aVar2.dismiss();
        }
    }
}
