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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class un7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ un7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 27;
        byte b4 = 28;
        byte b5 = 29;
        byte b6 = 23;
        byte b7 = 10;
        byte b8 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                hm.c3(new kf7(obj2, (Object) tLObject, obj, (byte) 9));
                break;
            case 1:
                qo7 qo7Var = (qo7) obj2;
                qo7Var.getClass();
                hm.c3(new kf7(qo7Var, tLObject, (TL_feed.TL_feed_setInterestCategories) obj, b7));
                break;
            case 2:
                ((q28) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                break;
            case 3:
                hm.c3(new kf7(obj2, (Object) tL_error, obj, (byte) 20));
                break;
            case 4:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    hm.c3(new k48(pVar, tL_error, tLObject2, b2));
                    break;
                } else {
                    hm.c3(new vn7(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, b3));
                    break;
                }
            case 5:
                p pVar2 = (p) obj2;
                TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = (TLRPC.TL_payments_sendPaymentForm) obj;
                if (tLObject == null) {
                    q22 q22Var = pVar2.f1;
                    if (q22Var == null || !((Boolean) q22Var.a(tL_error)).booleanValue()) {
                        hm.c3(new kf7(pVar2, tL_error, tL_payments_sendPaymentForm, b6));
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        hm.c3(new vn7(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, b5));
                        break;
                    }
                } else {
                    rfc rfcVar = pVar2.d1;
                    if (rfcVar == null) {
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
                        hm.c3(new vn7(pVar2, messageArr, b4));
                        break;
                    } else {
                        rfcVar.a((TLRPC.TL_payments_paymentResult) tLObject);
                        break;
                    }
                }
                break;
            case 6:
                hm.c3(new l07((p) obj2, tLObject, tL_error, (TL_account.getTmpPassword) obj, (byte) 16));
                break;
            case 7:
                r88 r88Var = (r88) obj2;
                wcb wcbVar = (wcb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    ye7.t1(r88Var.x.s2).Z3((TLRPC.Updates) tLObject, false);
                }
                hm.c3(new k88(wcbVar, b8));
                break;
            case 8:
                hm.c3(new bd8((gl8) obj2, (fl8) obj, tLObject, (byte) 4));
                break;
            case 9:
                ul8 ul8Var = (ul8) obj2;
                ul8Var.getClass();
                hm.c3(new l07(ul8Var, tL_error, tLObject, (TL_stars.updatePaidMessagesPrice) obj, (byte) 23));
                break;
            case 10:
                hm.c3(new l07((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 25));
                break;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                hm.c3(new h78(privacySettingsActivity, (xnb) obj, b3));
                break;
            case 12:
                RectF rectF = ProfileActivity.e7;
                hm.c3(new l07((ProfileActivity) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 28));
                break;
            case 13:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.e7;
                profileActivity.getClass();
                hm.c3(new as8((Object) profileActivity, (Object) tLObject, (Object) tL_error, obj, (byte) 0));
                break;
            case 14:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.e7;
                profileActivity2.getClass();
                hm.c3(new l07(profileActivity2, tL_error, tLObject, (String) obj, (byte) 27));
                break;
            case 15:
                hm.c3(new as8(obj2, tLObject, obj, tL_error, (byte) 3));
                break;
            case 16:
                hm.c3(new bd8((xia) obj2, tL_error, (e) obj, b7));
                break;
            case 17:
                hm.c3(new bd8((yf9) obj2, tLObject, (String) obj, (byte) 19));
                break;
            case 18:
                hm.c3(new bd8((wt9) obj2, tLObject, (String) obj, b4));
                break;
            case 19:
                hm.c3(new bd8((wt9) obj2, tLObject, (TLRPC.ChatFull) obj, b5));
                break;
            case 20:
                hm.c3(new as8(obj2, tLObject, obj, tL_error, (byte) 12));
                break;
            case 21:
                jaa jaaVar = (jaa) obj2;
                yq1 yq1Var = (yq1) obj;
                if (tLObject == null) {
                    jaaVar.getClass();
                    break;
                } else {
                    jaaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    if (yq1Var != null) {
                        hm.c3(yq1Var);
                        break;
                    }
                }
                break;
            case 22:
                hm.c3(new cu9((mda) obj2, tL_error, (TLRPC.TL_authorization) obj, b7));
                break;
            case 23:
                hm.c3(new cu9(obj2, (Object) tL_error, obj, (byte) 11));
                break;
            case 24:
                hm.c3(new as8(obj2, (Object) tLObject, (Object) tL_error, obj, (byte) 21));
                break;
            case 25:
                hm.c3(new naa(obj2, obj, (byte) 2));
                break;
            case 26:
                mea meaVar = (mea) obj2;
                meaVar.getClass();
                hm.c3(new as8((kp7) meaVar, tL_error, tLObject, obj, (byte) 22));
                break;
            case 27:
                hm.c3(new naa((dha) obj2, tLObject, (Context) obj));
                break;
            case 28:
                sxa sxaVar = (sxa) obj2;
                ie ieVar = (ie) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    ye7.t1(sxaVar.a).k4(tL_payments_uniqueStarGift.users, false);
                    ye7.t1(sxaVar.a).d4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        hm.c3(new naa((Object) sxaVar, (Object) tL_payments_uniqueStarGift, (byte) 22));
                        break;
                    }
                }
                hm.c3(new naa(ieVar, tL_error, b6));
                break;
            default:
                hm.c3(new as8(obj2, tLObject, obj, tL_error, (byte) 27));
                break;
        }
    }
}
