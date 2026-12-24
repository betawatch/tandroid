// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class h19 extends jca {
    public final /* synthetic */ zba[] f2;
    public final /* synthetic */ ProfileActivity g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h19(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, k0c k0cVar, int i2, zba[] zbaVarArr) {
        super(profileActivity2, activity, true, num, i, true, k0cVar, i2);
        this.g2 = profileActivity;
        this.f2 = zbaVarArr;
    }

    @Override // jca
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return a9b.v(i, false).k(tL_starGiftUnique.id) == null || pk7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // jca
    public final long getDialogId() {
        return this.g2.a();
    }

    @Override // jca
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        zba[] zbaVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = a9b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && pk7.e1().getInt("statusgiftpage", 0) < 2) {
                pk7.e1().edit().putInt("statusgiftpage", pk7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                o6b o6bVar = new o6b(context, i2, znc.h(i3).e(), profileActivity.A0, null);
                o6bVar.n2(k, null);
                o6bVar.t2();
                o6bVar.show();
                zba zbaVar = zbaVarArr[0];
                if (zbaVar != null) {
                    profileActivity.X5 = null;
                    zbaVar.dismiss();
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
        pk7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.F2;
        messagesController.x5(chat == null ? 0L : -chat.id, emojiStatus2, tL_starGiftUnique, null);
        om omVar = profileActivity.G;
        if (omVar != null) {
            if (l != null) {
                omVar.j(l.longValue(), true);
            } else if (profileActivity.F2 == null) {
                omVar.g(profileActivity.o2(), true);
            } else {
                omVar.g(null, true);
            }
            profileActivity.G.m(tL_starGiftUnique != null, true);
        }
        if (l != null) {
            yn ynVar = profileActivity.e0;
            vf9 vf9Var = new vf9();
            long longValue = l.longValue();
            vf9Var.g = longValue;
            vf9Var.h = longValue;
            ynVar.a(vf9Var);
        }
        profileActivity.Z3();
        profileActivity.b4();
        zba zbaVar2 = zbaVarArr[0];
        if (zbaVar2 != null) {
            profileActivity.X5 = null;
            zbaVar2.dismiss();
        }
    }
}
