// default package

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;
import org.telegram.tlgen.TLMethod_wallet_tonConnectCreateSession;
import org.telegram.tlgen.TLMethod_wallet_tonConnectRegisterKey;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ mq0(UserInfoActivity userInfoActivity, TLRPC.TL_error tL_error, TLMethod tLMethod, TL_account.TL_birthday tL_birthday, TLRPC.UserFull userFull, TLObject tLObject, int[] iArr, ArrayList arrayList) {
        this.a = (byte) 12;
        this.h = userInfoActivity;
        this.b = tL_error;
        this.d = tLMethod;
        this.e = tL_birthday;
        this.n = userFull;
        this.c = tLObject;
        this.f = iArr;
        this.r = arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02fb, code lost:
    
        if (r2.equals("SIM_NOT_PRESENT") == false) goto L102;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x037c  */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.String, we] */
    /* JADX WARN: Type inference failed for: r6v8 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        int i;
        ?? r6;
        int i2;
        int i3;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 5;
        byte b4 = 3;
        byte b5 = 8;
        Object obj = this.r;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.n;
        Object obj5 = this.e;
        Object obj6 = this.d;
        Object obj7 = this.b;
        Object obj8 = this.h;
        boolean z = false;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj7;
                sq0 sq0Var = (sq0) obj8;
                TLObject tLObject = (TLObject) obj3;
                List list = (List) obj6;
                bl0 bl0Var = (bl0) obj5;
                sq0 sq0Var2 = (sq0) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj;
                if (tL_error == null) {
                    if (tLObject != null) {
                        yk0.h().c(((b69) list.get(0)).c, new we0(bl0Var, sq0Var2, (byte) 2));
                        yk0.h().h = new dq0(sq0Var, (byte) 1);
                        yk0 h = yk0.h();
                        Activity parentActivity = eVar.getParentActivity();
                        k5 a = k5.a(hwc.w0);
                        bm2 bm2Var = new bm2(b5, z);
                        bm2Var.c0((b69) list.get(0));
                        h.k(parentActivity, a, tL_inputStorePaymentPremiumGiveaway, Collections.singletonList(bm2Var.C()));
                        break;
                    }
                } else {
                    sq0Var.a(tL_error);
                    break;
                }
                break;
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                kyc kycVar = (kyc) obj8;
                TLObject tLObject2 = (TLObject) obj3;
                List list2 = (List) obj6;
                bl0 bl0Var2 = (bl0) obj5;
                kyc kycVar2 = (kyc) obj4;
                e eVar2 = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj;
                if (tL_error2 == null) {
                    if (tLObject2 != null) {
                        yk0.h().c(((b69) list2.get(0)).c, new we0(bl0Var2, kycVar2, (byte) 1));
                        yk0.h().h = new iq0(kycVar, (byte) 2);
                        yk0 h2 = yk0.h();
                        Activity parentActivity2 = eVar2.getParentActivity();
                        k5 a2 = k5.a(hwc.w0);
                        bm2 bm2Var2 = new bm2(b5, z);
                        bm2Var2.c0((b69) list2.get(0));
                        h2.k(parentActivity2, a2, tL_inputStorePaymentPremiumGiftCode, Collections.singletonList(bm2Var2.C()));
                        break;
                    }
                } else {
                    kycVar.a(tL_error2);
                    break;
                }
                break;
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                f81 f81Var = (f81) obj3;
                boolean[] zArr = (boolean[]) obj6;
                c cVar = (c) obj5;
                ImageView imageView = (ImageView) obj4;
                h8c h8cVar = (h8c) obj2;
                int[] iArr = (int[]) obj;
                if (!TextUtils.isEmpty(strArr[0].trim())) {
                    boolean z2 = zArr[0];
                    String str2 = strArr[0];
                    cVar.a(str2, new fb2(str2, strArr, imageView, h8cVar, z2, iArr, f81Var, horizontalScrollView, zArr));
                    break;
                } else {
                    horizontalScrollView.setVisibility(8);
                    f81Var.setEnabled(false);
                    break;
                }
            case 3:
                fh5 fh5Var = (fh5) obj7;
                ah5 ah5Var = (ah5) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj3;
                String str3 = (String) obj6;
                byte[] bArr = (byte[]) obj5;
                String str4 = ((ch5) obj4).a;
                je5 je5Var = (je5) obj2;
                ye5 ye5Var = (ye5) obj;
                if (!fh5Var.c(ah5Var, tonconnectsession, str3, bArr) || ((str = ah5Var.e.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    je5Var.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    TLMethod_wallet_tonConnectRegisterKey tLMethod_wallet_tonConnectRegisterKey = new TLMethod_wallet_tonConnectRegisterKey();
                    tLMethod_wallet_tonConnectRegisterKey.session_id = tonconnectsession.id;
                    tLMethod_wallet_tonConnectRegisterKey.client_id = str4;
                    fh5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectRegisterKey, new oc((byte) 0), new eg5(fh5Var, je5Var, ye5Var, tonconnectsession, str3, bArr, ah5Var));
                    break;
                }
                break;
            case 4:
                fh5 fh5Var2 = (fh5) obj7;
                ye5 ye5Var2 = (ye5) obj8;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj3;
                String str5 = (String) obj6;
                byte[] bArr2 = (byte[]) obj5;
                ah5 ah5Var2 = (ah5) obj4;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                je5 je5Var2 = (je5) obj;
                fh5Var2.getClass();
                try {
                    cn.g3(new lo7((Object) fh5Var2, (Object) ah5Var2, (Object) tonconnectsession2, (Object) str5, (Object) bArr2, (Object) fh5.r(ye5Var2, tonconnectsession2, str5, bArr2, ah5Var2.a, ah5Var2.b, ah5Var2.d, tonconnectchallenge, fh5Var2.f.getCurrentTime()), (Object) je5Var2, (byte) 9));
                    break;
                } catch (Exception e) {
                    cn.g3(new dg5(je5Var2, fh5.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                fh5 fh5Var3 = (fh5) obj7;
                ye5 ye5Var3 = (ye5) obj8;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj3;
                String str6 = (String) obj6;
                byte[] bArr3 = (byte[]) obj5;
                JSONArray jSONArray = (JSONArray) obj4;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj2;
                ej2 ej2Var = (ej2) obj;
                fh5Var3.getClass();
                try {
                    cn.g3(new cg5(fh5Var3, str6, bArr3, tonconnectsession3, fh5.s(ye5Var3, tonconnectsession3, str6, bArr3, jSONArray, tL_urlAuthResultRequest.domain, null, null, fh5Var3.f.getCurrentTime()), ej2Var, ye5Var3, jSONArray, tL_urlAuthResultRequest));
                    break;
                } catch (Exception e2) {
                    ej2Var.a(null, fh5.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str7 = (String) obj6;
                fh5 fh5Var4 = ((c) obj8).g;
                ej6 ej6Var = new ej6((kj6) obj7, (String) obj, (byte) 1);
                fh5Var4.getClass();
                TLMethod_wallet_tonConnectCreateSession tLMethod_wallet_tonConnectCreateSession = new TLMethod_wallet_tonConnectCreateSession();
                tLMethod_wallet_tonConnectCreateSession.dapp_client_id = (String) obj3;
                tLMethod_wallet_tonConnectCreateSession.manifest_url = str7;
                fh5Var4.f.sendRequestTyped(tLMethod_wallet_tonConnectCreateSession, new oc((byte) 0), new fg5((Object) fh5Var4, (Object) ej6Var, obj5, (Object) str7, obj4, obj2, (byte) 0));
                break;
            case 7:
                dv6 dv6Var = (dv6) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj3;
                Bundle bundle = (Bundle) obj6;
                String str8 = (String) obj5;
                b73 b73Var = (b73) obj4;
                TLRPC.TL_codeSettings tL_codeSettings = (TLRPC.TL_codeSettings) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                ev6 ev6Var = dv6Var.m0;
                dv6Var.Q = false;
                if (tL_error3 != null) {
                    String str9 = tL_error3.text;
                    if (str9 != null) {
                        if (str9.contains("SESSION_PASSWORD_NEEDED")) {
                            TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                            i3 = ((e) ev6Var).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(tLMethod_account_getPassword, new q34(dv6Var, str8, (byte) 24), 10);
                        } else if (tL_error3.text.contains("PHONE_NUMBER_INVALID")) {
                            ev6.Q1(ev6Var, str8, b73Var, false);
                        } else if (tL_error3.text.contains("PHONE_PASSWORD_FLOOD")) {
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131750605, "FloodWait"));
                        } else if (tL_error3.text.contains("PHONE_NUMBER_FLOOD")) {
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131746848, "PhoneNumberFlood"));
                        } else if (tL_error3.text.contains("PHONE_NUMBER_BANNED")) {
                            ev6.Q1(ev6Var, str8, b73Var, true);
                        } else if (tL_error3.text.contains("PHONE_CODE_EMPTY") || tL_error3.text.contains("PHONE_CODE_INVALID")) {
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131748822, null));
                        } else if (tL_error3.text.contains("PHONE_CODE_EXPIRED")) {
                            ev6Var.a2(0, true, null, true);
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, "CodeExpired"));
                        } else if (tL_error3.text.startsWith("FLOOD_WAIT")) {
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131750605, "FloodWait"));
                        } else if ("SIM_STATUS_REQUIRED".equals(tL_error3.text) && tL_codeSettings.sim_status == null && ev6Var.J == 0) {
                            dv6Var.a0 = str8;
                            cn.g3(new tu6(dv6Var, b2));
                        } else {
                            if (tL_error3.text.startsWith("SIM_")) {
                                String str10 = tL_error3.text;
                                String f = ao8.g().f("+" + str8);
                                str10.getClass();
                                switch (str10.hashCode()) {
                                    case -1510933875:
                                        if (str10.equals("SIM_UNSUPPORTED")) {
                                            b4 = 0;
                                            break;
                                        }
                                        b4 = -1;
                                        break;
                                    case -145915769:
                                        if (str10.equals("SIM_PERMISSION_REQUIRED")) {
                                            b4 = 1;
                                            break;
                                        }
                                        b4 = -1;
                                        break;
                                    case 431181436:
                                        if (str10.equals("SIM_NUMBER_MISMATCH")) {
                                            b4 = 2;
                                            break;
                                        }
                                        b4 = -1;
                                        break;
                                    case 770096007:
                                        break;
                                    default:
                                        b4 = -1;
                                        break;
                                }
                                switch (b4) {
                                    case 0:
                                        r6 = 0;
                                        i2 = 2131744844;
                                        if (ev6Var.getParentActivity() != null) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ev6Var.getParentActivity());
                                            String M0 = xo6.M0(2131744862, r6);
                                            ef efVar = alertDialog$Builder.a;
                                            efVar.V = M0;
                                            efVar.X = cn.W2(xo6.a0(r6, r6, i2, f));
                                            alertDialog$Builder.j(xo6.M0(2131747393, r6), r6);
                                            ev6Var.showDialog(efVar);
                                        }
                                        dg9.s(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case 1:
                                        Activity parentActivity3 = ev6Var.getParentActivity();
                                        if (parentActivity3 != null) {
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity3);
                                            String M02 = xo6.M0(2131744862, null);
                                            ef efVar2 = alertDialog$Builder2.a;
                                            efVar2.V = M02;
                                            efVar2.X = cn.W2(xo6.a0(null, null, 2131744845, f));
                                            alertDialog$Builder2.j(xo6.M0(2131744864, null), new wu6(dv6Var, parentActivity3, (byte) 2));
                                            alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                                            ev6Var.showDialog(efVar2);
                                        }
                                        dg9.s(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case 2:
                                        i2 = 2131744846;
                                        r6 = 0;
                                        if (ev6Var.getParentActivity() != null) {
                                        }
                                        dg9.s(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case 3:
                                        i2 = 2131744847;
                                        r6 = 0;
                                        if (ev6Var.getParentActivity() != null) {
                                        }
                                        dg9.s(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                }
                            }
                            if (tL_error3.code != -1000) {
                                i = ((e) ev6Var).currentAccount;
                                el.c0(i, tL_error3, ev6Var, tLMethod, (String) b73Var.d);
                            }
                        }
                    }
                } else if (tLObject3 instanceof TLRPC.TL_auth_sentCodeSuccess) {
                    TLRPC.auth_Authorization auth_authorization = ((TLRPC.TL_auth_sentCodeSuccess) tLObject3).authorization;
                    if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization;
                        ev6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                        if (tL_help_termsOfService != null) {
                            ev6Var.y0 = tL_help_termsOfService;
                        }
                        ev6Var.a2(5, true, bundle, false);
                    } else {
                        ev6Var.S1((TLRPC.TL_auth_authorization) auth_authorization, false);
                    }
                } else {
                    ev6Var.F1(bundle, (TLRPC.auth_SentCode) tLObject3, true);
                }
                if (!ev6Var.x0) {
                    ev6Var.O1(false, true);
                    break;
                }
                break;
            case 8:
                h58 notificationsController = ((et7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().o4((ArrayList) obj5, true);
                notificationsController.getMessagesController().h4((ArrayList) obj4, true);
                notificationsController.getMessagesController().l4((ArrayList) obj2);
                h58.o0.b(new tz7((Object) notificationsController, obj3, obj8, obj6, (Object) values, (byte) 1));
                break;
            case 9:
                r18 r18Var = (r18) obj8;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                TLObject tLObject4 = (TLObject) obj3;
                TLObject tLObject5 = (TLObject) obj6;
                qp1 qp1Var = (qp1) obj5;
                String str11 = (String) obj4;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                xv1 xv1Var = (xv1) obj;
                r18Var.getClass();
                if (tL_error4 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error4.text)) {
                    z = true;
                }
                if (tLObject4 == null && (tL_error4 != null || !(tLObject5 instanceof TLRPC.TL_boolTrue))) {
                    TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                    tLMethod_contacts_resolveUsername.username = str11;
                    xv1Var.b = new zx2(connectionsManager, connectionsManager.sendRequest(tLMethod_contacts_resolveUsername, new cm1((Object) r18Var, (Object) qp1Var, z, (byte) 12)), (byte) 3);
                    xv1Var.d();
                    break;
                } else {
                    qp1Var.a(tLObject4, Boolean.valueOf(z));
                    break;
                }
            case 10:
                TLObject tLObject6 = (TLObject) obj3;
                b69 b69Var = (b69) obj8;
                bl0 bl0Var3 = (bl0) obj5;
                g55 g55Var = (g55) obj4;
                Activity activity = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj;
                List list3 = (List) obj6;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (!(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                    boolean z3 = tLObject6 instanceof TLRPC.TL_boolFalse;
                    Boolean bool = Boolean.FALSE;
                    if (!z3) {
                        g55Var.a(bool, tL_error5 != null ? tL_error5.text : "SERVER_ERROR");
                        break;
                    } else {
                        g55Var.a(bool, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    yk0.h().c(b69Var.c, new we0(bl0Var3, g55Var, b2));
                    yk0.h().h = new mfb(g55Var, (byte) 2);
                    yk0 h3 = yk0.h();
                    k5 a3 = k5.a(hwc.w0);
                    bm2 bm2Var3 = new bm2(b5, z);
                    bm2Var3.c0((b69) list3.get(0));
                    h3.k(activity, a3, tL_inputStorePaymentStarsGift, Collections.singletonList(bm2Var3.C()));
                    break;
                }
            case 11:
                TLObject tLObject7 = (TLObject) obj3;
                b69 b69Var2 = (b69) obj8;
                bl0 bl0Var4 = (bl0) obj5;
                ej2 ej2Var2 = (ej2) obj4;
                Activity activity2 = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj;
                List list4 = (List) obj6;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj7;
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    boolean z4 = tLObject7 instanceof TLRPC.TL_boolFalse;
                    Boolean bool2 = Boolean.FALSE;
                    if (!z4) {
                        ej2Var2.a(bool2, tL_error6 != null ? tL_error6.text : "SERVER_ERROR");
                        break;
                    } else {
                        ej2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    yk0.h().c(b69Var2.c, new we0(bl0Var4, ej2Var2, b3));
                    yk0.h().h = new rfb(ej2Var2, b4);
                    yk0 h4 = yk0.h();
                    k5 a4 = k5.a(hwc.w0);
                    bm2 bm2Var4 = new bm2(b5, z);
                    bm2Var4.c0((b69) list4.get(0));
                    h4.k(activity2, a4, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(bm2Var4.C()));
                    break;
                }
            default:
                ((UserInfoActivity) obj8).n0((TLRPC.TL_error) obj7, (TLMethod) obj6, (TL_account.TL_birthday) obj5, (TLRPC.UserFull) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj);
                break;
        }
    }

    public /* synthetic */ mq0(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.h = obj;
        this.b = tL_error;
        this.c = tLObject;
        this.d = obj2;
        this.e = obj3;
        this.n = obj4;
        this.f = obj5;
        this.r = obj6;
    }

    public /* synthetic */ mq0(TLObject tLObject, b69 b69Var, bl0 bl0Var, dyc dycVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = b69Var;
        this.e = bl0Var;
        this.n = dycVar;
        this.f = activity;
        this.r = inputStorePaymentPurpose;
        this.d = list;
        this.b = tL_error;
    }

    public /* synthetic */ mq0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.a = b;
        this.b = obj;
        this.h = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
        this.n = obj6;
        this.f = obj7;
        this.r = obj8;
    }
}
