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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ uo0(UserInfoActivity userInfoActivity, TLRPC.TL_error tL_error, TLMethod tLMethod, TL_account.TL_birthday tL_birthday, TLRPC.UserFull userFull, TLObject tLObject, int[] iArr, ArrayList arrayList) {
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
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02fa, code lost:
    
        if (r2.equals("SIM_NOT_PRESENT") == false) goto L102;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x037a  */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.String, vd] */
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
        byte b5 = 7;
        Object obj = this.r;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.n;
        Object obj5 = this.e;
        Object obj6 = this.d;
        Object obj7 = this.b;
        Object obj8 = this.h;
        boolean z = false;
        z = false;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj7;
                ap0 ap0Var = (ap0) obj8;
                TLObject tLObject = (TLObject) obj3;
                List list = (List) obj6;
                pj0 pj0Var = (pj0) obj5;
                ap0 ap0Var2 = (ap0) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj;
                if (tL_error == null) {
                    if (tLObject != null) {
                        mj0.h().c(((jz8) list.get(0)).c, new ld0(pj0Var, ap0Var2, (byte) 2));
                        mj0.h().h = new lo0(ap0Var, (byte) 1);
                        mj0 h = mj0.h();
                        Activity parentActivity = eVar.getParentActivity();
                        k5 a = k5.a(znc.t0);
                        a57 a57Var = new a57(b5, z);
                        a57Var.Y((jz8) list.get(0));
                        h.k(parentActivity, a, tL_inputStorePaymentPremiumGiveaway, Collections.singletonList(a57Var.c()));
                        break;
                    }
                } else {
                    ap0Var.a(tL_error);
                    break;
                }
                break;
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                cqc cqcVar = (cqc) obj8;
                TLObject tLObject2 = (TLObject) obj3;
                List list2 = (List) obj6;
                pj0 pj0Var2 = (pj0) obj5;
                cqc cqcVar2 = (cqc) obj4;
                e eVar2 = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj;
                if (tL_error2 == null) {
                    if (tLObject2 != null) {
                        mj0.h().c(((jz8) list2.get(0)).c, new ld0(pj0Var2, cqcVar2, (byte) 1));
                        mj0.h().h = new qo0(cqcVar, (byte) 2);
                        mj0 h2 = mj0.h();
                        Activity parentActivity2 = eVar2.getParentActivity();
                        k5 a2 = k5.a(znc.t0);
                        a57 a57Var2 = new a57(b5, z);
                        a57Var2.Y((jz8) list2.get(0));
                        h2.k(parentActivity2, a2, tL_inputStorePaymentPremiumGiftCode, Collections.singletonList(a57Var2.c()));
                        break;
                    }
                } else {
                    cqcVar.a(tL_error2);
                    break;
                }
                break;
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                l61 l61Var = (l61) obj3;
                boolean[] zArr = (boolean[]) obj6;
                c cVar = (c) obj5;
                ImageView imageView = (ImageView) obj4;
                k0c k0cVar = (k0c) obj2;
                int[] iArr = (int[]) obj;
                if (!TextUtils.isEmpty(strArr[0].trim())) {
                    boolean z2 = zArr[0];
                    String str2 = strArr[0];
                    cVar.a(str2, new a92(str2, strArr, imageView, k0cVar, z2, iArr, l61Var, horizontalScrollView, zArr));
                    break;
                } else {
                    horizontalScrollView.setVisibility(8);
                    l61Var.setEnabled(false);
                    break;
                }
            case 3:
                pb5 pb5Var = (pb5) obj7;
                kb5 kb5Var = (kb5) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj3;
                String str3 = (String) obj6;
                byte[] bArr = (byte[]) obj5;
                String str4 = ((mb5) obj4).a;
                w85 w85Var = (w85) obj2;
                j95 j95Var = (j95) obj;
                if (!pb5Var.c(kb5Var, tonconnectsession, str3, bArr) || ((str = kb5Var.e.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    w85Var.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    TLMethod_wallet_tonConnectRegisterKey tLMethod_wallet_tonConnectRegisterKey = new TLMethod_wallet_tonConnectRegisterKey();
                    tLMethod_wallet_tonConnectRegisterKey.session_id = tonconnectsession.id;
                    tLMethod_wallet_tonConnectRegisterKey.client_id = str4;
                    pb5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectRegisterKey, new tc(z ? (byte) 1 : (byte) 0), new na5(pb5Var, w85Var, j95Var, tonconnectsession, str3, bArr, kb5Var));
                    break;
                }
                break;
            case 4:
                pb5 pb5Var2 = (pb5) obj7;
                j95 j95Var2 = (j95) obj8;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj3;
                String str5 = (String) obj6;
                byte[] bArr2 = (byte[]) obj5;
                kb5 kb5Var2 = (kb5) obj4;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                w85 w85Var2 = (w85) obj;
                pb5Var2.getClass();
                try {
                    bm.g3(new li7((Object) pb5Var2, (Object) kb5Var2, (Object) tonconnectsession2, (Object) str5, (Object) bArr2, (Object) pb5.r(j95Var2, tonconnectsession2, str5, bArr2, kb5Var2.a, kb5Var2.b, kb5Var2.d, tonconnectchallenge, pb5Var2.f.getCurrentTime()), (Object) w85Var2, (byte) 9));
                    break;
                } catch (Exception e) {
                    bm.g3(new ma5(w85Var2, pb5.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                pb5 pb5Var3 = (pb5) obj7;
                j95 j95Var3 = (j95) obj8;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj3;
                String str6 = (String) obj6;
                byte[] bArr3 = (byte[]) obj5;
                JSONArray jSONArray = (JSONArray) obj4;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj2;
                xg2 xg2Var = (xg2) obj;
                pb5Var3.getClass();
                try {
                    bm.g3(new la5(pb5Var3, str6, bArr3, tonconnectsession3, pb5.s(j95Var3, tonconnectsession3, str6, bArr3, jSONArray, tL_urlAuthResultRequest.domain, null, null, pb5Var3.f.getCurrentTime()), xg2Var, j95Var3, jSONArray, tL_urlAuthResultRequest));
                    break;
                } catch (Exception e2) {
                    xg2Var.a(null, pb5.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str7 = (String) obj6;
                pb5 pb5Var4 = ((c) obj8).g;
                dd6 dd6Var = new dd6((jd6) obj7, (String) obj, (byte) 1);
                pb5Var4.getClass();
                TLMethod_wallet_tonConnectCreateSession tLMethod_wallet_tonConnectCreateSession = new TLMethod_wallet_tonConnectCreateSession();
                tLMethod_wallet_tonConnectCreateSession.dapp_client_id = (String) obj3;
                tLMethod_wallet_tonConnectCreateSession.manifest_url = str7;
                pb5Var4.f.sendRequestTyped(tLMethod_wallet_tonConnectCreateSession, new tc(z ? (byte) 1 : (byte) 0), new oa5((Object) pb5Var4, (Object) dd6Var, obj5, (Object) str7, obj4, obj2, (byte) 0));
                break;
            case 7:
                bp6 bp6Var = (bp6) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj3;
                Bundle bundle = (Bundle) obj6;
                String str8 = (String) obj5;
                ue3 ue3Var = (ue3) obj4;
                TLRPC.TL_codeSettings tL_codeSettings = (TLRPC.TL_codeSettings) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                cp6 cp6Var = bp6Var.j0;
                bp6Var.N = false;
                if (tL_error3 != null) {
                    String str9 = tL_error3.text;
                    if (str9 != null) {
                        if (str9.contains("SESSION_PASSWORD_NEEDED")) {
                            TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                            i3 = ((e) cp6Var).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(tLMethod_account_getPassword, new oz3(bp6Var, str8, (byte) 24), 10);
                        } else if (tL_error3.text.contains("PHONE_NUMBER_INVALID")) {
                            cp6.J1(cp6Var, str8, ue3Var, false);
                        } else if (tL_error3.text.contains("PHONE_PASSWORD_FLOOD")) {
                            cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131750638, "FloodWait"));
                        } else if (tL_error3.text.contains("PHONE_NUMBER_FLOOD")) {
                            cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131746879, "PhoneNumberFlood"));
                        } else if (tL_error3.text.contains("PHONE_NUMBER_BANNED")) {
                            cp6.J1(cp6Var, str8, ue3Var, true);
                        } else if (tL_error3.text.contains("PHONE_CODE_EMPTY") || tL_error3.text.contains("PHONE_CODE_INVALID")) {
                            cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131748855, null));
                        } else if (tL_error3.text.contains("PHONE_CODE_EXPIRED")) {
                            cp6Var.T1(0, true, null, true);
                            cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, "CodeExpired"));
                        } else if (tL_error3.text.startsWith("FLOOD_WAIT")) {
                            cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131750638, "FloodWait"));
                        } else if ("SIM_STATUS_REQUIRED".equals(tL_error3.text) && tL_codeSettings.sim_status == null && cp6Var.G == 0) {
                            bp6Var.U = str8;
                            bm.g3(new qo6(bp6Var, b2));
                        } else {
                            if (tL_error3.text.startsWith("SIM_")) {
                                String str10 = tL_error3.text;
                                String f = mh8.g().f("+" + str8);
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
                                        i2 = 2131744875;
                                        if (cp6Var.getParentActivity() != null) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cp6Var.getParentActivity());
                                            String M0 = wi6.M0(2131744893, r6);
                                            de deVar = alertDialog$Builder.a;
                                            deVar.S = M0;
                                            deVar.U = bm.W2(wi6.a0(r6, r6, i2, f));
                                            alertDialog$Builder.j(wi6.M0(2131747424, r6), r6);
                                            cp6Var.showDialog(deVar);
                                        }
                                        nu9.s(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case 1:
                                        Activity parentActivity3 = cp6Var.getParentActivity();
                                        if (parentActivity3 != null) {
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity3);
                                            String M02 = wi6.M0(2131744893, null);
                                            de deVar2 = alertDialog$Builder2.a;
                                            deVar2.S = M02;
                                            deVar2.U = bm.W2(wi6.a0(null, null, 2131744876, f));
                                            alertDialog$Builder2.j(wi6.M0(2131744895, null), new yo6(bp6Var, parentActivity3, z ? (byte) 1 : (byte) 0));
                                            alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                                            cp6Var.showDialog(deVar2);
                                        }
                                        nu9.s(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case 2:
                                        i2 = 2131744877;
                                        r6 = 0;
                                        if (cp6Var.getParentActivity() != null) {
                                        }
                                        nu9.s(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case 3:
                                        i2 = 2131744878;
                                        r6 = 0;
                                        if (cp6Var.getParentActivity() != null) {
                                        }
                                        nu9.s(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                }
                            }
                            if (tL_error3.code != -1000) {
                                i = ((e) cp6Var).currentAccount;
                                dk.c0(i, tL_error3, cp6Var, tLMethod, (String) ue3Var.d);
                            }
                        }
                    }
                } else if (tLObject3 instanceof TLRPC.TL_auth_sentCodeSuccess) {
                    TLRPC.auth_Authorization auth_authorization = ((TLRPC.TL_auth_sentCodeSuccess) tLObject3).authorization;
                    if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization;
                        cp6Var.s0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                        if (tL_help_termsOfService != null) {
                            cp6Var.v0 = tL_help_termsOfService;
                        }
                        cp6Var.T1(5, true, bundle, false);
                    } else {
                        cp6Var.L1((TLRPC.TL_auth_authorization) auth_authorization, false);
                    }
                } else {
                    cp6Var.y1(bundle, (TLRPC.auth_SentCode) tLObject3, true);
                }
                if (!cp6Var.u0) {
                    cp6Var.H1(false, true);
                    break;
                }
                break;
            case 8:
                vy7 notificationsController = ((en7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().m4((ArrayList) obj5, true);
                notificationsController.getMessagesController().f4((ArrayList) obj4, true);
                notificationsController.getMessagesController().j4((ArrayList) obj2);
                vy7.l0.b(new ht7((Object) notificationsController, obj3, obj8, obj6, (Object) values, (byte) 1));
                break;
            case 9:
                hv7 hv7Var = (hv7) obj8;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                TLObject tLObject4 = (TLObject) obj3;
                TLObject tLObject5 = (TLObject) obj6;
                tn1 tn1Var = (tn1) obj5;
                String str11 = (String) obj4;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                au1 au1Var = (au1) obj;
                hv7Var.getClass();
                if (tL_error4 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error4.text)) {
                    z = true;
                }
                if (tLObject4 == null && (tL_error4 != null || !(tLObject5 instanceof TLRPC.TL_boolTrue))) {
                    TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                    tLMethod_contacts_resolveUsername.username = str11;
                    au1Var.b = new ov2(connectionsManager, connectionsManager.sendRequest(tLMethod_contacts_resolveUsername, new fk1((Object) hv7Var, (Object) tn1Var, z, (byte) 12)), (byte) 3);
                    au1Var.d();
                    break;
                } else {
                    tn1Var.a(tLObject4, Boolean.valueOf(z));
                    break;
                }
            case 10:
                TLObject tLObject6 = (TLObject) obj3;
                jz8 jz8Var = (jz8) obj8;
                pj0 pj0Var3 = (pj0) obj5;
                f05 f05Var = (f05) obj4;
                Activity activity = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj;
                List list3 = (List) obj6;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (!(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                    boolean z3 = tLObject6 instanceof TLRPC.TL_boolFalse;
                    Boolean bool = Boolean.FALSE;
                    if (!z3) {
                        f05Var.a(bool, tL_error5 != null ? tL_error5.text : "SERVER_ERROR");
                        break;
                    } else {
                        f05Var.a(bool, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    mj0.h().c(jz8Var.c, new ld0(pj0Var3, f05Var, b2));
                    mj0.h().h = new p7b(f05Var, (byte) 2);
                    mj0 h3 = mj0.h();
                    k5 a3 = k5.a(znc.t0);
                    a57 a57Var3 = new a57(b5, z);
                    a57Var3.Y((jz8) list3.get(0));
                    h3.k(activity, a3, tL_inputStorePaymentStarsGift, Collections.singletonList(a57Var3.c()));
                    break;
                }
            case 11:
                TLObject tLObject7 = (TLObject) obj3;
                jz8 jz8Var2 = (jz8) obj8;
                pj0 pj0Var4 = (pj0) obj5;
                xg2 xg2Var2 = (xg2) obj4;
                Activity activity2 = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj;
                List list4 = (List) obj6;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj7;
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    boolean z4 = tLObject7 instanceof TLRPC.TL_boolFalse;
                    Boolean bool2 = Boolean.FALSE;
                    if (!z4) {
                        xg2Var2.a(bool2, tL_error6 != null ? tL_error6.text : "SERVER_ERROR");
                        break;
                    } else {
                        xg2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    mj0.h().c(jz8Var2.c, new ld0(pj0Var4, xg2Var2, b3));
                    mj0.h().h = new u7b(xg2Var2, b4);
                    mj0 h4 = mj0.h();
                    k5 a4 = k5.a(znc.t0);
                    a57 a57Var4 = new a57(b5, z);
                    a57Var4.Y((jz8) list4.get(0));
                    h4.k(activity2, a4, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(a57Var4.c()));
                    break;
                }
            default:
                ((UserInfoActivity) obj8).g0((TLRPC.TL_error) obj7, (TLMethod) obj6, (TL_account.TL_birthday) obj5, (TLRPC.UserFull) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj);
                break;
        }
    }

    public /* synthetic */ uo0(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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

    public /* synthetic */ uo0(TLObject tLObject, jz8 jz8Var, pj0 pj0Var, vpc vpcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = jz8Var;
        this.e = pj0Var;
        this.n = vpcVar;
        this.f = activity;
        this.r = inputStorePaymentPurpose;
        this.d = list;
        this.b = tL_error;
    }

    public /* synthetic */ uo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
