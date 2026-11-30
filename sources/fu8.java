// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fu8 extends f5a {
    public final /* synthetic */ v4a[] f2;
    public final /* synthetic */ ProfileActivity g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, trb trbVar, int i2, v4a[] v4aVarArr) {
        super(profileActivity2, activity, true, num, i, true, trbVar, i2);
        this.g2 = profileActivity;
        this.f2 = v4aVarArr;
    }

    @Override // f5a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return e1b.v(i, false).k(tL_starGiftUnique.id) == null || ef7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // f5a
    public final long getDialogId() {
        return this.g2.a();
    }

    @Override // f5a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        v4a[] v4aVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = e1b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && ef7.e1().getInt("statusgiftpage", 0) < 2) {
                ef7.e1().edit().putInt("statusgiftpage", ef7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                sya syaVar = new sya(context, i2, wec.h(i3).e(), profileActivity.A0, null);
                syaVar.o2(k, null);
                syaVar.t2();
                syaVar.show();
                v4a v4aVar = v4aVarArr[0];
                if (v4aVar != null) {
                    profileActivity.T5 = null;
                    v4aVar.dismiss();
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
        ef7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.F2;
        messagesController.u5(chat == null ? 0L : -chat.id, emojiStatus, tL_starGiftUnique);
        ul ulVar = profileActivity.G;
        if (ulVar != null) {
            if (l != null) {
                ulVar.j(l.longValue(), true);
            } else if (profileActivity.F2 == null) {
                ulVar.g(profileActivity.h2(), true);
            } else {
                ulVar.g(null, true);
            }
            profileActivity.G.m(tL_starGiftUnique != null, true);
        }
        if (l != null) {
            zm zmVar = profileActivity.e0;
            k89 k89Var = new k89();
            long longValue = l.longValue();
            k89Var.g = longValue;
            k89Var.h = longValue;
            zmVar.a(k89Var);
        }
        profileActivity.L3();
        profileActivity.N3();
        v4a v4aVar2 = v4aVarArr[0];
        if (v4aVar2 != null) {
            profileActivity.T5 = null;
            v4aVar2.dismiss();
        }
    }
}
