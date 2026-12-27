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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ iq0(UserInfoActivity userInfoActivity, TLRPC.TL_error tL_error, TLMethod tLMethod, TL_account.TL_birthday tL_birthday, TLRPC.UserFull userFull, TLObject tLObject, int[] iArr, ArrayList arrayList) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0379  */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.String, ve] */
    /* JADX WARN: Type inference failed for: r6v8 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        int i;
        String f;
        ?? r6;
        int i2;
        int i3;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 5;
        byte b4 = 3;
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
                oq0 oq0Var = (oq0) obj8;
                TLObject tLObject = (TLObject) obj3;
                List list = (List) obj6;
                yk0 yk0Var = (yk0) obj5;
                oq0 oq0Var2 = (oq0) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj;
                if (tL_error == null) {
                    if (tLObject != null) {
                        vk0.h().c(((x49) list.get(0)).c, new ue0(yk0Var, oq0Var2, (byte) 2));
                        vk0.h().h = new zp0(oq0Var, (byte) 1);
                        vk0 h = vk0.h();
                        Activity parentActivity = eVar.getParentActivity();
                        k5 a = k5.a(aee.w0);
                        rl2 rl2Var = new rl2((byte) 8, false);
                        rl2Var.c0((x49) list.get(0));
                        h.k(parentActivity, a, tL_inputStorePaymentPremiumGiveaway, Collections.singletonList(rl2Var.k()));
                        break;
                    }
                } else {
                    oq0Var.a(tL_error);
                    break;
                }
                break;
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                ege egeVar = (ege) obj8;
                TLObject tLObject2 = (TLObject) obj3;
                List list2 = (List) obj6;
                yk0 yk0Var2 = (yk0) obj5;
                ege egeVar2 = (ege) obj4;
                e eVar2 = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj;
                if (tL_error2 == null) {
                    if (tLObject2 != null) {
                        vk0.h().c(((x49) list2.get(0)).c, new ue0(yk0Var2, egeVar2, (byte) 1));
                        vk0.h().h = new eq0(egeVar, (byte) 2);
                        vk0 h2 = vk0.h();
                        Activity parentActivity2 = eVar2.getParentActivity();
                        k5 a2 = k5.a(aee.w0);
                        rl2 rl2Var2 = new rl2((byte) 8, false);
                        rl2Var2.c0((x49) list2.get(0));
                        h2.k(parentActivity2, a2, tL_inputStorePaymentPremiumGiftCode, Collections.singletonList(rl2Var2.k()));
                        break;
                    }
                } else {
                    egeVar.a(tL_error2);
                    break;
                }
                break;
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                y71 y71Var = (y71) obj3;
                boolean[] zArr = (boolean[]) obj6;
                d dVar = (d) obj5;
                ImageView imageView = (ImageView) obj4;
                bqd bqdVar = (bqd) obj2;
                int[] iArr = (int[]) obj;
                if (!TextUtils.isEmpty(strArr[0].trim())) {
                    boolean z2 = zArr[0];
                    String str2 = strArr[0];
                    dVar.a(str2, new xa2(str2, strArr, imageView, bqdVar, z2, iArr, y71Var, horizontalScrollView, zArr));
                    break;
                } else {
                    horizontalScrollView.setVisibility(8);
                    y71Var.setEnabled(false);
                    break;
                }
            case 3:
                ug5 ug5Var = (ug5) obj7;
                qg5 qg5Var = (qg5) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj3;
                String str3 = (String) obj6;
                byte[] bArr = (byte[]) obj5;
                String str4 = (String) ((jqa) obj4).b;
                de5 de5Var = (de5) obj2;
                qe5 qe5Var = (qe5) obj;
                if (!ug5Var.c(qg5Var, tonconnectsession, str3, bArr) || ((str = qg5Var.e.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    de5Var.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    kjd kjdVar = new kjd();
                    kjdVar.session_id = tonconnectsession.id;
                    kjdVar.client_id = str4;
                    ug5Var.f.sendRequestTyped(kjdVar, new oc((byte) 0), new vf5(ug5Var, de5Var, qe5Var, tonconnectsession, str3, bArr, qg5Var));
                    break;
                }
                break;
            case 4:
                ug5 ug5Var2 = (ug5) obj7;
                qe5 qe5Var2 = (qe5) obj8;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj3;
                String str5 = (String) obj6;
                byte[] bArr2 = (byte[]) obj5;
                qg5 qg5Var2 = (qg5) obj4;
                rpc rpcVar = (rpc) obj2;
                de5 de5Var2 = (de5) obj;
                ug5Var2.getClass();
                try {
                    an.h3(new mn7((Object) ug5Var2, (Object) qg5Var2, (Object) tonconnectsession2, (Object) str5, (Object) bArr2, (Object) ug5.r(qe5Var2, tonconnectsession2, str5, bArr2, qg5Var2.a, qg5Var2.b, qg5Var2.d, rpcVar, ug5Var2.f.getCurrentTime()), (Object) de5Var2, (byte) 10));
                    break;
                } catch (Exception e) {
                    an.h3(new uf5(de5Var2, ug5.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                ug5 ug5Var3 = (ug5) obj7;
                qe5 qe5Var3 = (qe5) obj8;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj3;
                String str6 = (String) obj6;
                byte[] bArr3 = (byte[]) obj5;
                JSONArray jSONArray = (JSONArray) obj4;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj2;
                ui2 ui2Var = (ui2) obj;
                ug5Var3.getClass();
                try {
                    an.h3(new tf5(ug5Var3, str6, bArr3, tonconnectsession3, ug5.s(qe5Var3, tonconnectsession3, str6, bArr3, jSONArray, tL_urlAuthResultRequest.domain, null, null, ug5Var3.f.getCurrentTime()), ui2Var, qe5Var3, jSONArray, tL_urlAuthResultRequest));
                    break;
                } catch (Exception e2) {
                    ui2Var.a(null, ug5.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str7 = (String) obj6;
                ug5 ug5Var4 = ((c) obj8).g;
                wi6 wi6Var = new wi6((cj6) obj7, (String) obj, (byte) 1);
                ug5Var4.getClass();
                gjd gjdVar = new gjd();
                gjdVar.dapp_client_id = (String) obj3;
                gjdVar.manifest_url = str7;
                ug5Var4.f.sendRequestTyped(gjdVar, new oc((byte) 0), new sf5(ug5Var4, wi6Var, (String) obj5, str7, (String) obj4, (String) obj2));
                break;
            case 7:
                uu6 uu6Var = (uu6) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj3;
                Bundle bundle = (Bundle) obj6;
                String str8 = (String) obj5;
                s63 s63Var = (s63) obj4;
                TLRPC.TL_codeSettings tL_codeSettings = (TLRPC.TL_codeSettings) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                vu6 vu6Var = uu6Var.m0;
                uu6Var.Q = false;
                if (tL_error3 != null) {
                    String str9 = tL_error3.text;
                    if (str9 != null) {
                        if (str9.contains("SESSION_PASSWORD_NEEDED")) {
                            hrc hrcVar = new hrc();
                            i3 = ((e) vu6Var).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(hrcVar, new k34(uu6Var, str8, (byte) 24), 10);
                        } else if (tL_error3.text.contains("PHONE_NUMBER_INVALID")) {
                            vu6.Q1(vu6Var, str8, s63Var, false);
                        } else if (tL_error3.text.contains("PHONE_PASSWORD_FLOOD")) {
                            vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131750605, "FloodWait"));
                        } else if (tL_error3.text.contains("PHONE_NUMBER_FLOOD")) {
                            vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131746851, "PhoneNumberFlood"));
                        } else if (tL_error3.text.contains("PHONE_NUMBER_BANNED")) {
                            vu6.Q1(vu6Var, str8, s63Var, true);
                        } else if (tL_error3.text.contains("PHONE_CODE_EMPTY") || tL_error3.text.contains("PHONE_CODE_INVALID")) {
                            vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131748825, null));
                        } else if (tL_error3.text.contains("PHONE_CODE_EXPIRED")) {
                            vu6Var.a2(0, true, null, true);
                            vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131751944, "CodeExpired"));
                        } else if (tL_error3.text.startsWith("FLOOD_WAIT")) {
                            vu6Var.P1(oo6.M0(2131745632, null), oo6.M0(2131750605, "FloodWait"));
                        } else if ("SIM_STATUS_REQUIRED".equals(tL_error3.text) && tL_codeSettings.sim_status == null && vu6Var.J == 0) {
                            uu6Var.a0 = str8;
                            an.h3(new lu6(uu6Var, b2));
                        } else {
                            if (tL_error3.text.startsWith("SIM_")) {
                                String str10 = tL_error3.text;
                                f = wm8.g().f("+" + str8);
                                str10.getClass();
                                switch (str10) {
                                    case "SIM_UNSUPPORTED":
                                        r6 = 0;
                                        i2 = 2131744847;
                                        if (vu6Var.getParentActivity() != null) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vu6Var.getParentActivity());
                                            String M0 = oo6.M0(2131744865, r6);
                                            df dfVar = alertDialog$Builder.a;
                                            dfVar.V = M0;
                                            dfVar.X = an.X2(oo6.a0(r6, r6, i2, f));
                                            alertDialog$Builder.j(oo6.M0(2131747396, r6), r6);
                                            vu6Var.showDialog(dfVar);
                                        }
                                        dd9.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case "SIM_PERMISSION_REQUIRED":
                                        Activity parentActivity3 = vu6Var.getParentActivity();
                                        if (parentActivity3 != null) {
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity3);
                                            String M02 = oo6.M0(2131744865, null);
                                            df dfVar2 = alertDialog$Builder2.a;
                                            dfVar2.V = M02;
                                            dfVar2.X = an.X2(oo6.a0(null, null, 2131744848, f));
                                            alertDialog$Builder2.j(oo6.M0(2131744867, null), new rt6(uu6Var, parentActivity3, b4));
                                            alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                                            vu6Var.showDialog(dfVar2);
                                        }
                                        dd9.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case "SIM_NUMBER_MISMATCH":
                                        i2 = 2131744849;
                                        r6 = 0;
                                        if (vu6Var.getParentActivity() != null) {
                                        }
                                        dd9.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case "SIM_NOT_PRESENT":
                                        i2 = 2131744850;
                                        r6 = 0;
                                        if (vu6Var.getParentActivity() != null) {
                                        }
                                        dd9.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                }
                            }
                            if (tL_error3.code != -1000) {
                                i = ((e) vu6Var).currentAccount;
                                dl.c0(i, tL_error3, vu6Var, tLMethod, (String) s63Var.d);
                            }
                        }
                    }
                } else if (tLObject3 instanceof TLRPC.TL_auth_sentCodeSuccess) {
                    TLRPC.auth_Authorization auth_authorization = ((TLRPC.TL_auth_sentCodeSuccess) tLObject3).authorization;
                    if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization;
                        vu6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                        if (tL_help_termsOfService != null) {
                            vu6Var.y0 = tL_help_termsOfService;
                        }
                        vu6Var.a2(5, true, bundle, false);
                    } else {
                        vu6Var.S1((TLRPC.TL_auth_authorization) auth_authorization, false);
                    }
                } else {
                    vu6Var.F1(bundle, (TLRPC.auth_SentCode) tLObject3, true);
                }
                if (!vu6Var.x0) {
                    vu6Var.O1(false, true);
                    break;
                }
                break;
            case 8:
                o48 notificationsController = ((ms7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().q4((ArrayList) obj5, true);
                notificationsController.getMessagesController().j4((ArrayList) obj4, true);
                notificationsController.getMessagesController().n4((ArrayList) obj2);
                o48.o0.b(new cs7(notificationsController, (ArrayList) obj3, (dv6) obj8, (ArrayList) obj6, values));
                break;
            case 9:
                y08 y08Var = (y08) obj8;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                TLObject tLObject4 = (TLObject) obj3;
                TLObject tLObject5 = (TLObject) obj6;
                jp1 jp1Var = (jp1) obj5;
                String str11 = (String) obj4;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                pv1 pv1Var = (pv1) obj;
                y08Var.getClass();
                if (tL_error4 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error4.text)) {
                    z = true;
                }
                if (tLObject4 == null && (tL_error4 != null || !(tLObject5 instanceof TLRPC.TL_boolTrue))) {
                    f0d f0dVar = new f0d();
                    f0dVar.username = str11;
                    pv1Var.b = new px2(connectionsManager, connectionsManager.sendRequest(f0dVar, new vl1((Object) y08Var, (Object) jp1Var, z, (byte) 12)), (byte) 3);
                    pv1Var.d();
                    break;
                } else {
                    jp1Var.a(tLObject4, Boolean.valueOf(z));
                    break;
                }
            case 10:
                TLObject tLObject6 = (TLObject) obj3;
                x49 x49Var = (x49) obj8;
                yk0 yk0Var3 = (yk0) obj5;
                a55 a55Var = (a55) obj4;
                Activity activity = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj;
                List list3 = (List) obj6;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (!(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                    boolean z3 = tLObject6 instanceof TLRPC.TL_boolFalse;
                    Boolean bool = Boolean.FALSE;
                    if (!z3) {
                        a55Var.a(bool, tL_error5 != null ? tL_error5.text : "SERVER_ERROR");
                        break;
                    } else {
                        a55Var.a(bool, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    vk0.h().c(x49Var.c, new ue0(yk0Var3, a55Var, b2));
                    vk0.h().h = new heb(a55Var, (byte) 2);
                    vk0 h3 = vk0.h();
                    k5 a3 = k5.a(aee.w0);
                    rl2 rl2Var3 = new rl2((byte) 8, false);
                    rl2Var3.c0((x49) list3.get(0));
                    h3.k(activity, a3, tL_inputStorePaymentStarsGift, Collections.singletonList(rl2Var3.k()));
                    break;
                }
            case 11:
                TLObject tLObject7 = (TLObject) obj3;
                x49 x49Var2 = (x49) obj8;
                yk0 yk0Var4 = (yk0) obj5;
                ui2 ui2Var2 = (ui2) obj4;
                Activity activity2 = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj;
                List list4 = (List) obj6;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj7;
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    boolean z4 = tLObject7 instanceof TLRPC.TL_boolFalse;
                    Boolean bool2 = Boolean.FALSE;
                    if (!z4) {
                        ui2Var2.a(bool2, tL_error6 != null ? tL_error6.text : "SERVER_ERROR");
                        break;
                    } else {
                        ui2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    vk0.h().c(x49Var2.c, new ue0(yk0Var4, ui2Var2, b3));
                    vk0.h().h = new meb(ui2Var2, b4);
                    vk0 h4 = vk0.h();
                    k5 a4 = k5.a(aee.w0);
                    rl2 rl2Var4 = new rl2((byte) 8, false);
                    rl2Var4.c0((x49) list4.get(0));
                    h4.k(activity2, a4, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(rl2Var4.k()));
                    break;
                }
            default:
                ((UserInfoActivity) obj8).o0((TLRPC.TL_error) obj7, (TLMethod) obj6, (TL_account.TL_birthday) obj5, (TLRPC.UserFull) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj);
                break;
        }
    }

    public /* synthetic */ iq0(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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

    public /* synthetic */ iq0(TLObject tLObject, x49 x49Var, yk0 yk0Var, xfe xfeVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = x49Var;
        this.e = yk0Var;
        this.n = xfeVar;
        this.f = activity;
        this.r = inputStorePaymentPurpose;
        this.d = list;
        this.b = tL_error;
    }

    public /* synthetic */ iq0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
