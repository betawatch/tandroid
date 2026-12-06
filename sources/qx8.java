// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qx8 extends r8a {
    public final /* synthetic */ h8a[] f2;
    public final /* synthetic */ ProfileActivity g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, nvb nvbVar, int i2, h8a[] h8aVarArr) {
        super(profileActivity2, activity, true, num, i, true, nvbVar, i2);
        this.g2 = profileActivity;
        this.f2 = h8aVarArr;
    }

    @Override // r8a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return x4b.v(i, false).k(tL_starGiftUnique.id) == null || qh7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // r8a
    public final long getDialogId() {
        return this.g2.a();
    }

    @Override // r8a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        h8a[] h8aVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = x4b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && qh7.e1().getInt("statusgiftpage", 0) < 2) {
                qh7.e1().edit().putInt("statusgiftpage", qh7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                m2b m2bVar = new m2b(context, i2, uic.h(i3).e(), profileActivity.A0, null);
                m2bVar.i2(k, null);
                m2bVar.n2();
                m2bVar.show();
                h8a h8aVar = h8aVarArr[0];
                if (h8aVar != null) {
                    profileActivity.k6 = null;
                    h8aVar.dismiss();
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
        profileActivity.F = tL_starGiftUnique != null ? Long.valueOf(tL_starGiftUnique.id) : null;
        qh7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.F2;
        messagesController.v5(chat == null ? 0L : -chat.id, emojiStatus2, tL_starGiftUnique, null);
        hm hmVar = profileActivity.G;
        if (hmVar != null) {
            if (l != null) {
                hmVar.j(l.longValue(), true);
            } else if (profileActivity.F2 == null) {
                hmVar.g(profileActivity.r2(), true);
            } else {
                hmVar.g(null, true);
            }
            profileActivity.G.m(tL_starGiftUnique != null, true);
        }
        if (l != null) {
            rn rnVar = profileActivity.e0;
            wb9 wb9Var = new wb9();
            long longValue = l.longValue();
            wb9Var.g = longValue;
            wb9Var.h = longValue;
            rnVar.a(wb9Var);
        }
        profileActivity.W3();
        profileActivity.Y3();
        h8a h8aVar2 = h8aVarArr[0];
        if (h8aVar2 != null) {
            profileActivity.k6 = null;
            h8aVar2.dismiss();
        }
    }
}
