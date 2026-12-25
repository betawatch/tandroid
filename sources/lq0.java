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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ lq0(UserInfoActivity userInfoActivity, TLRPC.TL_error tL_error, TLMethod tLMethod, TL_account.TL_birthday tL_birthday, TLRPC.UserFull userFull, TLObject tLObject, int[] iArr, ArrayList arrayList) {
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
                rq0 rq0Var = (rq0) obj8;
                TLObject tLObject = (TLObject) obj3;
                List list = (List) obj6;
                bl0 bl0Var = (bl0) obj5;
                rq0 rq0Var2 = (rq0) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj;
                if (tL_error == null) {
                    if (tLObject != null) {
                        yk0.h().c(((c59) list.get(0)).c, new we0(bl0Var, rq0Var2, (byte) 2));
                        yk0.h().h = new cq0(rq0Var, (byte) 1);
                        yk0 h = yk0.h();
                        Activity parentActivity = eVar.getParentActivity();
                        k5 a = k5.a(yuc.w0);
                        zl2 zl2Var = new zl2(b5, z);
                        zl2Var.c0((c59) list.get(0));
                        h.k(parentActivity, a, tL_inputStorePaymentPremiumGiveaway, Collections.singletonList(zl2Var.C()));
                        break;
                    }
                } else {
                    rq0Var.a(tL_error);
                    break;
                }
                break;
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                cxc cxcVar = (cxc) obj8;
                TLObject tLObject2 = (TLObject) obj3;
                List list2 = (List) obj6;
                bl0 bl0Var2 = (bl0) obj5;
                cxc cxcVar2 = (cxc) obj4;
                e eVar2 = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj;
                if (tL_error2 == null) {
                    if (tLObject2 != null) {
                        yk0.h().c(((c59) list2.get(0)).c, new we0(bl0Var2, cxcVar2, (byte) 1));
                        yk0.h().h = new hq0(cxcVar, (byte) 2);
                        yk0 h2 = yk0.h();
                        Activity parentActivity2 = eVar2.getParentActivity();
                        k5 a2 = k5.a(yuc.w0);
                        zl2 zl2Var2 = new zl2(b5, z);
                        zl2Var2.c0((c59) list2.get(0));
                        h2.k(parentActivity2, a2, tL_inputStorePaymentPremiumGiftCode, Collections.singletonList(zl2Var2.C()));
                        break;
                    }
                } else {
                    cxcVar.a(tL_error2);
                    break;
                }
                break;
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                d81 d81Var = (d81) obj3;
                boolean[] zArr = (boolean[]) obj6;
                c cVar = (c) obj5;
                ImageView imageView = (ImageView) obj4;
                z6c z6cVar = (z6c) obj2;
                int[] iArr = (int[]) obj;
                if (!TextUtils.isEmpty(strArr[0].trim())) {
                    boolean z2 = zArr[0];
                    String str2 = strArr[0];
                    cVar.a(str2, new db2(str2, strArr, imageView, z6cVar, z2, iArr, d81Var, horizontalScrollView, zArr));
                    break;
                } else {
                    horizontalScrollView.setVisibility(8);
                    d81Var.setEnabled(false);
                    break;
                }
            case 3:
                bh5 bh5Var = (bh5) obj7;
                wg5 wg5Var = (wg5) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj3;
                String str3 = (String) obj6;
                byte[] bArr = (byte[]) obj5;
                String str4 = ((yg5) obj4).a;
                fe5 fe5Var = (fe5) obj2;
                ue5 ue5Var = (ue5) obj;
                if (!bh5Var.c(wg5Var, tonconnectsession, str3, bArr) || ((str = wg5Var.e.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    fe5Var.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    TLMethod_wallet_tonConnectRegisterKey tLMethod_wallet_tonConnectRegisterKey = new TLMethod_wallet_tonConnectRegisterKey();
                    tLMethod_wallet_tonConnectRegisterKey.session_id = tonconnectsession.id;
                    tLMethod_wallet_tonConnectRegisterKey.client_id = str4;
                    bh5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectRegisterKey, new oc((byte) 0), new ag5(bh5Var, fe5Var, ue5Var, tonconnectsession, str3, bArr, wg5Var));
                    break;
                }
                break;
            case 4:
                bh5 bh5Var2 = (bh5) obj7;
                ue5 ue5Var2 = (ue5) obj8;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj3;
                String str5 = (String) obj6;
                byte[] bArr2 = (byte[]) obj5;
                wg5 wg5Var2 = (wg5) obj4;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                fe5 fe5Var2 = (fe5) obj;
                bh5Var2.getClass();
                try {
                    cn.g3(new xn7((Object) bh5Var2, (Object) wg5Var2, (Object) tonconnectsession2, (Object) str5, (Object) bArr2, (Object) bh5.r(ue5Var2, tonconnectsession2, str5, bArr2, wg5Var2.a, wg5Var2.b, wg5Var2.d, tonconnectchallenge, bh5Var2.f.getCurrentTime()), (Object) fe5Var2, (byte) 9));
                    break;
                } catch (Exception e) {
                    cn.g3(new zf5(fe5Var2, bh5.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                bh5 bh5Var3 = (bh5) obj7;
                ue5 ue5Var3 = (ue5) obj8;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj3;
                String str6 = (String) obj6;
                byte[] bArr3 = (byte[]) obj5;
                JSONArray jSONArray = (JSONArray) obj4;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj2;
                cj2 cj2Var = (cj2) obj;
                bh5Var3.getClass();
                try {
                    cn.g3(new yf5(bh5Var3, str6, bArr3, tonconnectsession3, bh5.s(ue5Var3, tonconnectsession3, str6, bArr3, jSONArray, tL_urlAuthResultRequest.domain, null, null, bh5Var3.f.getCurrentTime()), cj2Var, ue5Var3, jSONArray, tL_urlAuthResultRequest));
                    break;
                } catch (Exception e2) {
                    cj2Var.a(null, bh5.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str7 = (String) obj6;
                bh5 bh5Var4 = ((c) obj8).g;
                cj6 cj6Var = new cj6((ij6) obj7, (String) obj, (byte) 1);
                bh5Var4.getClass();
                TLMethod_wallet_tonConnectCreateSession tLMethod_wallet_tonConnectCreateSession = new TLMethod_wallet_tonConnectCreateSession();
                tLMethod_wallet_tonConnectCreateSession.dapp_client_id = (String) obj3;
                tLMethod_wallet_tonConnectCreateSession.manifest_url = str7;
                bh5Var4.f.sendRequestTyped(tLMethod_wallet_tonConnectCreateSession, new oc((byte) 0), new bg5((Object) bh5Var4, (Object) cj6Var, obj5, (Object) str7, obj4, obj2, (byte) 0));
                break;
            case 7:
                av6 av6Var = (av6) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj3;
                Bundle bundle = (Bundle) obj6;
                String str8 = (String) obj5;
                z63 z63Var = (z63) obj4;
                TLRPC.TL_codeSettings tL_codeSettings = (TLRPC.TL_codeSettings) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                bv6 bv6Var = av6Var.m0;
                av6Var.Q = false;
                if (tL_error3 != null) {
                    String str9 = tL_error3.text;
                    if (str9 != null) {
                        if (str9.contains("SESSION_PASSWORD_NEEDED")) {
                            TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                            i3 = ((e) bv6Var).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(tLMethod_account_getPassword, new o34(av6Var, str8, (byte) 24), 10);
                        } else if (tL_error3.text.contains("PHONE_NUMBER_INVALID")) {
                            bv6.Q1(bv6Var, str8, z63Var, false);
                        } else if (tL_error3.text.contains("PHONE_PASSWORD_FLOOD")) {
                            bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131750605, "FloodWait"));
                        } else if (tL_error3.text.contains("PHONE_NUMBER_FLOOD")) {
                            bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131746851, "PhoneNumberFlood"));
                        } else if (tL_error3.text.contains("PHONE_NUMBER_BANNED")) {
                            bv6.Q1(bv6Var, str8, z63Var, true);
                        } else if (tL_error3.text.contains("PHONE_CODE_EMPTY") || tL_error3.text.contains("PHONE_CODE_INVALID")) {
                            bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131748825, null));
                        } else if (tL_error3.text.contains("PHONE_CODE_EXPIRED")) {
                            bv6Var.a2(0, true, null, true);
                            bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131751944, "CodeExpired"));
                        } else if (tL_error3.text.startsWith("FLOOD_WAIT")) {
                            bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131750605, "FloodWait"));
                        } else if ("SIM_STATUS_REQUIRED".equals(tL_error3.text) && tL_codeSettings.sim_status == null && bv6Var.J == 0) {
                            av6Var.a0 = str8;
                            cn.g3(new qu6(av6Var, b2));
                        } else {
                            if (tL_error3.text.startsWith("SIM_")) {
                                String str10 = tL_error3.text;
                                String f = an8.g().f("+" + str8);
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
                                        i2 = 2131744847;
                                        if (bv6Var.getParentActivity() != null) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bv6Var.getParentActivity());
                                            String M0 = uo6.M0(2131744865, r6);
                                            ef efVar = alertDialog$Builder.a;
                                            efVar.V = M0;
                                            efVar.X = cn.W2(uo6.a0(r6, r6, i2, f));
                                            alertDialog$Builder.j(uo6.M0(2131747396, r6), r6);
                                            bv6Var.showDialog(efVar);
                                        }
                                        hd9.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case 1:
                                        Activity parentActivity3 = bv6Var.getParentActivity();
                                        if (parentActivity3 != null) {
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity3);
                                            String M02 = uo6.M0(2131744865, null);
                                            ef efVar2 = alertDialog$Builder2.a;
                                            efVar2.V = M02;
                                            efVar2.X = cn.W2(uo6.a0(null, null, 2131744848, f));
                                            alertDialog$Builder2.j(uo6.M0(2131744867, null), new tu6(av6Var, parentActivity3, (byte) 2));
                                            alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                                            bv6Var.showDialog(efVar2);
                                        }
                                        hd9.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case 2:
                                        i2 = 2131744849;
                                        r6 = 0;
                                        if (bv6Var.getParentActivity() != null) {
                                        }
                                        hd9.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case 3:
                                        i2 = 2131744850;
                                        r6 = 0;
                                        if (bv6Var.getParentActivity() != null) {
                                        }
                                        hd9.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                }
                            }
                            if (tL_error3.code != -1000) {
                                i = ((e) bv6Var).currentAccount;
                                el.c0(i, tL_error3, bv6Var, tLMethod, (String) z63Var.d);
                            }
                        }
                    }
                } else if (tLObject3 instanceof TLRPC.TL_auth_sentCodeSuccess) {
                    TLRPC.auth_Authorization auth_authorization = ((TLRPC.TL_auth_sentCodeSuccess) tLObject3).authorization;
                    if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization;
                        bv6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                        if (tL_help_termsOfService != null) {
                            bv6Var.y0 = tL_help_termsOfService;
                        }
                        bv6Var.a2(5, true, bundle, false);
                    } else {
                        bv6Var.S1((TLRPC.TL_auth_authorization) auth_authorization, false);
                    }
                } else {
                    bv6Var.F1(bundle, (TLRPC.auth_SentCode) tLObject3, true);
                }
                if (!bv6Var.x0) {
                    bv6Var.O1(false, true);
                    break;
                }
                break;
            case 8:
                t48 notificationsController = ((qs7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().p4((ArrayList) obj5, true);
                notificationsController.getMessagesController().i4((ArrayList) obj4, true);
                notificationsController.getMessagesController().m4((ArrayList) obj2);
                t48.o0.b(new fz7((Object) notificationsController, obj3, obj8, obj6, (Object) values, (byte) 1));
                break;
            case 9:
                d18 d18Var = (d18) obj8;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                TLObject tLObject4 = (TLObject) obj3;
                TLObject tLObject5 = (TLObject) obj6;
                op1 op1Var = (op1) obj5;
                String str11 = (String) obj4;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                vv1 vv1Var = (vv1) obj;
                d18Var.getClass();
                if (tL_error4 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error4.text)) {
                    z = true;
                }
                if (tLObject4 == null && (tL_error4 != null || !(tLObject5 instanceof TLRPC.TL_boolTrue))) {
                    TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                    tLMethod_contacts_resolveUsername.username = str11;
                    vv1Var.b = new xx2(connectionsManager, connectionsManager.sendRequest(tLMethod_contacts_resolveUsername, new am1((Object) d18Var, (Object) op1Var, z, (byte) 12)), (byte) 3);
                    vv1Var.d();
                    break;
                } else {
                    op1Var.a(tLObject4, Boolean.valueOf(z));
                    break;
                }
            case 10:
                TLObject tLObject6 = (TLObject) obj3;
                c59 c59Var = (c59) obj8;
                bl0 bl0Var3 = (bl0) obj5;
                e55 e55Var = (e55) obj4;
                Activity activity = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj;
                List list3 = (List) obj6;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (!(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                    boolean z3 = tLObject6 instanceof TLRPC.TL_boolFalse;
                    Boolean bool = Boolean.FALSE;
                    if (!z3) {
                        e55Var.a(bool, tL_error5 != null ? tL_error5.text : "SERVER_ERROR");
                        break;
                    } else {
                        e55Var.a(bool, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    yk0.h().c(c59Var.c, new we0(bl0Var3, e55Var, b2));
                    yk0.h().h = new neb(e55Var, (byte) 2);
                    yk0 h3 = yk0.h();
                    k5 a3 = k5.a(yuc.w0);
                    zl2 zl2Var3 = new zl2(b5, z);
                    zl2Var3.c0((c59) list3.get(0));
                    h3.k(activity, a3, tL_inputStorePaymentStarsGift, Collections.singletonList(zl2Var3.C()));
                    break;
                }
            case 11:
                TLObject tLObject7 = (TLObject) obj3;
                c59 c59Var2 = (c59) obj8;
                bl0 bl0Var4 = (bl0) obj5;
                cj2 cj2Var2 = (cj2) obj4;
                Activity activity2 = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj;
                List list4 = (List) obj6;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj7;
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    boolean z4 = tLObject7 instanceof TLRPC.TL_boolFalse;
                    Boolean bool2 = Boolean.FALSE;
                    if (!z4) {
                        cj2Var2.a(bool2, tL_error6 != null ? tL_error6.text : "SERVER_ERROR");
                        break;
                    } else {
                        cj2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    yk0.h().c(c59Var2.c, new we0(bl0Var4, cj2Var2, b3));
                    yk0.h().h = new seb(cj2Var2, b4);
                    yk0 h4 = yk0.h();
                    k5 a4 = k5.a(yuc.w0);
                    zl2 zl2Var4 = new zl2(b5, z);
                    zl2Var4.c0((c59) list4.get(0));
                    h4.k(activity2, a4, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(zl2Var4.C()));
                    break;
                }
            default:
                ((UserInfoActivity) obj8).n0((TLRPC.TL_error) obj7, (TLMethod) obj6, (TL_account.TL_birthday) obj5, (TLRPC.UserFull) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj);
                break;
        }
    }

    public /* synthetic */ lq0(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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

    public /* synthetic */ lq0(TLObject tLObject, c59 c59Var, bl0 bl0Var, vwc vwcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = c59Var;
        this.e = bl0Var;
        this.n = vwcVar;
        this.f = activity;
        this.r = inputStorePaymentPurpose;
        this.d = list;
        this.b = tL_error;
    }

    public /* synthetic */ lq0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
