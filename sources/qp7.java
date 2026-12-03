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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qp7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 9;
        byte b3 = 2;
        byte b4 = 1;
        byte b5 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ol.d3(new th7((tp7) obj2, tLObject, (t65) obj, b2));
                break;
            case 1:
                wq7 wq7Var = (wq7) obj2;
                wq7Var.getClass();
                ol.d3(new th7(wq7Var, tLObject, (TL_feed.TL_feed_setInterestCategories) obj, (byte) 10));
                break;
            case 2:
                ((g58) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                break;
            case 3:
                ol.d3(new th7((w58) obj2, tL_error, (TL_account.verifyPhone) obj, (byte) 25));
                break;
            case 4:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    ol.d3(new b78(pVar, tL_error, tLObject2, b4));
                    break;
                } else {
                    ol.d3(new c78(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, b4));
                    break;
                }
            case 5:
                p pVar2 = (p) obj2;
                TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = (TLRPC.TL_payments_sendPaymentForm) obj;
                if (tLObject == null) {
                    y22 y22Var = pVar2.f1;
                    if (y22Var == null || !((Boolean) y22Var.a(tL_error)).booleanValue()) {
                        ol.d3(new th7(pVar2, tL_error, tL_payments_sendPaymentForm, (byte) 28));
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        ol.d3(new c78(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, (byte) 3));
                        break;
                    }
                } else {
                    pic picVar = pVar2.d1;
                    if (picVar == null) {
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
                        pVar2.getMessagesController().X3(updates, false);
                        ol.d3(new c78(pVar2, messageArr, b3));
                        break;
                    } else {
                        picVar.a((TLRPC.TL_payments_paymentResult) tLObject);
                        break;
                    }
                }
                break;
            case 6:
                ol.d3(new k27((p) obj2, tLObject, tL_error, (TL_account.getTmpPassword) obj, (byte) 17));
                break;
            case 7:
                hb8 hb8Var = (hb8) obj2;
                rfb rfbVar = (rfb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    yg7.s1(hb8Var.x.w2).X3((TLRPC.Updates) tLObject, false);
                }
                ol.d3(new za8(rfbVar, b5));
                break;
            case 8:
                ol.d3(new ab8((ao8) obj2, (zn8) obj, tLObject, b2));
                break;
            case 9:
                no8 no8Var = (no8) obj2;
                no8Var.getClass();
                ol.d3(new k27(no8Var, tL_error, tLObject, (TL_stars.updatePaidMessagesPrice) obj, (byte) 24));
                break;
            case 10:
                ol.d3(new k27((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 26));
                break;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                ol.d3(new ms8(privacySettingsActivity, (tqb) obj, b3));
                break;
            case 12:
                RectF rectF = ProfileActivity.Z6;
                ol.d3(new k27((ProfileActivity) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 29));
                break;
            case 13:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.getClass();
                ol.d3(new uu8((Object) profileActivity, (Object) tLObject, (Object) tL_error, obj, (byte) 0));
                break;
            case 14:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.Z6;
                profileActivity2.getClass();
                ol.d3(new uu8((e) profileActivity2, tL_error, tLObject, (String) obj, (byte) 2));
                break;
            case 15:
                ol.d3(new uu8(obj2, tLObject, obj, tL_error, (byte) 4));
                break;
            case 16:
                ol.d3(new ab8(obj2, (Object) tL_error, obj, (byte) 15));
                break;
            case 17:
                ol.d3(new ab8(obj2, (Object) tLObject, obj, (byte) 24));
                break;
            case 18:
                ol.d3(new hs9(obj2, (Object) tLObject, obj, (byte) 4));
                break;
            case 19:
                ol.d3(new hs9(obj2, (Object) tLObject, obj, (byte) 5));
                break;
            case 20:
                ol.d3(new uu8(obj2, tLObject, obj, tL_error, (byte) 13));
                break;
            case 21:
                cda cdaVar = (cda) obj2;
                zq1 zq1Var = (zq1) obj;
                if (tLObject == null) {
                    cdaVar.getClass();
                    break;
                } else {
                    cdaVar.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    if (zq1Var != null) {
                        ol.d3(zq1Var);
                        break;
                    }
                }
                break;
            case 22:
                ol.d3(new hs9(obj2, tL_error, (TLObject) obj, (byte) 16));
                break;
            case 23:
                ol.d3(new hs9(obj2, tL_error, (TLObject) obj, (byte) 17));
                break;
            case 24:
                ol.d3(new uu8(obj2, (Object) tLObject, (Object) tL_error, obj, (byte) 22));
                break;
            case 25:
                ol.d3(new jca(obj2, obj, (byte) 6));
                break;
            case 26:
                fha fhaVar = (fha) obj2;
                fhaVar.getClass();
                ol.d3(new uu8((e) fhaVar, tL_error, tLObject, (String) obj, (byte) 23));
                break;
            case 27:
                ol.d3(new jca((yja) obj2, tLObject, (Context) obj));
                break;
            case 28:
                p0b p0bVar = (p0b) obj2;
                pd pdVar = (pd) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    yg7.s1(p0bVar.a).i4(tL_payments_uniqueStarGift.users, false);
                    yg7.s1(p0bVar.a).b4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        ol.d3(new jca((Object) p0bVar, (Object) tL_payments_uniqueStarGift, (byte) 26));
                        break;
                    }
                }
                ol.d3(new jca((Object) pdVar, (Object) tL_error, (byte) 27));
                break;
            default:
                ol.d3(new uu8(obj2, tLObject, obj, tL_error, (byte) 28));
                break;
        }
    }
}
