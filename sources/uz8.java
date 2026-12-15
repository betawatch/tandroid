// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class uz8 extends paa {
    public final /* synthetic */ eaa[] f2;
    public final /* synthetic */ ProfileActivity g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, cyb cybVar, int i2, eaa[] eaaVarArr) {
        super(profileActivity2, activity, true, num, i, true, cybVar, i2);
        this.g2 = profileActivity;
        this.f2 = eaaVarArr;
    }

    @Override // paa
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return g7b.v(i, false).k(tL_starGiftUnique.id) == null || oj7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // paa
    public final long getDialogId() {
        return this.g2.a();
    }

    @Override // paa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        eaa[] eaaVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = g7b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && oj7.e1().getInt("statusgiftpage", 0) < 2) {
                oj7.e1().edit().putInt("statusgiftpage", oj7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                v4b v4bVar = new v4b(context, i2, ilc.h(i3).e(), profileActivity.A0, null);
                v4bVar.j2(k, null);
                v4bVar.p2();
                v4bVar.show();
                eaa eaaVar = eaaVarArr[0];
                if (eaaVar != null) {
                    profileActivity.k6 = null;
                    eaaVar.dismiss();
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
        oj7 messagesController = profileActivity.getMessagesController();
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
            ae9 ae9Var = new ae9();
            long longValue = l.longValue();
            ae9Var.g = longValue;
            ae9Var.h = longValue;
            ynVar.a(ae9Var);
        }
        profileActivity.X3();
        profileActivity.Z3();
        eaa eaaVar2 = eaaVarArr[0];
        if (eaaVar2 != null) {
            profileActivity.k6 = null;
            eaaVar2.dismiss();
        }
    }
}
