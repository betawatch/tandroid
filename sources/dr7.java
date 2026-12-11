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
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dr7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dr7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 11;
        byte b4 = 15;
        byte b5 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                am.f3(new fi7((fr7) obj2, tLObject, (t75) obj, b3));
                break;
            case 1:
                ms7 ms7Var = (ms7) obj2;
                ms7Var.getClass();
                am.f3(new fi7(ms7Var, tLObject, (TL_feed.TL_feed_setInterestCategories) obj, (byte) 12));
                break;
            case 2:
                ((s78) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                break;
            case 3:
                am.f3(new fi7((i88) obj2, tL_error, (TL_account.verifyPhone) obj, (byte) 27));
                break;
            case 4:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    am.f3(new n98(pVar, tL_error, tLObject2, b2));
                    break;
                } else {
                    am.f3(new m38(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, (byte) 13));
                    break;
                }
            case 5:
                p pVar2 = (p) obj2;
                TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = (TLRPC.TL_payments_sendPaymentForm) obj;
                if (tLObject == null) {
                    d32 d32Var = pVar2.f1;
                    if (d32Var == null || !((Boolean) d32Var.a(tL_error)).booleanValue()) {
                        am.f3(new p98(pVar2, tL_error, tL_payments_sendPaymentForm, b5));
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        am.f3(new m38(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, b4));
                        break;
                    }
                } else {
                    xkc xkcVar = pVar2.d1;
                    if (xkcVar == null) {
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
                        am.f3(new m38(pVar2, messageArr, (byte) 14));
                        break;
                    } else {
                        xkcVar.a((TLRPC.TL_payments_paymentResult) tLObject);
                        break;
                    }
                }
                break;
            case 6:
                am.f3(new u37((p) obj2, tLObject, tL_error, (TL_account.getTmpPassword) obj, (byte) 17));
                break;
            case 7:
                ud8 ud8Var = (ud8) obj2;
                eib eibVar = (eib) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    li7.s1(ud8Var.x.c2).Z3((TLRPC.Updates) tLObject, false);
                }
                am.f3(new nd8(eibVar, (byte) 0));
                break;
            case 8:
                am.f3(new p98((mq8) obj2, (lq8) obj, tLObject, b3));
                break;
            case 9:
                zq8 zq8Var = (zq8) obj2;
                zq8Var.getClass();
                am.f3(new u37(zq8Var, tL_error, tLObject, (TL_stars.updatePaidMessagesPrice) obj, (byte) 24));
                break;
            case 10:
                am.f3(new u37((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 26));
                break;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                am.f3(new bk8(privacySettingsActivity, (ftb) obj, (byte) 15));
                break;
            case 12:
                RectF rectF = ProfileActivity.s7;
                am.f3(new u37((ProfileActivity) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 29));
                break;
            case 13:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.getClass();
                am.f3(new ex8((Object) profileActivity, (Object) tLObject, (Object) tL_error, obj, (byte) 1));
                break;
            case 14:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.s7;
                profileActivity2.getClass();
                am.f3(new u37(profileActivity2, tL_error, tLObject, (String) obj, (byte) 28));
                break;
            case 15:
                am.f3(new ex8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 4));
                break;
            case 16:
                am.f3(new p98(obj2, (Object) tL_error, obj, (byte) 17));
                break;
            case 17:
                am.f3(new ep9(obj2, (Object) tLObject, obj, (byte) 6));
                break;
            case 18:
                am.f3(new ep9(obj2, (Object) tLObject, obj, (byte) 7));
                break;
            case 19:
                am.f3(new ex8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 13));
                break;
            case 20:
                ifa ifaVar = (ifa) obj2;
                ir1 ir1Var = (ir1) obj;
                if (tLObject == null) {
                    ifaVar.getClass();
                    break;
                } else {
                    ifaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    if (ir1Var != null) {
                        am.f3(ir1Var);
                        break;
                    }
                }
                break;
            case 21:
                am.f3(new ep9(obj2, (Object) tL_error, obj, (byte) 18));
                break;
            case 22:
                am.f3(new ep9(obj2, (Object) tL_error, obj, (byte) 19));
                break;
            case 23:
                am.f3(new ex8(obj2, (Object) tLObject, (Object) tL_error, obj, (byte) 22));
                break;
            case 24:
                mja mjaVar = (mja) obj2;
                mjaVar.getClass();
                am.f3(new ex8((nu7) mjaVar, (TLObject) tL_error, (Object) tLObject, (String) obj, (byte) 23));
                break;
            case 25:
                am.f3(new nx9(obj2, obj, (byte) 24));
                break;
            case 26:
                am.f3(new nx9((gma) obj2, tLObject, (Context) obj));
                break;
            case 27:
                d3b d3bVar = (d3b) obj2;
                ce ceVar = (ce) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    li7.s1(d3bVar.a).k4(tL_payments_uniqueStarGift.users, false);
                    li7.s1(d3bVar.a).d4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        am.f3(new zpa(d3bVar, tL_payments_uniqueStarGift, b4));
                        break;
                    }
                }
                am.f3(new zpa((Object) ceVar, (Object) tL_error, (byte) 16));
                break;
            case 28:
                am.f3(new ex8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 28));
                break;
            default:
                d3b d3bVar2 = (d3b) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject;
                    li7.s1(d3bVar2.a).k4(updates2.users, false);
                    li7.s1(d3bVar2.a).d4(updates2.chats, false);
                }
                am.f3(new p0b((Object) d3bVar2, (Object) tL_error, (Object) tLObject, (Object) inputSavedStarGift, (byte) 0));
                break;
        }
    }
}
