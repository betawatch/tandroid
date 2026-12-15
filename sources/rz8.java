// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rz8 extends maa {
    public final /* synthetic */ baa[] f2;
    public final /* synthetic */ ProfileActivity g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rz8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, yxb yxbVar, int i2, baa[] baaVarArr) {
        super(profileActivity2, activity, true, num, i, true, yxbVar, i2);
        this.g2 = profileActivity;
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
    public final long getDialogId() {
        return this.g2.a();
    }

    @Override // maa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        baa[] baaVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = d7b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && lj7.e1().getInt("statusgiftpage", 0) < 2) {
                lj7.e1().edit().putInt("statusgiftpage", lj7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                s4b s4bVar = new s4b(context, i2, dlc.h(i3).e(), profileActivity.A0, null);
                s4bVar.j2(k, null);
                s4bVar.p2();
                s4bVar.show();
                baa baaVar = baaVarArr[0];
                if (baaVar != null) {
                    profileActivity.k6 = null;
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
        lj7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.F2;
        messagesController.v5(chat == null ? 0L : -chat.id, emojiStatus2, tL_starGiftUnique, null);
        om omVar = profileActivity.G;
        if (omVar != null) {
            if (l != null) {
                omVar.j(l.longValue(), true);
            } else if (profileActivity.F2 == null) {
                omVar.g(profileActivity.s2(), true);
            } else {
                omVar.g(null, true);
            }
            profileActivity.G.m(tL_starGiftUnique != null, true);
        }
        if (l != null) {
            yn ynVar = profileActivity.e0;
            xd9 xd9Var = new xd9();
            long longValue = l.longValue();
            xd9Var.g = longValue;
            xd9Var.h = longValue;
            ynVar.a(xd9Var);
        }
        profileActivity.X3();
        profileActivity.Z3();
        baa baaVar2 = baaVarArr[0];
        if (baaVar2 != null) {
            profileActivity.k6 = null;
            baaVar2.dismiss();
        }
    }
}
