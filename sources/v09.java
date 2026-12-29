// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class v09 extends qba {
    public final /* synthetic */ hba[] i2;
    public final /* synthetic */ ProfileActivity j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v09(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, ule uleVar, int i2, hba[] hbaVarArr) {
        super(profileActivity2, activity, true, num, i, true, uleVar, i2);
        this.j2 = profileActivity;
        this.i2 = hbaVarArr;
    }

    @Override // qba
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.j2).currentAccount;
        return h7b.v(i, false).k(tL_starGiftUnique.id) == null || mk7.g1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // qba
    public final long getDialogId() {
        return this.j2.a();
    }

    @Override // qba
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        hba[] hbaVarArr = this.i2;
        ProfileActivity profileActivity = this.j2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            voc k = h7b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && mk7.g1().getInt("statusgiftpage", 0) < 2) {
                mk7.g1().edit().putInt("statusgiftpage", mk7.g1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                v4b v4bVar = new v4b(context, i2, t9f.h(i3).e(), profileActivity.D0, null);
                v4bVar.m2(k, null);
                v4bVar.t2();
                v4bVar.show();
                hba hbaVar = hbaVarArr[0];
                if (hbaVar != null) {
                    profileActivity.f6 = null;
                    hbaVar.dismiss();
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
        mk7 messagesController = profileActivity.getMessagesController();
        bxb bxbVar = profileActivity.I2;
        messagesController.z5(bxbVar == null ? 0L : -bxbVar.id, emojiStatus2, tL_starGiftUnique, null);
        an anVar = profileActivity.J;
        if (anVar != null) {
            if (l != null) {
                anVar.j(l.longValue(), true);
            } else if (profileActivity.I2 == null) {
                anVar.g(profileActivity.w2(), true);
            } else {
                anVar.g(null, true);
            }
            profileActivity.J.m(tL_starGiftUnique != null, true);
        }
        if (l != null) {
            lo loVar = profileActivity.h0;
            af9 af9Var = new af9();
            long longValue = l.longValue();
            af9Var.g = longValue;
            af9Var.h = longValue;
            loVar.a(af9Var);
        }
        profileActivity.j4();
        profileActivity.l4();
        hba hbaVar2 = hbaVarArr[0];
        if (hbaVar2 != null) {
            profileActivity.f6 = null;
            hbaVar2.dismiss();
        }
    }
}
