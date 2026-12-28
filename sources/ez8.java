// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ez8 extends v9a {
    public final /* synthetic */ m9a[] i2;
    public final /* synthetic */ ProfileActivity j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, wie wieVar, int i2, m9a[] m9aVarArr) {
        super(profileActivity2, activity, true, num, i, true, wieVar, i2);
        this.j2 = profileActivity;
        this.i2 = m9aVarArr;
    }

    @Override // v9a
    public final boolean E(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null) {
            return true;
        }
        i = ((e) this.j2).currentAccount;
        return o5b.v(i, false).k(tL_starGiftUnique.id) == null || gj7.g1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // v9a
    public final long getDialogId() {
        return this.j2.a();
    }

    @Override // v9a
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        TLRPC.EmojiStatus emojiStatus;
        int i;
        int i2;
        int i3;
        m9a[] m9aVarArr = this.i2;
        ProfileActivity profileActivity = this.j2;
        if (tL_starGiftUnique != null) {
            i = ((e) profileActivity).currentAccount;
            dmc k = o5b.v(i, false).k(tL_starGiftUnique.id);
            if (k != null && gj7.g1().getInt("statusgiftpage", 0) < 2) {
                gj7.g1().edit().putInt("statusgiftpage", gj7.g1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                c3b c3bVar = new c3b(context, i2, b6f.h(i3).e(), profileActivity.D0, null);
                c3bVar.m2(k, null);
                c3bVar.t2();
                c3bVar.show();
                m9a m9aVar = m9aVarArr[0];
                if (m9aVar != null) {
                    profileActivity.f6 = null;
                    m9aVar.dismiss();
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
        gj7 messagesController = profileActivity.getMessagesController();
        tub tubVar = profileActivity.I2;
        messagesController.B5(tubVar == null ? 0L : -tubVar.id, emojiStatus2, tL_starGiftUnique, null);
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
            id9 id9Var = new id9();
            long longValue = l.longValue();
            id9Var.g = longValue;
            id9Var.h = longValue;
            loVar.a(id9Var);
        }
        profileActivity.j4();
        profileActivity.l4();
        m9a m9aVar2 = m9aVarArr[0];
        if (m9aVar2 != null) {
            profileActivity.f6 = null;
            m9aVar2.dismiss();
        }
    }
}
