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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cq7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 11;
        byte b3 = 1;
        byte b4 = 10;
        byte b5 = 12;
        byte b6 = 16;
        byte b7 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                pl.e3(new wh7((eq7) obj2, tLObject, (d75) obj, b4));
                break;
            case 1:
                lr7 lr7Var = (lr7) obj2;
                lr7Var.getClass();
                pl.e3(new wh7(lr7Var, tLObject, (TL_feed.TL_feed_setInterestCategories) obj, b2));
                break;
            case 2:
                ((r68) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                break;
            case 3:
                pl.e3(new wh7(obj2, (Object) tL_error, obj, (byte) 26));
                break;
            case 4:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    pl.e3(new l88(pVar, tL_error, tLObject2, b3));
                    break;
                } else {
                    pl.e3(new s38(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, b2));
                    break;
                }
            case 5:
                p pVar2 = (p) obj2;
                TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = (TLRPC.TL_payments_sendPaymentForm) obj;
                if (tLObject == null) {
                    y22 y22Var = pVar2.f1;
                    if (y22Var == null || !((Boolean) y22Var.a(tL_error)).booleanValue()) {
                        pl.e3(new wh7((Object) pVar2, (Object) tL_error, (Object) tL_payments_sendPaymentForm, (byte) 29));
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        pl.e3(new s38(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, (byte) 13));
                        break;
                    }
                } else {
                    fkc fkcVar = pVar2.d1;
                    if (fkcVar == null) {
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
                        pl.e3(new s38(pVar2, messageArr, b5));
                        break;
                    } else {
                        fkcVar.a((TLRPC.TL_payments_paymentResult) tLObject);
                        break;
                    }
                }
                break;
            case 6:
                pl.e3(new w27((p) obj2, tLObject, tL_error, (TL_account.getTmpPassword) obj, (byte) 17));
                break;
            case 7:
                rc8 rc8Var = (rc8) obj2;
                fhb fhbVar = (fhb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    kh7.s1(rc8Var.x.w2).Z3((TLRPC.Updates) tLObject, false);
                }
                pl.e3(new kc8(fhbVar, b7));
                break;
            case 8:
                pl.e3(new bc8((jp8) obj2, (ip8) obj, tLObject, b4));
                break;
            case 9:
                xp8 xp8Var = (xp8) obj2;
                xp8Var.getClass();
                pl.e3(new w27(xp8Var, tL_error, tLObject, (TL_stars.updatePaidMessagesPrice) obj, (byte) 24));
                break;
            case 10:
                pl.e3(new w27((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 26));
                break;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                pl.e3(new ro8(privacySettingsActivity, (hsb) obj, b5));
                break;
            case 12:
                RectF rectF = ProfileActivity.a7;
                pl.e3(new bw8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 0));
                break;
            case 13:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.a7;
                profileActivity.getClass();
                pl.e3(new bw8((Object) profileActivity, (Object) tLObject, tL_error, obj, (byte) 1));
                break;
            case 14:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.a7;
                profileActivity2.getClass();
                pl.e3(new w27(profileActivity2, tL_error, tLObject, (String) obj, (byte) 28));
                break;
            case 15:
                pl.e3(new bw8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 4));
                break;
            case 16:
                pl.e3(new bc8((ana) obj2, tL_error, (e) obj, b6));
                break;
            case 17:
                pl.e3(new bc8(obj2, (Object) tLObject, obj, (byte) 25));
                break;
            case 18:
                pl.e3(new ts9((wx9) obj2, tLObject, (String) obj, (byte) 5));
                break;
            case 19:
                pl.e3(new ts9((wx9) obj2, tLObject, (TLRPC.ChatFull) obj, (byte) 6));
                break;
            case 20:
                pl.e3(new bw8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 13));
                break;
            case 21:
                kea keaVar = (kea) obj2;
                zq1 zq1Var = (zq1) obj;
                if (tLObject == null) {
                    keaVar.getClass();
                    break;
                } else {
                    keaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    if (zq1Var != null) {
                        pl.e3(zq1Var);
                        break;
                    }
                }
                break;
            case 22:
                pl.e3(new ts9((nha) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 17));
                break;
            case 23:
                pl.e3(new ts9((oha) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 18));
                break;
            case 24:
                pl.e3(new bw8(obj2, (Object) tLObject, tL_error, obj, (byte) 22));
                break;
            case 25:
                pl.e3(new r3a((nia) obj2, (TLRPC.TL_attachMenuBot) obj, b6));
                break;
            case 26:
                nia niaVar = (nia) obj2;
                niaVar.getClass();
                pl.e3(new bw8(niaVar, tL_error, tLObject, (String) obj));
                break;
            case 27:
                pl.e3(new r3a((fla) obj2, tLObject, (Context) obj));
                break;
            case 28:
                d2b d2bVar = (d2b) obj2;
                qd qdVar = (qd) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    kh7.s1(d2bVar.a).k4(tL_payments_uniqueStarGift.users, false);
                    kh7.s1(d2bVar.a).d4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        pl.e3(new pza((Object) d2bVar, (Object) tL_payments_uniqueStarGift, (byte) 7));
                        break;
                    }
                }
                pl.e3(new pza((Object) qdVar, (Object) tL_error, (byte) 8));
                break;
            default:
                pl.e3(new bw8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 28));
                break;
        }
    }
}
