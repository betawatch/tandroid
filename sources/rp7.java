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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rp7(Object obj, Object obj2, byte b) {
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
                ol.d3(new uh7((up7) obj2, tLObject, (u65) obj, b2));
                break;
            case 1:
                xq7 xq7Var = (xq7) obj2;
                xq7Var.getClass();
                ol.d3(new uh7(xq7Var, tLObject, (TL_feed.TL_feed_setInterestCategories) obj, (byte) 10));
                break;
            case 2:
                ((h58) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                break;
            case 3:
                ol.d3(new uh7((x58) obj2, tL_error, (TL_account.verifyPhone) obj, (byte) 25));
                break;
            case 4:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    ol.d3(new c78(pVar, tL_error, tLObject2, b4));
                    break;
                } else {
                    ol.d3(new d78(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, b4));
                    break;
                }
            case 5:
                p pVar2 = (p) obj2;
                TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = (TLRPC.TL_payments_sendPaymentForm) obj;
                if (tLObject == null) {
                    y22 y22Var = pVar2.f1;
                    if (y22Var == null || !((Boolean) y22Var.a(tL_error)).booleanValue()) {
                        ol.d3(new uh7(pVar2, tL_error, tL_payments_sendPaymentForm, (byte) 28));
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        ol.d3(new d78(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, (byte) 3));
                        break;
                    }
                } else {
                    qic qicVar = pVar2.d1;
                    if (qicVar == null) {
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
                        ol.d3(new d78(pVar2, messageArr, b3));
                        break;
                    } else {
                        qicVar.a((TLRPC.TL_payments_paymentResult) tLObject);
                        break;
                    }
                }
                break;
            case 6:
                ol.d3(new l27((p) obj2, tLObject, tL_error, (TL_account.getTmpPassword) obj, (byte) 17));
                break;
            case 7:
                ib8 ib8Var = (ib8) obj2;
                sfb sfbVar = (sfb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    zg7.s1(ib8Var.x.w2).X3((TLRPC.Updates) tLObject, false);
                }
                ol.d3(new ab8(sfbVar, b5));
                break;
            case 8:
                ol.d3(new bb8((bo8) obj2, (ao8) obj, tLObject, b2));
                break;
            case 9:
                oo8 oo8Var = (oo8) obj2;
                oo8Var.getClass();
                ol.d3(new l27(oo8Var, tL_error, tLObject, (TL_stars.updatePaidMessagesPrice) obj, (byte) 24));
                break;
            case 10:
                ol.d3(new l27((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 26));
                break;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                ol.d3(new ns8(privacySettingsActivity, (uqb) obj, b3));
                break;
            case 12:
                RectF rectF = ProfileActivity.Z6;
                ol.d3(new l27((ProfileActivity) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 29));
                break;
            case 13:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.getClass();
                ol.d3(new vu8((Object) profileActivity, (Object) tLObject, (Object) tL_error, obj, (byte) 0));
                break;
            case 14:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.Z6;
                profileActivity2.getClass();
                ol.d3(new vu8((e) profileActivity2, tL_error, tLObject, (String) obj, (byte) 2));
                break;
            case 15:
                ol.d3(new vu8(obj2, tLObject, obj, tL_error, (byte) 4));
                break;
            case 16:
                ol.d3(new bb8(obj2, (Object) tL_error, obj, (byte) 15));
                break;
            case 17:
                ol.d3(new bb8(obj2, (Object) tLObject, obj, (byte) 24));
                break;
            case 18:
                ol.d3(new is9(obj2, (Object) tLObject, obj, (byte) 4));
                break;
            case 19:
                ol.d3(new is9(obj2, (Object) tLObject, obj, (byte) 5));
                break;
            case 20:
                ol.d3(new vu8(obj2, tLObject, obj, tL_error, (byte) 13));
                break;
            case 21:
                dda ddaVar = (dda) obj2;
                zq1 zq1Var = (zq1) obj;
                if (tLObject == null) {
                    ddaVar.getClass();
                    break;
                } else {
                    ddaVar.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    if (zq1Var != null) {
                        ol.d3(zq1Var);
                        break;
                    }
                }
                break;
            case 22:
                ol.d3(new is9(obj2, tL_error, (TLObject) obj, (byte) 16));
                break;
            case 23:
                ol.d3(new is9(obj2, tL_error, (TLObject) obj, (byte) 17));
                break;
            case 24:
                ol.d3(new vu8(obj2, (Object) tLObject, (Object) tL_error, obj, (byte) 22));
                break;
            case 25:
                ol.d3(new kca(obj2, obj, (byte) 6));
                break;
            case 26:
                gha ghaVar = (gha) obj2;
                ghaVar.getClass();
                ol.d3(new vu8((e) ghaVar, tL_error, tLObject, (String) obj, (byte) 23));
                break;
            case 27:
                ol.d3(new kca((zja) obj2, tLObject, (Context) obj));
                break;
            case 28:
                q0b q0bVar = (q0b) obj2;
                pd pdVar = (pd) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    zg7.s1(q0bVar.a).i4(tL_payments_uniqueStarGift.users, false);
                    zg7.s1(q0bVar.a).b4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        ol.d3(new kca((Object) q0bVar, (Object) tL_payments_uniqueStarGift, (byte) 26));
                        break;
                    }
                }
                ol.d3(new kca((Object) pdVar, (Object) tL_error, (byte) 27));
                break;
            default:
                ol.d3(new vu8(obj2, tLObject, obj, tL_error, (byte) 28));
                break;
        }
    }
}
