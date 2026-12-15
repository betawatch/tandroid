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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cs7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cs7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 16;
        byte b4 = 19;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                bm.f3(new fj7((es7) obj2, tLObject, (l85) obj, (byte) 11));
                break;
            case 1:
                mt7 mt7Var = (mt7) obj2;
                mt7Var.getClass();
                bm.f3(new fj7(mt7Var, tLObject, (TL_feed.TL_feed_setInterestCategories) obj, (byte) 12));
                break;
            case 2:
                ((w88) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                break;
            case 3:
                bm.f3(new fj7((n98) obj2, tL_error, (TL_account.verifyPhone) obj, (byte) 29));
                break;
            case 4:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    bm.f3(new sa8(pVar, tL_error, tLObject2, b2));
                    break;
                } else {
                    bm.f3(new g28(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, (byte) 14));
                    break;
                }
            case 5:
                p pVar2 = (p) obj2;
                TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = (TLRPC.TL_payments_sendPaymentForm) obj;
                if (tLObject == null) {
                    d32 d32Var = pVar2.f1;
                    if (d32Var == null || !((Boolean) d32Var.a(tL_error)).booleanValue()) {
                        bm.f3(new ua8((Object) pVar2, (Object) tL_error, (Object) tL_payments_sendPaymentForm, (byte) 2));
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        bm.f3(new g28(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, b3));
                        break;
                    }
                } else {
                    xmc xmcVar = pVar2.d1;
                    if (xmcVar == null) {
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
                        bm.f3(new g28(pVar2, messageArr, (byte) 15));
                        break;
                    } else {
                        xmcVar.a((TLRPC.TL_payments_paymentResult) tLObject);
                        break;
                    }
                }
                break;
            case 6:
                bm.f3(new x37((p) obj2, tLObject, tL_error, (TL_account.getTmpPassword) obj, (byte) 18));
                break;
            case 7:
                ze8 ze8Var = (ze8) obj2;
                yjb yjbVar = (yjb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    lj7.s1(ze8Var.x.d2).Z3((TLRPC.Updates) tLObject, false);
                }
                bm.f3(new se8(yjbVar, (byte) 0));
                break;
            case 8:
                bm.f3(new ua8(obj2, obj, (Object) tLObject, (byte) 13));
                break;
            case 9:
                cs8 cs8Var = (cs8) obj2;
                cs8Var.getClass();
                bm.f3(new x37(cs8Var, tL_error, tLObject, (TL_stars.updatePaidMessagesPrice) obj, (byte) 25));
                break;
            case 10:
                bm.f3(new x37((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 27));
                break;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                bm.f3(new el8(privacySettingsActivity, (avb) obj, (byte) 16));
                break;
            case 12:
                RectF rectF = ProfileActivity.s7;
                bm.f3(new fy8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 0));
                break;
            case 13:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.getClass();
                bm.f3(new fy8((Object) profileActivity, (Object) tLObject, tL_error, obj, (byte) 2));
                break;
            case 14:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.s7;
                profileActivity2.getClass();
                bm.f3(new x37(profileActivity2, tL_error, tLObject, (String) obj, (byte) 29));
                break;
            case 15:
                bm.f3(new fy8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 5));
                break;
            case 16:
                bm.f3(new ua8((lpa) obj2, tL_error, (e) obj, b4));
                break;
            case 17:
                bm.f3(new eq9(obj2, (Object) tLObject, obj, (byte) 8));
                break;
            case 18:
                bm.f3(new eq9(obj2, (Object) tLObject, obj, (byte) 9));
                break;
            case 19:
                bm.f3(new fy8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 14));
                break;
            case 20:
                qga qgaVar = (qga) obj2;
                gr1 gr1Var = (gr1) obj;
                if (tLObject == null) {
                    qgaVar.getClass();
                    break;
                } else {
                    qgaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    if (gr1Var != null) {
                        bm.f3(gr1Var);
                        break;
                    }
                }
                break;
            case 21:
                bm.f3(new eq9(obj2, (Object) tL_error, obj, (byte) 20));
                break;
            case 22:
                bm.f3(new eq9(obj2, (Object) tL_error, obj, (byte) 21));
                break;
            case 23:
                bm.f3(new fy8(obj2, (Object) tLObject, tL_error, obj, (byte) 23));
                break;
            case 24:
                zka zkaVar = (zka) obj2;
                zkaVar.getClass();
                bm.f3(new fy8(zkaVar, tL_error, tLObject, (String) obj));
                break;
            case 25:
                bm.f3(new ty9(obj2, obj, (byte) 25));
                break;
            case 26:
                bm.f3(new ty9((tna) obj2, tLObject, (Context) obj));
                break;
            case 27:
                s4b s4bVar = (s4b) obj2;
                de deVar = (de) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    lj7.s1(s4bVar.a).k4(tL_payments_uniqueStarGift.users, false);
                    lj7.s1(s4bVar.a).d4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        bm.f3(new ara((Object) s4bVar, (Object) tL_payments_uniqueStarGift, (byte) 18));
                        break;
                    }
                }
                bm.f3(new ara(deVar, tL_error, b4));
                break;
            case 28:
                bm.f3(new fy8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 29));
                break;
            default:
                s4b s4bVar2 = (s4b) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject;
                    lj7.s1(s4bVar2.a).k4(updates2.users, false);
                    lj7.s1(s4bVar2.a).d4(updates2.chats, false);
                }
                bm.f3(new a2b((Object) s4bVar2, (Object) tL_error, (Object) tLObject, (Object) inputSavedStarGift, (byte) 1));
                break;
        }
    }
}
