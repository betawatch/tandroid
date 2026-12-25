// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b79 extends xia {
    public final /* synthetic */ oia[] i2;
    public final /* synthetic */ ProfileActivity j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b79(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, z6c z6cVar, int i2, oia[] oiaVarArr) {
        super(profileActivity2, activity, true, num, i, true, z6cVar, i2);
        this.j2 = profileActivity;
        this.i2 = oiaVarArr;
    }

    @Override // xia
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.j2).currentAccount;
        return zfb.v(i, false).k(tL_starGiftUnique.id) == null || cq7.g1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // xia
    public final long getDialogId() {
        return this.j2.a();
    }

    @Override // xia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        oia[] oiaVarArr = this.i2;
        ProfileActivity profileActivity = this.j2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            TL_stars.SavedStarGift k = zfb.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && cq7.g1().getInt("statusgiftpage", 0) < 2) {
                cq7.g1().edit().putInt("statusgiftpage", cq7.g1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                ndb ndbVar = new ndb(context, i2, yuc.h(i3).e(), profileActivity.D0, null);
                ndbVar.n2(k, null);
                ndbVar.t2();
                ndbVar.show();
                oia oiaVar = oiaVarArr[0];
                if (oiaVar != null) {
                    profileActivity.f6 = null;
                    oiaVar.dismiss();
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
        profileActivity.I = tL_starGiftUnique != null ? Long.valueOf(tL_starGiftUnique.id) : null;
        cq7 messagesController = profileActivity.getMessagesController();
        TLRPC.Chat chat = profileActivity.I2;
        messagesController.A5(chat == null ? 0L : -chat.id, emojiStatus2, tL_starGiftUnique, null);
        pn pnVar = profileActivity.J;
        if (pnVar != null) {
            if (l != null) {
                pnVar.j(l.longValue(), true);
            } else if (profileActivity.I2 == null) {
                pnVar.g(profileActivity.w2(), true);
            } else {
                pnVar.g(null, true);
            }
            profileActivity.J.m(tL_starGiftUnique != null, true);
        }
        if (l != null) {
            ap apVar = profileActivity.h0;
            pl9 pl9Var = new pl9();
            long longValue = l.longValue();
            pl9Var.g = longValue;
            pl9Var.h = longValue;
            apVar.a(pl9Var);
        }
        profileActivity.j4();
        profileActivity.l4();
        oia oiaVar2 = oiaVarArr[0];
        if (oiaVar2 != null) {
            profileActivity.f6 = null;
            oiaVar2.dismiss();
        }
    }
}
