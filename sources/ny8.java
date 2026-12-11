// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ny8 extends e9a {
    public final /* synthetic */ u8a[] f2;
    public final /* synthetic */ ProfileActivity g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, ewb ewbVar, int i2, u8a[] u8aVarArr) {
        super(profileActivity2, activity, true, num, i, true, ewbVar, i2);
        this.g2 = profileActivity;
        this.f2 = u8aVarArr;
    }

    @Override // e9a
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return o5b.v(i, false).k(tL_starGiftUnique.id) == null || li7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // e9a
    public final long getDialogId() {
        return this.g2.a();
    }

    @Override // e9a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        u8a[] u8aVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = o5b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && li7.e1().getInt("statusgiftpage", 0) < 2) {
                li7.e1().edit().putInt("statusgiftpage", li7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                d3b d3bVar = new d3b(context, i2, djc.h(i3).e(), profileActivity.A0, null);
                d3bVar.k2(k, null);
                d3bVar.q2();
                d3bVar.show();
                u8a u8aVar = u8aVarArr[0];
                if (u8aVar != null) {
                    profileActivity.k6 = null;
                    u8aVar.dismiss();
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
        li7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.F2;
        messagesController.v5(chat == null ? 0L : -chat.id, emojiStatus2, tL_starGiftUnique, null);
        nm nmVar = profileActivity.G;
        if (nmVar != null) {
            if (l != null) {
                nmVar.j(l.longValue(), true);
            } else if (profileActivity.F2 == null) {
                nmVar.g(profileActivity.s2(), true);
            } else {
                nmVar.g(null, true);
            }
            profileActivity.G.m(tL_starGiftUnique != null, true);
        }
        if (l != null) {
            xn xnVar = profileActivity.e0;
            sc9 sc9Var = new sc9();
            long longValue = l.longValue();
            sc9Var.g = longValue;
            sc9Var.h = longValue;
            xnVar.a(sc9Var);
        }
        profileActivity.X3();
        profileActivity.Z3();
        u8a u8aVar2 = u8aVarArr[0];
        if (u8aVar2 != null) {
            profileActivity.k6 = null;
            u8aVar2.dismiss();
        }
    }
}
