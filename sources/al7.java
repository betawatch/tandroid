// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_getTmpPassword;
import org.telegram.tlgen.TLMethod_channels_updatePaidMessagesPrice;
import org.telegram.tlgen.TLMethod_feed_setInterestCategories;
import org.telegram.tlgen.TLMethod_payments_sendPaymentForm;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class al7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ al7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 16;
        byte b3 = 17;
        byte b4 = 29;
        byte b5 = 1;
        byte b6 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                cn.g3(new yt6((byte) 26, obj2, obj, tLObject));
                break;
            case 1:
                pq7 pq7Var = (pq7) obj2;
                ls2 ls2Var = (ls2) obj;
                if (tL_error == null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    if (ls2Var != null) {
                        cn.g3(ls2Var);
                        break;
                    }
                }
                break;
            case 2:
                cn.g3(new vn7((vz7) obj2, tLObject, (je5) obj, (byte) 15));
                break;
            case 3:
                cn.g3(new vn7((c18) obj2, tLObject, (y08) obj, b2));
                break;
            case 4:
                c18 c18Var = (c18) obj2;
                c18Var.getClass();
                cn.g3(new vn7(c18Var, tLObject, (TLMethod_feed_setInterestCategories) obj, b3));
                break;
            case 5:
                ((ch8) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                break;
            case 6:
                cn.g3(new r98(obj2, (Object) tL_error, obj, (byte) 5));
                break;
            case 7:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    cn.g3(new yi8(pVar, tL_error, tLObject2, b5));
                    break;
                } else {
                    cn.g3(new d28(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, b4));
                    break;
                }
            case 8:
                p pVar2 = (p) obj2;
                TLMethod_payments_sendPaymentForm tLMethod_payments_sendPaymentForm = (TLMethod_payments_sendPaymentForm) obj;
                if (tLObject == null) {
                    c52 c52Var = pVar2.i1;
                    if (c52Var == null || !((Boolean) c52Var.a(tL_error)).booleanValue()) {
                        cn.g3(new r98((Object) pVar2, (Object) tL_error, (Object) tLMethod_payments_sendPaymentForm, (byte) 8));
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        cn.g3(new bj8(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, b5));
                        break;
                    }
                } else {
                    kyc kycVar = pVar2.g1;
                    if (kycVar == null) {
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
                        pVar2.getMessagesController().d4(updates, false);
                        cn.g3(new bj8(pVar2, messageArr, b6));
                        break;
                    } else {
                        kycVar.a((TLRPC.TL_payments_paymentResult) tLObject);
                        break;
                    }
                }
                break;
            case 9:
                cn.g3(new yb7((p) obj2, tLObject, tL_error, (TLMethod_account_getTmpPassword) obj, (byte) 17));
                break;
            case 10:
                en8 en8Var = (en8) obj2;
                wtb wtbVar = (wtb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    pq7.v1(en8Var.x.g2).d4((TLRPC.Updates) tLObject, false);
                }
                cn.g3(new xm8(wtbVar, (byte) 0));
                break;
            case 11:
                cn.g3(new r98(obj2, obj, (Object) tLObject, (byte) 21));
                break;
            case 12:
                j09 j09Var = (j09) obj2;
                j09Var.getClass();
                cn.g3(new yb7(j09Var, tL_error, tLObject, (TLMethod_channels_updatePaidMessagesPrice) obj, (byte) 24));
                break;
            case 13:
                cn.g3(new yb7((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 26));
                break;
            case 14:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                cn.g3(new l49(privacySettingsActivity, (g5c) obj, (byte) 2));
                break;
            case 15:
                RectF rectF = ProfileActivity.o7;
                cn.g3(new yb7((ProfileActivity) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 29));
                break;
            case 16:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getClass();
                cn.g3(new q69((Object) profileActivity, (Object) tLObject, (Object) tL_error, obj, (byte) 1));
                break;
            case 17:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity2.getClass();
                cn.g3(new yb7(profileActivity2, tL_error, tLObject, (String) obj, (byte) 28));
                break;
            case 18:
                cn.g3(new q69(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 4));
                break;
            case 19:
                cn.g3(new r98(obj2, (Object) tL_error, obj, (byte) 27));
                break;
            case 20:
                cn.g3(new dd9((f9a) obj2, tLObject, (String) obj, b2));
                break;
            case 21:
                cn.g3(new dd9((f9a) obj2, tLObject, (TLRPC.ChatFull) obj, b3));
                break;
            case 22:
                cn.g3(new q69(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 13));
                break;
            case 23:
                eqa eqaVar = (eqa) obj2;
                zs1 zs1Var = (zs1) obj;
                if (tLObject == null) {
                    eqaVar.getClass();
                    break;
                } else {
                    eqaVar.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    if (zs1Var != null) {
                        cn.g3(zs1Var);
                        break;
                    }
                }
                break;
            case 24:
                cn.g3(new dd9((pta) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 28));
                break;
            case 25:
                cn.g3(new dd9((qta) obj2, tL_error, (TLRPC.TL_authorization) obj, b4));
                break;
            case 26:
                cn.g3(new q69(obj2, (Object) tLObject, (Object) tL_error, obj, (byte) 22));
                break;
            case 27:
                rua ruaVar = (rua) obj2;
                ruaVar.getClass();
                cn.g3(new q69((f38) ruaVar, (TLObject) tL_error, (Object) tLObject, (String) obj, (byte) 23));
                break;
            case 28:
                cn.g3(new aha(obj2, obj, (byte) 13));
                break;
            default:
                cn.g3(new aha((jxa) obj2, tLObject, (Context) obj));
                break;
        }
    }
}
