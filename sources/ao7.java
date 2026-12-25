// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_getTmpPassword;
import org.telegram.tlgen.TLMethod_channels_updatePaidMessagesPrice;
import org.telegram.tlgen.TLMethod_feed_setInterestCategories;
import org.telegram.tlgen.TLMethod_payments_sendPaymentForm;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ao7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 1;
        byte b2 = 26;
        byte b3 = 15;
        byte b4 = 16;
        byte b5 = 27;
        byte b6 = 28;
        switch (this.a) {
            case 0:
                cq7 cq7Var = (cq7) this.b;
                js2 js2Var = (js2) this.c;
                if (tL_error == null) {
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                    if (js2Var != null) {
                        cn.g3(js2Var);
                        break;
                    }
                }
                break;
            case 1:
                cn.g3(new gn7((hz7) this.b, tLObject, (fe5) this.c, b3));
                break;
            case 2:
                cn.g3(new gn7((o08) this.b, tLObject, (k08) this.c, b4));
                break;
            case 3:
                o08 o08Var = (o08) this.b;
                TLMethod_feed_setInterestCategories tLMethod_feed_setInterestCategories = (TLMethod_feed_setInterestCategories) this.c;
                o08Var.getClass();
                cn.g3(new gn7(o08Var, tLObject, tLMethod_feed_setInterestCategories, (byte) 17));
                break;
            case 4:
                ((cg8) this.b).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) this.c);
                break;
            case 5:
                cn.g3(new m98(this.b, (Object) tL_error, this.c, (byte) 4));
                break;
            case 6:
                p pVar = (p) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                pVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    cn.g3(new yh8(pVar, tL_error, tLObject2, b));
                    break;
                } else {
                    cn.g3(new t18(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, b2));
                    break;
                }
            case 7:
                p pVar2 = (p) this.b;
                TLMethod_payments_sendPaymentForm tLMethod_payments_sendPaymentForm = (TLMethod_payments_sendPaymentForm) this.c;
                if (tLObject == null) {
                    a52 a52Var = pVar2.i1;
                    if (a52Var == null || !((Boolean) a52Var.a(tL_error)).booleanValue()) {
                        cn.g3(new m98((Object) pVar2, (Object) tL_error, (Object) tLMethod_payments_sendPaymentForm, (byte) 7));
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        cn.g3(new t18(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, b6));
                        break;
                    }
                } else {
                    cxc cxcVar = pVar2.g1;
                    if (cxcVar == null) {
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
                        pVar2.getMessagesController().e4(updates, false);
                        cn.g3(new t18(pVar2, messageArr, b5));
                        break;
                    } else {
                        cxcVar.a((TLRPC.TL_payments_paymentResult) tLObject);
                        break;
                    }
                }
                break;
            case 8:
                cn.g3(new jb7((p) this.b, tLObject, tL_error, (TLMethod_account_getTmpPassword) this.c, (byte) 17));
                break;
            case 9:
                em8 em8Var = (em8) this.b;
                ysb ysbVar = (ysb) this.c;
                if (tLObject instanceof TLRPC.Updates) {
                    cq7.w1(em8Var.x.g2).e4((TLRPC.Updates) tLObject, false);
                }
                cn.g3(new xl8(ysbVar, (byte) 0));
                break;
            case 10:
                cn.g3(new m98(this.b, this.c, (Object) tLObject, (byte) 20));
                break;
            case 11:
                kz8 kz8Var = (kz8) this.b;
                TLMethod_channels_updatePaidMessagesPrice tLMethod_channels_updatePaidMessagesPrice = (TLMethod_channels_updatePaidMessagesPrice) this.c;
                kz8Var.getClass();
                cn.g3(new jb7(kz8Var, tL_error, tLObject, tLMethod_channels_updatePaidMessagesPrice, (byte) 24));
                break;
            case 12:
                cn.g3(new jb7((PrivacyControlActivity) this.b, tL_error, tLObject, (boolean[]) this.c, (byte) 26));
                break;
            case 13:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                a4c a4cVar = (a4c) this.c;
                privacySettingsActivity.getClass();
                cn.g3(new vk8(privacySettingsActivity, a4cVar, (byte) 29));
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                RectF rectF = ProfileActivity.o7;
                cn.g3(new jb7(profileActivity, tLObject, tL_username, tL_error, (byte) 29));
                break;
            case 15:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                int[] iArr = (int[]) this.c;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity2.getClass();
                cn.g3(new r59((Object) profileActivity2, (Object) tLObject, (Object) tL_error, (Object) iArr, (byte) 1));
                break;
            case 16:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                String str = (String) this.c;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity3.getClass();
                cn.g3(new jb7(profileActivity3, tL_error, tLObject, str, (byte) 28));
                break;
            case 17:
                cn.g3(new r59(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 4));
                break;
            case 18:
                cn.g3(new m98((dya) this.b, tL_error, (e) this.c, b2));
                break;
            case 19:
                cn.g3(new ig9((f8a) this.b, tLObject, (String) this.c, b3));
                break;
            case 20:
                cn.g3(new ig9((f8a) this.b, tLObject, (TLRPC.ChatFull) this.c, b4));
                break;
            case 21:
                cn.g3(new r59(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 13));
                break;
            case 22:
                epa epaVar = (epa) this.b;
                xs1 xs1Var = (xs1) this.c;
                if (tLObject == null) {
                    epaVar.getClass();
                    break;
                } else {
                    epaVar.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    if (xs1Var != null) {
                        cn.g3(xs1Var);
                        break;
                    }
                }
                break;
            case 23:
                cn.g3(new ig9((psa) this.b, tL_error, (TLRPC.TL_authorization) this.c, b5));
                break;
            case 24:
                cn.g3(new ig9((qsa) this.b, tL_error, (TLRPC.TL_authorization) this.c, b6));
                break;
            case 25:
                cn.g3(new r59(this.b, (Object) tLObject, (Object) tL_error, this.c, (byte) 22));
                break;
            case 26:
                rta rtaVar = (rta) this.b;
                String str2 = (String) this.c;
                rtaVar.getClass();
                cn.g3(new r59((r28) rtaVar, (TLObject) tL_error, (Object) tLObject, str2, (byte) 23));
                break;
            case 27:
                cn.g3(new yka(this.b, this.c, (byte) 9));
                break;
            case 28:
                cn.g3(new yka((jwa) this.b, tLObject, (Context) this.c));
                break;
            default:
                Utilities.d.b(new r59(this.b, (Object) tLObject, (Object) tL_error, this.c, (byte) 26));
                break;
        }
    }
}
