// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nz8 extends jaa {
    public final /* synthetic */ y9a[] f2;
    public final /* synthetic */ ProfileActivity g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, rxb rxbVar, int i2, y9a[] y9aVarArr) {
        super(profileActivity2, activity, true, num, i, true, rxbVar, i2);
        this.g2 = profileActivity;
        this.f2 = y9aVarArr;
    }

    @Override // jaa
    public final boolean F(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.g2).currentAccount;
        return a7b.v(i, false).k(tL_starGiftUnique.id) == null || ij7.e1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // jaa
    public final long getDialogId() {
        return this.g2.a();
    }

    @Override // jaa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        y9a[] y9aVarArr = this.f2;
        ProfileActivity profileActivity = this.g2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = a7b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && ij7.e1().getInt("statusgiftpage", 0) < 2) {
                ij7.e1().edit().putInt("statusgiftpage", ij7.e1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                p4b p4bVar = new p4b(context, i2, wkc.h(i3).e(), profileActivity.A0, null);
                p4bVar.j2(k, null);
                p4bVar.p2();
                p4bVar.show();
                y9a y9aVar = y9aVarArr[0];
                if (y9aVar != null) {
                    profileActivity.k6 = null;
                    y9aVar.dismiss();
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
        ij7 messagesController = profileActivity.getMessagesController();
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
            ud9 ud9Var = new ud9();
            long longValue = l.longValue();
            ud9Var.g = longValue;
            ud9Var.h = longValue;
            ynVar.a(ud9Var);
        }
        profileActivity.X3();
        profileActivity.Z3();
        y9a y9aVar2 = y9aVarArr[0];
        if (y9aVar2 != null) {
            profileActivity.k6 = null;
            y9aVar2.dismiss();
        }
    }
}
