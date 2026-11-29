// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ft8 extends g4a {
    public final /* synthetic */ w3a[] f2;
    public final /* synthetic */ ProfileActivity g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, wqb wqbVar, int i2, w3a[] w3aVarArr) {
        super(profileActivity2, activity, true, num, i, true, wqbVar, i2);
        this.g2 = profileActivity;
        this.f2 = w3aVarArr;
    }

    @Override // g4a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return e0b.v(i, false).k(tL_starGiftUnique.id) == null || ye7.f1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // g4a
    public final long getDialogId() {
        return this.g2.a();
    }

    @Override // g4a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        w3a[] w3aVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = e0b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && ye7.f1().getInt("statusgiftpage", 0) < 2) {
                ye7.f1().edit().putInt("statusgiftpage", ye7.f1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                sxa sxaVar = new sxa(context, i2, aec.h(i3).e(), profileActivity.A0, null);
                sxaVar.o2(k, null);
                sxaVar.t2();
                sxaVar.show();
                w3a w3aVar = w3aVarArr[0];
                if (w3aVar != null) {
                    profileActivity.Y5 = null;
                    w3aVar.dismiss();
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
        ye7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.F2;
        messagesController.v5(chat == null ? 0L : -chat.id, emojiStatus, tL_starGiftUnique);
        um umVar = profileActivity.G;
        if (umVar != null) {
            if (l != null) {
                umVar.j(l.longValue(), true);
            } else if (profileActivity.F2 == null) {
                umVar.g(profileActivity.j2(), true);
            } else {
                umVar.g(null, true);
            }
            profileActivity.G.m(tL_starGiftUnique != null, true);
        }
        if (l != null) {
            zn znVar = profileActivity.e0;
            l79 l79Var = new l79();
            long longValue = l.longValue();
            l79Var.g = longValue;
            l79Var.h = longValue;
            znVar.a(l79Var);
        }
        profileActivity.P3();
        profileActivity.R3();
        w3a w3aVar2 = w3aVarArr[0];
        if (w3aVar2 != null) {
            profileActivity.Y5 = null;
            w3aVar2.dismiss();
        }
    }
}
