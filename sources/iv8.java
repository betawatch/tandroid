// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class iv8 extends h6a {
    public final /* synthetic */ x5a[] f2;
    public final /* synthetic */ ProfileActivity g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, ysb ysbVar, int i2, x5a[] x5aVarArr) {
        super(profileActivity2, activity, true, num, i, true, ysbVar, i2);
        this.g2 = profileActivity;
        this.f2 = x5aVarArr;
    }

    @Override // h6a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return i2b.v(i, false).k(tL_starGiftUnique.id) == null || fg7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // h6a
    public final long getDialogId() {
        return this.g2.a();
    }

    @Override // h6a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        x5a[] x5aVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = i2b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && fg7.e1().getInt("statusgiftpage", 0) < 2) {
                fg7.e1().edit().putInt("statusgiftpage", fg7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                wza wzaVar = new wza(context, i2, bgc.h(i3).e(), profileActivity.A0, null);
                wzaVar.i2(k, null);
                wzaVar.n2();
                wzaVar.show();
                x5a x5aVar = x5aVarArr[0];
                if (x5aVar != null) {
                    profileActivity.T5 = null;
                    x5aVar.dismiss();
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
                tlVar.g(profileActivity.h2(), true);
            } else {
                tlVar.g(null, true);
            }
            profileActivity.G.m(tL_starGiftUnique != null, true);
        }
        if (l != null) {
            ym ymVar = profileActivity.e0;
            m99 m99Var = new m99();
            long longValue = l.longValue();
            m99Var.g = longValue;
            m99Var.h = longValue;
            ymVar.a(m99Var);
        }
        profileActivity.L3();
        profileActivity.N3();
        x5a x5aVar2 = x5aVarArr[0];
        if (x5aVar2 != null) {
            profileActivity.T5 = null;
            x5aVar2.dismiss();
        }
    }
}
