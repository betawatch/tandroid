// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class jv8 extends i6a {
    public final /* synthetic */ y5a[] f2;
    public final /* synthetic */ ProfileActivity g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, atb atbVar, int i2, y5a[] y5aVarArr) {
        super(profileActivity2, activity, true, num, i, true, atbVar, i2);
        this.g2 = profileActivity;
        this.f2 = y5aVarArr;
    }

    @Override // i6a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return j2b.v(i, false).k(tL_starGiftUnique.id) == null || fg7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // i6a
    public final long getDialogId() {
        return this.g2.a();
    }

    @Override // i6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        y5a[] y5aVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = j2b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && fg7.e1().getInt("statusgiftpage", 0) < 2) {
                fg7.e1().edit().putInt("statusgiftpage", fg7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                xza xzaVar = new xza(context, i2, dgc.h(i3).e(), profileActivity.A0, null);
                xzaVar.i2(k, null);
                xzaVar.n2();
                xzaVar.show();
                y5a y5aVar = y5aVarArr[0];
                if (y5aVar != null) {
                    profileActivity.T5 = null;
                    y5aVar.dismiss();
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
        fg7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.F2;
        messagesController.u5(chat == null ? 0L : -chat.id, emojiStatus, tL_starGiftUnique);
        tl tlVar = profileActivity.G;
        if (tlVar != null) {
            if (l != null) {
                tlVar.j(l.longValue(), true);
            } else if (profileActivity.F2 == null) {
                tlVar.g(profileActivity.i2(), true);
            } else {
                tlVar.g(null, true);
            }
            profileActivity.G.m(tL_starGiftUnique != null, true);
        }
        if (l != null) {
            ym ymVar = profileActivity.e0;
            o99 o99Var = new o99();
            long longValue = l.longValue();
            o99Var.g = longValue;
            o99Var.h = longValue;
            ymVar.a(o99Var);
        }
        profileActivity.M3();
        profileActivity.O3();
        y5a y5aVar2 = y5aVarArr[0];
        if (y5aVar2 != null) {
            profileActivity.T5 = null;
            y5aVar2.dismiss();
        }
    }
}
