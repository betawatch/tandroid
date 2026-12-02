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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bp7(Object obj, Object obj2, byte b) {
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
                gl.d3(new ah7((ep7) obj2, tLObject, (z55) obj, b2));
                break;
            case 1:
                hq7 hq7Var = (hq7) obj2;
                hq7Var.getClass();
                gl.d3(new ah7(hq7Var, tLObject, (TL_feed.TL_feed_setInterestCategories) obj, (byte) 10));
                break;
            case 2:
                ((r48) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                break;
            case 3:
                gl.d3(new ah7((h58) obj2, tL_error, (TL_account.verifyPhone) obj, (byte) 25));
                break;
            case 4:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    gl.d3(new m68(pVar, tL_error, tLObject2, b4));
                    break;
                } else {
                    gl.d3(new n68(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, b4));
                    break;
                }
            case 5:
                p pVar2 = (p) obj2;
                TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = (TLRPC.TL_payments_sendPaymentForm) obj;
                if (tLObject == null) {
                    l22 l22Var = pVar2.f1;
                    if (l22Var == null || !((Boolean) l22Var.a(tL_error)).booleanValue()) {
                        gl.d3(new ah7(pVar2, tL_error, tL_payments_sendPaymentForm, (byte) 28));
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        gl.d3(new n68(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, (byte) 3));
                        break;
                    }
                } else {
                    vhc vhcVar = pVar2.d1;
                    if (vhcVar == null) {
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
                        pVar2.getMessagesController().Y3(updates, false);
                        gl.d3(new n68(pVar2, messageArr, b3));
                        break;
                    } else {
                        vhcVar.a((TLRPC.TL_payments_paymentResult) tLObject);
                        break;
                    }
                }
                break;
            case 6:
                gl.d3(new r17((p) obj2, tLObject, tL_error, (TL_account.getTmpPassword) obj, (byte) 17));
                break;
            case 7:
                sa8 sa8Var = (sa8) obj2;
                zeb zebVar = (zeb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    fg7.s1(sa8Var.x.s2).Y3((TLRPC.Updates) tLObject, false);
                }
                gl.d3(new ka8(zebVar, b5));
                break;
            case 8:
                gl.d3(new la8((mn8) obj2, (ln8) obj, tLObject, b2));
                break;
            case 9:
                zn8 zn8Var = (zn8) obj2;
                zn8Var.getClass();
                gl.d3(new r17(zn8Var, tL_error, tLObject, (TL_stars.updatePaidMessagesPrice) obj, (byte) 24));
                break;
            case 10:
                gl.d3(new r17((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 26));
                break;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                gl.d3(new yr8(privacySettingsActivity, (bqb) obj, b3));
                break;
            case 12:
                RectF rectF = ProfileActivity.Z6;
                gl.d3(new r17((ProfileActivity) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 29));
                break;
            case 13:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.getClass();
                gl.d3(new eu8((Object) profileActivity, (Object) tLObject, (Object) tL_error, obj, (byte) 0));
                break;
            case 14:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.Z6;
                profileActivity2.getClass();
                gl.d3(new eu8((e) profileActivity2, tL_error, tLObject, (String) obj, (byte) 2));
                break;
            case 15:
                gl.d3(new eu8(obj2, tLObject, obj, tL_error, (byte) 4));
                break;
            case 16:
                gl.d3(new la8(obj2, (Object) tL_error, obj, (byte) 15));
                break;
            case 17:
                gl.d3(new la8(obj2, (Object) tLObject, obj, (byte) 24));
                break;
            case 18:
                gl.d3(new sr9(obj2, (Object) tLObject, obj, (byte) 4));
                break;
            case 19:
                gl.d3(new sr9(obj2, (Object) tLObject, obj, (byte) 5));
                break;
            case 20:
                gl.d3(new eu8(obj2, tLObject, obj, tL_error, (byte) 13));
                break;
            case 21:
                oca ocaVar = (oca) obj2;
                mq1 mq1Var = (mq1) obj;
                if (tLObject == null) {
                    ocaVar.getClass();
                    break;
                } else {
                    ocaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    if (mq1Var != null) {
                        gl.d3(mq1Var);
                        break;
                    }
                }
                break;
            case 22:
                gl.d3(new sr9(obj2, tL_error, (TLObject) obj, (byte) 16));
                break;
            case 23:
                gl.d3(new sr9(obj2, tL_error, (TLObject) obj, (byte) 17));
                break;
            case 24:
                gl.d3(new eu8(obj2, (Object) tLObject, (Object) tL_error, obj, (byte) 22));
                break;
            case 25:
                gl.d3(new vba(obj2, obj, (byte) 6));
                break;
            case 26:
                rga rgaVar = (rga) obj2;
                rgaVar.getClass();
                gl.d3(new eu8((e) rgaVar, tL_error, tLObject, (String) obj, (byte) 23));
                break;
            case 27:
                gl.d3(new vba((jja) obj2, tLObject, (Context) obj));
                break;
            case 28:
                xza xzaVar = (xza) obj2;
                hd hdVar = (hd) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    fg7.s1(xzaVar.a).j4(tL_payments_uniqueStarGift.users, false);
                    fg7.s1(xzaVar.a).c4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        gl.d3(new vba((Object) xzaVar, (Object) tL_payments_uniqueStarGift, (byte) 26));
                        break;
                    }
                }
                gl.d3(new vba((Object) hdVar, (Object) tL_error, (byte) 27));
                break;
            default:
                gl.d3(new eu8(obj2, tLObject, obj, tL_error, (byte) 28));
                break;
        }
    }
}
