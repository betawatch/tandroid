// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sz8 extends naa {
    public final /* synthetic */ caa[] f2;
    public final /* synthetic */ ProfileActivity g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, ayb aybVar, int i2, caa[] caaVarArr) {
        super(profileActivity2, activity, true, num, i, true, aybVar, i2);
        this.g2 = profileActivity;
        this.f2 = caaVarArr;
    }

    @Override // naa
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return e7b.v(i, false).k(tL_starGiftUnique.id) == null || mj7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // naa
    public final long getDialogId() {
        return this.g2.a();
    }

    @Override // naa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        caa[] caaVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = e7b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && mj7.e1().getInt("statusgiftpage", 0) < 2) {
                mj7.e1().edit().putInt("statusgiftpage", mj7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                t4b t4bVar = new t4b(context, i2, glc.h(i3).e(), profileActivity.A0, null);
                t4bVar.j2(k, null);
                t4bVar.p2();
                t4bVar.show();
                caa caaVar = caaVarArr[0];
                if (caaVar != null) {
                    profileActivity.k6 = null;
                    caaVar.dismiss();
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
        mj7 messagesController = profileActivity.getMessagesController();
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
            yd9 yd9Var = new yd9();
            long longValue = l.longValue();
            yd9Var.g = longValue;
            yd9Var.h = longValue;
            ynVar.a(yd9Var);
        }
        profileActivity.X3();
        profileActivity.Z3();
        caa caaVar2 = caaVarArr[0];
        if (caaVar2 != null) {
            profileActivity.k6 = null;
            caaVar2.dismiss();
        }
    }
}
