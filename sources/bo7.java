// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bo7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 9;
        byte b3 = 5;
        byte b4 = 25;
        byte b5 = 1;
        byte b6 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                hl.d3(new qf7((eo7) obj2, tLObject, (c55) obj, b2));
                break;
            case 1:
                ep7 ep7Var = (ep7) obj2;
                ep7Var.getClass();
                hl.d3(new qf7((Object) ep7Var, (Object) tLObject, obj, (byte) 10));
                break;
            case 2:
                ((n38) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                break;
            case 3:
                hl.d3(new qf7((c48) obj2, tL_error, (TL_account.verifyPhone) obj, b4));
                break;
            case 4:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    hl.d3(new h58(pVar, tL_error, tLObject2, b5));
                    break;
                } else {
                    hl.d3(new i58(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, b5));
                    break;
                }
            case 5:
                p pVar2 = (p) obj2;
                TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = (TLRPC.TL_payments_sendPaymentForm) obj;
                if (tLObject == null) {
                    u12 u12Var = pVar2.f1;
                    if (u12Var == null || !((Boolean) u12Var.a(tL_error)).booleanValue()) {
                        hl.d3(new qf7((Object) pVar2, (Object) tL_error, (Object) tL_payments_sendPaymentForm, (byte) 28));
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        hl.d3(new i58(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, (byte) 3));
                        break;
                    }
                } else {
                    ngc ngcVar = pVar2.d1;
                    if (ngcVar == null) {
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
                        hl.d3(new i58(pVar2, messageArr, (byte) 2));
                        break;
                    } else {
                        ngcVar.a((TLRPC.TL_payments_paymentResult) tLObject);
                        break;
                    }
                }
                break;
            case 6:
                hl.d3(new t07((p) obj2, tLObject, tL_error, (TL_account.getTmpPassword) obj, (byte) 17));
                break;
            case 7:
                o98 o98Var = (o98) obj2;
                udb udbVar = (udb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    ef7.s1(o98Var.x.s2).Y3((TLRPC.Updates) tLObject, false);
                }
                hl.d3(new g98(udbVar, b6));
                break;
            case 8:
                hl.d3(new h98((gm8) obj2, (fm8) obj, tLObject, b2));
                break;
            case 9:
                tm8 tm8Var = (tm8) obj2;
                tm8Var.getClass();
                hl.d3(new t07(tm8Var, tL_error, tLObject, (TL_stars.updatePaidMessagesPrice) obj, (byte) 24));
                break;
            case 10:
                hl.d3(new t07((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 26));
                break;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                hl.d3(new er8(privacySettingsActivity, (tob) obj, b5));
                break;
            case 12:
                RectF rectF = ProfileActivity.Z6;
                hl.d3(new t07((ProfileActivity) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 29));
                break;
            case 13:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.getClass();
                hl.d3(new at8((Object) profileActivity, (Object) tLObject, (Object) tL_error, obj, (byte) 0));
                break;
            case 14:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.Z6;
                profileActivity2.getClass();
                hl.d3(new at8((e) profileActivity2, tL_error, tLObject, (String) obj, (byte) 2));
                break;
            case 15:
                hl.d3(new at8(obj2, tLObject, obj, tL_error, (byte) 4));
                break;
            case 16:
                hl.d3(new h98(obj2, (Object) tL_error, obj, (byte) 15));
                break;
            case 17:
                hl.d3(new h98(obj2, (Object) tLObject, obj, (byte) 24));
                break;
            case 18:
                hl.d3(new oq9(obj2, (Object) tLObject, obj, (byte) 4));
                break;
            case 19:
                hl.d3(new oq9((vu9) obj2, tLObject, (TLRPC.ChatFull) obj, b3));
                break;
            case 20:
                hl.d3(new at8(obj2, tLObject, obj, tL_error, (byte) 13));
                break;
            case 21:
                kba kbaVar = (kba) obj2;
                aq1 aq1Var = (aq1) obj;
                if (tLObject == null) {
                    kbaVar.getClass();
                    break;
                } else {
                    kbaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    if (aq1Var != null) {
                        hl.d3(aq1Var);
                        break;
                    }
                }
                break;
            case 22:
                hl.d3(new oq9(obj2, tL_error, (TLObject) obj, (byte) 16));
                break;
            case 23:
                hl.d3(new oq9(obj2, tL_error, (TLObject) obj, (byte) 17));
                break;
            case 24:
                hl.d3(new at8(obj2, (Object) tLObject, (Object) tL_error, obj, (byte) 22));
                break;
            case 25:
                hl.d3(new yaa((mfa) obj2, (TLRPC.TL_attachMenuBot) obj, b3));
                break;
            case 26:
                mfa mfaVar = (mfa) obj2;
                mfaVar.getClass();
                hl.d3(new at8((e) mfaVar, tL_error, tLObject, (String) obj, (byte) 23));
                break;
            case 27:
                hl.d3(new yaa((dia) obj2, tLObject, (Context) obj));
                break;
            case 28:
                sya syaVar = (sya) obj2;
                id idVar = (id) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    ef7.s1(syaVar.a).j4(tL_payments_uniqueStarGift.users, false);
                    ef7.s1(syaVar.a).c4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        hl.d3(new yaa(syaVar, tL_payments_uniqueStarGift, b4));
                        break;
                    }
                }
                hl.d3(new yaa((Object) idVar, (Object) tL_error, (byte) 26));
                break;
            default:
                hl.d3(new at8(obj2, tLObject, obj, tL_error, (byte) 28));
                break;
        }
    }
}
