// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class iq7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ iq7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 11;
        byte b3 = 1;
        byte b4 = 12;
        byte b5 = 16;
        byte b6 = 10;
        byte b7 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ul.e3(new ci7((kq7) obj2, tLObject, (j75) obj, b6));
                break;
            case 1:
                rr7 rr7Var = (rr7) obj2;
                rr7Var.getClass();
                ul.e3(new ci7(rr7Var, tLObject, (TL_feed.TL_feed_setInterestCategories) obj, b2));
                break;
            case 2:
                ((y68) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                break;
            case 3:
                ul.e3(new ci7(obj2, (Object) tL_error, obj, (byte) 26));
                break;
            case 4:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    ul.e3(new s88(pVar, tL_error, tLObject2, b3));
                    break;
                } else {
                    ul.e3(new b58(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, b6));
                    break;
                }
            case 5:
                p pVar2 = (p) obj2;
                TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = (TLRPC.TL_payments_sendPaymentForm) obj;
                if (tLObject == null) {
                    d32 d32Var = pVar2.f1;
                    if (d32Var == null || !((Boolean) d32Var.a(tL_error)).booleanValue()) {
                        ul.e3(new ci7((Object) pVar2, (Object) tL_error, (Object) tL_payments_sendPaymentForm, (byte) 29));
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        ul.e3(new b58(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, b4));
                        break;
                    }
                } else {
                    mkc mkcVar = pVar2.d1;
                    if (mkcVar == null) {
                        TLRPC.Updates updates = ((TLRPC.TL_payments_paymentResult) tLObject).updates;
                        TLRPC.Message[] messageArr = new TLRPC.Message[1];
                        int size = updates.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                TLRPC.Update update = updates.updates.get(i);
                                if (update instanceof TL_update.TL_updateNewMessage) {
                                    messageArr[0] = ((TL_update.TL_updateNewMessage) update).message;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    messageArr[0] = ((TL_update.TL_updateNewChannelMessage) update).message;
                                } else {
                                    i++;
                                }
                            }
                        }
                        pVar2.getMessagesController().Z3(updates, false);
                        ul.e3(new b58(pVar2, messageArr, b2));
                        break;
                    } else {
                        mkcVar.a((TLRPC.TL_payments_paymentResult) tLObject);
                        break;
                    }
                }
                break;
            case 6:
                ul.e3(new c37((p) obj2, tLObject, tL_error, (TL_account.getTmpPassword) obj, (byte) 17));
                break;
            case 7:
                yc8 yc8Var = (yc8) obj2;
                ohb ohbVar = (ohb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    qh7.s1(yc8Var.x.c2).Z3((TLRPC.Updates) tLObject, false);
                }
                ul.e3(new rc8(ohbVar, b7));
                break;
            case 8:
                ul.e3(new ic8((rp8) obj2, (qp8) obj, tLObject, b6));
                break;
            case 9:
                eq8 eq8Var = (eq8) obj2;
                eq8Var.getClass();
                ul.e3(new c37(eq8Var, tL_error, tLObject, (TL_stars.updatePaidMessagesPrice) obj, (byte) 24));
                break;
            case 10:
                ul.e3(new c37((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 26));
                break;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                ul.e3(new yo8(privacySettingsActivity, (osb) obj, b4));
                break;
            case 12:
                RectF rectF = ProfileActivity.s7;
                ul.e3(new c37((ProfileActivity) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 29));
                break;
            case 13:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.getClass();
                ul.e3(new iw8((Object) profileActivity, (Object) tLObject, (Object) tL_error, obj, (byte) 1));
                break;
            case 14:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.s7;
                profileActivity2.getClass();
                ul.e3(new c37(profileActivity2, tL_error, tLObject, (String) obj, (byte) 28));
                break;
            case 15:
                ul.e3(new iw8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 4));
                break;
            case 16:
                ul.e3(new ic8((mna) obj2, tL_error, (e) obj, b5));
                break;
            case 17:
                ul.e3(new ic8(obj2, (Object) tLObject, obj, (byte) 25));
                break;
            case 18:
                ul.e3(new et9((hy9) obj2, tLObject, (String) obj, (byte) 5));
                break;
            case 19:
                ul.e3(new et9((hy9) obj2, tLObject, (TLRPC.ChatFull) obj, (byte) 6));
                break;
            case 20:
                ul.e3(new iw8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 13));
                break;
            case 21:
                vea veaVar = (vea) obj2;
                fr1 fr1Var = (fr1) obj;
                if (tLObject == null) {
                    veaVar.getClass();
                    break;
                } else {
                    veaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    if (fr1Var != null) {
                        ul.e3(fr1Var);
                        break;
                    }
                }
                break;
            case 22:
                ul.e3(new et9((yha) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 17));
                break;
            case 23:
                ul.e3(new et9((zha) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 18));
                break;
            case 24:
                ul.e3(new iw8(obj2, (Object) tLObject, (Object) tL_error, obj, (byte) 22));
                break;
            case 25:
                ul.e3(new b4a((yia) obj2, (TLRPC.TL_attachMenuBot) obj, b5));
                break;
            case 26:
                yia yiaVar = (yia) obj2;
                yiaVar.getClass();
                ul.e3(new iw8((ut7) yiaVar, (TLObject) tL_error, (Object) tLObject, (String) obj, (byte) 23));
                break;
            case 27:
                ul.e3(new b4a((qla) obj2, tLObject, (Context) obj));
                break;
            case 28:
                m2b m2bVar = (m2b) obj2;
                wd wdVar = (wd) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    qh7.s1(m2bVar.a).k4(tL_payments_uniqueStarGift.users, false);
                    qh7.s1(m2bVar.a).d4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        ul.e3(new yza((Object) m2bVar, (Object) tL_payments_uniqueStarGift, (byte) 7));
                        break;
                    }
                }
                ul.e3(new yza((Object) wdVar, (Object) tL_error, (byte) 8));
                break;
            default:
                ul.e3(new iw8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 28));
                break;
        }
    }
}
