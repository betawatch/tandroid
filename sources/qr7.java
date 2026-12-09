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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qr7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qr7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 9;
        byte b4 = 25;
        byte b5 = 17;
        byte b6 = 15;
        byte b7 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                bm.f3(new sj7((sr7) obj2, tLObject, (u75) obj, b3));
                break;
            case 1:
                zs7 zs7Var = (zs7) obj2;
                zs7Var.getClass();
                bm.f3(new sj7(zs7Var, tLObject, (TL_feed.TL_feed_setInterestCategories) obj, (byte) 10));
                break;
            case 2:
                ((d88) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                break;
            case 3:
                bm.f3(new sj7((s88) obj2, tL_error, (TL_account.verifyPhone) obj, b4));
                break;
            case 4:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    bm.f3(new x98(pVar, tL_error, tLObject2, b2));
                    break;
                } else {
                    bm.f3(new y38(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, (byte) 13));
                    break;
                }
            case 5:
                p pVar2 = (p) obj2;
                TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = (TLRPC.TL_payments_sendPaymentForm) obj;
                if (tLObject == null) {
                    h32 h32Var = pVar2.f1;
                    if (h32Var == null || !((Boolean) h32Var.a(tL_error)).booleanValue()) {
                        bm.f3(new sj7(pVar2, tL_error, tL_payments_sendPaymentForm, (byte) 28));
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        bm.f3(new y38(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, b6));
                        break;
                    }
                } else {
                    glc glcVar = pVar2.d1;
                    if (glcVar == null) {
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
                        bm.f3(new y38(pVar2, messageArr, (byte) 14));
                        break;
                    } else {
                        glcVar.a((TLRPC.TL_payments_paymentResult) tLObject);
                        break;
                    }
                }
                break;
            case 6:
                bm.f3(new g47((p) obj2, tLObject, tL_error, (TL_account.getTmpPassword) obj, (byte) 17));
                break;
            case 7:
                de8 de8Var = (de8) obj2;
                kib kibVar = (kib) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    xi7.s1(de8Var.x.c2).Z3((TLRPC.Updates) tLObject, false);
                }
                bm.f3(new vd8(kibVar, b7));
                break;
            case 8:
                bm.f3(new wd8((wq8) obj2, (vq8) obj, tLObject, b3));
                break;
            case 9:
                jr8 jr8Var = (jr8) obj2;
                jr8Var.getClass();
                bm.f3(new g47(jr8Var, tL_error, tLObject, (TL_stars.updatePaidMessagesPrice) obj, (byte) 24));
                break;
            case 10:
                bm.f3(new g47((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 26));
                break;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                bm.f3(new kk8(privacySettingsActivity, (ktb) obj, b6));
                break;
            case 12:
                RectF rectF = ProfileActivity.s7;
                bm.f3(new g47((ProfileActivity) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 29));
                break;
            case 13:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.getClass();
                bm.f3(new nx8((Object) profileActivity, (Object) tLObject, (Object) tL_error, obj, (byte) 1));
                break;
            case 14:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.s7;
                profileActivity2.getClass();
                bm.f3(new g47(profileActivity2, tL_error, tLObject, (String) obj, (byte) 28));
                break;
            case 15:
                bm.f3(new nx8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 4));
                break;
            case 16:
                bm.f3(new wd8((goa) obj2, tL_error, (e) obj, b6));
                break;
            case 17:
                bm.f3(new wd8((al9) obj2, tLObject, (String) obj, b4));
                break;
            case 18:
                bm.f3(new zt9((dz9) obj2, tLObject, (String) obj, (byte) 5));
                break;
            case 19:
                bm.f3(new zt9((dz9) obj2, tLObject, (TLRPC.ChatFull) obj, (byte) 6));
                break;
            case 20:
                bm.f3(new nx8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 13));
                break;
            case 21:
                qfa qfaVar = (qfa) obj2;
                kr1 kr1Var = (kr1) obj;
                if (tLObject == null) {
                    qfaVar.getClass();
                    break;
                } else {
                    qfaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    if (kr1Var != null) {
                        bm.f3(kr1Var);
                        break;
                    }
                }
                break;
            case 22:
                bm.f3(new zt9((tia) obj2, tL_error, (TLRPC.TL_authorization) obj, b5));
                break;
            case 23:
                bm.f3(new zt9((uia) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 18));
                break;
            case 24:
                bm.f3(new nx8(obj2, (Object) tLObject, (Object) tL_error, obj, (byte) 22));
                break;
            case 25:
                bm.f3(new wx9(obj2, obj, (byte) 24));
                break;
            case 26:
                tja tjaVar = (tja) obj2;
                tjaVar.getClass();
                bm.f3(new nx8((zu7) tjaVar, (TLObject) tL_error, (Object) tLObject, (String) obj, (byte) 23));
                break;
            case 27:
                bm.f3(new wx9((nma) obj2, tLObject, (Context) obj));
                break;
            case 28:
                h3b h3bVar = (h3b) obj2;
                de deVar = (de) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    xi7.s1(h3bVar.a).k4(tL_payments_uniqueStarGift.users, false);
                    xi7.s1(h3bVar.a).d4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        bm.f3(new fqa((Object) h3bVar, (Object) tL_payments_uniqueStarGift, (byte) 16));
                        break;
                    }
                }
                bm.f3(new fqa(deVar, tL_error, b5));
                break;
            default:
                bm.f3(new nx8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 29));
                break;
        }
    }
}
