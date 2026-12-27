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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                        vk0.h().c(((w59) list.get(0)).c, new ue0(yk0Var, oq0Var2, (byte) 2));
                        vk0.h().h = new zp0(oq0Var, (byte) 1);
                        vk0 h = vk0.h();
                        Activity parentActivity = eVar.getParentActivity();
                        k5 a = k5.a(mfe.w0);
                        sl2 sl2Var = new sl2((byte) 8, false);
                        sl2Var.c0((w59) list.get(0));
                        h.k(parentActivity, a, tL_inputStorePaymentPremiumGiveaway, Collections.singletonList(sl2Var.k()));
                        break;
                    }
                } else {
                    oq0Var.a(tL_error);
                    break;
                }
                break;
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                qhe qheVar = (qhe) obj8;
                TLObject tLObject2 = (TLObject) obj3;
                List list2 = (List) obj6;
                yk0 yk0Var2 = (yk0) obj5;
                qhe qheVar2 = (qhe) obj4;
                e eVar2 = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj;
                if (tL_error2 == null) {
                    if (tLObject2 != null) {
                        vk0.h().c(((w59) list2.get(0)).c, new ue0(yk0Var2, qheVar2, (byte) 1));
                        vk0.h().h = new eq0(qheVar, (byte) 2);
                        vk0 h2 = vk0.h();
                        Activity parentActivity2 = eVar2.getParentActivity();
                        k5 a2 = k5.a(mfe.w0);
                        sl2 sl2Var2 = new sl2((byte) 8, false);
                        sl2Var2.c0((w59) list2.get(0));
                        h2.k(parentActivity2, a2, tL_inputStorePaymentPremiumGiftCode, Collections.singletonList(sl2Var2.k()));
                        break;
                    }
                } else {
                    qheVar.a(tL_error2);
                    break;
                }
                break;
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                z71 z71Var = (z71) obj3;
                boolean[] zArr = (boolean[]) obj6;
                d dVar = (d) obj5;
                ImageView imageView = (ImageView) obj4;
                krd krdVar = (krd) obj2;
                int[] iArr = (int[]) obj;
                if (!TextUtils.isEmpty(strArr[0].trim())) {
                    boolean z2 = zArr[0];
                    String str2 = strArr[0];
                    dVar.a(str2, new ya2(str2, strArr, imageView, krdVar, z2, iArr, z71Var, horizontalScrollView, zArr));
                    break;
                } else {
                    horizontalScrollView.setVisibility(8);
                    z71Var.setEnabled(false);
                    break;
                }
            case 3:
                wg5 wg5Var = (wg5) obj7;
                sg5 sg5Var = (sg5) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj3;
                String str3 = (String) obj6;
                byte[] bArr = (byte[]) obj5;
                String str4 = (String) ((ira) obj4).b;
                ee5 ee5Var = (ee5) obj2;
                re5 re5Var = (re5) obj;
                if (!wg5Var.c(sg5Var, tonconnectsession, str3, bArr) || ((str = sg5Var.e.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    ee5Var.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    ukd ukdVar = new ukd();
                    ukdVar.session_id = tonconnectsession.id;
                    ukdVar.client_id = str4;
                    wg5Var.f.sendRequestTyped(ukdVar, new oc((byte) 0), new xf5(wg5Var, ee5Var, re5Var, tonconnectsession, str3, bArr, sg5Var));
                    break;
                }
                break;
            case 4:
                wg5 wg5Var2 = (wg5) obj7;
                re5 re5Var2 = (re5) obj8;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj3;
                String str5 = (String) obj6;
                byte[] bArr2 = (byte[]) obj5;
                sg5 sg5Var2 = (sg5) obj4;
                zqc zqcVar = (zqc) obj2;
                ee5 ee5Var2 = (ee5) obj;
                wg5Var2.getClass();
                try {
                    an.h3(new bo7((Object) wg5Var2, (Object) sg5Var2, (Object) tonconnectsession2, (Object) str5, (Object) bArr2, (Object) wg5.r(re5Var2, tonconnectsession2, str5, bArr2, sg5Var2.a, sg5Var2.b, sg5Var2.d, zqcVar, wg5Var2.f.getCurrentTime()), (Object) ee5Var2, (byte) 10));
                    break;
                } catch (Exception e) {
                    an.h3(new wf5(ee5Var2, wg5.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                wg5 wg5Var3 = (wg5) obj7;
                re5 re5Var3 = (re5) obj8;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj3;
                String str6 = (String) obj6;
                byte[] bArr3 = (byte[]) obj5;
                JSONArray jSONArray = (JSONArray) obj4;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj2;
                vi2 vi2Var = (vi2) obj;
                wg5Var3.getClass();
                try {
                    an.h3(new vf5(wg5Var3, str6, bArr3, tonconnectsession3, wg5.s(re5Var3, tonconnectsession3, str6, bArr3, jSONArray, tL_urlAuthResultRequest.domain, null, null, wg5Var3.f.getCurrentTime()), vi2Var, re5Var3, jSONArray, tL_urlAuthResultRequest));
                    break;
                } catch (Exception e2) {
                    vi2Var.a(null, wg5.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str7 = (String) obj6;
                wg5 wg5Var4 = ((c) obj8).g;
                yi6 yi6Var = new yi6((ej6) obj7, (String) obj, (byte) 1);
                wg5Var4.getClass();
                qkd qkdVar = new qkd();
                qkdVar.dapp_client_id = (String) obj3;
                qkdVar.manifest_url = str7;
                wg5Var4.f.sendRequestTyped(qkdVar, new oc((byte) 0), new uf5(wg5Var4, yi6Var, (String) obj5, str7, (String) obj4, (String) obj2));
                break;
            case 7:
                wu6 wu6Var = (wu6) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj3;
                Bundle bundle = (Bundle) obj6;
                String str8 = (String) obj5;
                t63 t63Var = (t63) obj4;
                TLRPC.TL_codeSettings tL_codeSettings = (TLRPC.TL_codeSettings) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                xu6 xu6Var = wu6Var.m0;
                wu6Var.Q = false;
                if (tL_error3 != null) {
                    String str9 = tL_error3.text;
                    if (str9 != null) {
                        if (str9.contains("SESSION_PASSWORD_NEEDED")) {
                            psc pscVar = new psc();
                            i3 = ((e) xu6Var).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(pscVar, new l34(wu6Var, str8, (byte) 24), 10);
                        } else if (tL_error3.text.contains("PHONE_NUMBER_INVALID")) {
                            xu6.Q1(xu6Var, str8, t63Var, false);
                        } else if (tL_error3.text.contains("PHONE_PASSWORD_FLOOD")) {
                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131750605, "FloodWait"));
                        } else if (tL_error3.text.contains("PHONE_NUMBER_FLOOD")) {
                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131746851, "PhoneNumberFlood"));
                        } else if (tL_error3.text.contains("PHONE_NUMBER_BANNED")) {
                            xu6.Q1(xu6Var, str8, t63Var, true);
                        } else if (tL_error3.text.contains("PHONE_CODE_EMPTY") || tL_error3.text.contains("PHONE_CODE_INVALID")) {
                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131748825, null));
                        } else if (tL_error3.text.contains("PHONE_CODE_EXPIRED")) {
                            xu6Var.a2(0, true, null, true);
                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, "CodeExpired"));
                        } else if (tL_error3.text.startsWith("FLOOD_WAIT")) {
                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131750605, "FloodWait"));
                        } else if ("SIM_STATUS_REQUIRED".equals(tL_error3.text) && tL_codeSettings.sim_status == null && xu6Var.J == 0) {
                            wu6Var.a0 = str8;
                            an.h3(new nu6(wu6Var, b2));
                        } else {
                            if (tL_error3.text.startsWith("SIM_")) {
                                String str10 = tL_error3.text;
                                f = wn8.g().f("+" + str8);
                                str10.getClass();
                                switch (str10) {
                                    case "SIM_UNSUPPORTED":
                                        r6 = 0;
                                        i2 = 2131744847;
                                        if (xu6Var.getParentActivity() != null) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xu6Var.getParentActivity());
                                            String M0 = qo6.M0(2131744865, r6);
                                            df dfVar = alertDialog$Builder.a;
                                            dfVar.V = M0;
                                            dfVar.X = an.X2(qo6.a0(r6, r6, i2, f));
                                            alertDialog$Builder.j(qo6.M0(2131747396, r6), r6);
                                            xu6Var.showDialog(dfVar);
                                        }
                                        de9.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case "SIM_PERMISSION_REQUIRED":
                                        Activity parentActivity3 = xu6Var.getParentActivity();
                                        if (parentActivity3 != null) {
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity3);
                                            String M02 = qo6.M0(2131744865, null);
                                            df dfVar2 = alertDialog$Builder2.a;
                                            dfVar2.V = M02;
                                            dfVar2.X = an.X2(qo6.a0(null, null, 2131744848, f));
                                            alertDialog$Builder2.j(qo6.M0(2131744867, null), new tt6(wu6Var, parentActivity3, b4));
                                            alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                                            xu6Var.showDialog(dfVar2);
                                        }
                                        de9.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case "SIM_NUMBER_MISMATCH":
                                        i2 = 2131744849;
                                        r6 = 0;
                                        if (xu6Var.getParentActivity() != null) {
                                        }
                                        de9.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case "SIM_NOT_PRESENT":
                                        i2 = 2131744850;
                                        r6 = 0;
                                        if (xu6Var.getParentActivity() != null) {
                                        }
                                        de9.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                }
                            }
                            if (tL_error3.code != -1000) {
                                i = ((e) xu6Var).currentAccount;
                                dl.c0(i, tL_error3, xu6Var, tLMethod, (String) t63Var.d);
                            }
                        }
                    }
                } else if (tLObject3 instanceof TLRPC.TL_auth_sentCodeSuccess) {
                    TLRPC.auth_Authorization auth_authorization = ((TLRPC.TL_auth_sentCodeSuccess) tLObject3).authorization;
                    if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                        TLRPC.TL_auth_authorizationSignUpRequired tL_auth_authorizationSignUpRequired = (TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization;
                        xu6Var.v0 = tL_auth_authorizationSignUpRequired.sim_check_required;
                        TLRPC.TL_help_termsOfService tL_help_termsOfService = tL_auth_authorizationSignUpRequired.terms_of_service;
                        if (tL_help_termsOfService != null) {
                            xu6Var.y0 = tL_help_termsOfService;
                        }
                        xu6Var.a2(5, true, bundle, false);
                    } else {
                        xu6Var.S1((TLRPC.TL_auth_authorization) auth_authorization, false);
                    }
                } else {
                    xu6Var.F1(bundle, (TLRPC.auth_SentCode) tLObject3, true);
                }
                if (!xu6Var.x0) {
                    xu6Var.O1(false, true);
                    break;
                }
                break;
            case 8:
                c58 notificationsController = ((at7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().q4((ArrayList) obj5, true);
                notificationsController.getMessagesController().j4((ArrayList) obj4, true);
                notificationsController.getMessagesController().n4((ArrayList) obj2);
                c58.o0.b(new qs7(notificationsController, (ArrayList) obj3, (fv6) obj8, (ArrayList) obj6, values));
                break;
            case 9:
                m18 m18Var = (m18) obj8;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                TLObject tLObject4 = (TLObject) obj3;
                TLObject tLObject5 = (TLObject) obj6;
                kp1 kp1Var = (kp1) obj5;
                String str11 = (String) obj4;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                qv1 qv1Var = (qv1) obj;
                m18Var.getClass();
                if (tL_error4 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error4.text)) {
                    z = true;
                }
                if (tLObject4 == null && (tL_error4 != null || !(tLObject5 instanceof TLRPC.TL_boolTrue))) {
                    n1d n1dVar = new n1d();
                    n1dVar.username = str11;
                    qv1Var.b = new qx2(connectionsManager, connectionsManager.sendRequest(n1dVar, new wl1((Object) m18Var, (Object) kp1Var, z, (byte) 12)), (byte) 3);
                    qv1Var.d();
                    break;
                } else {
                    kp1Var.a(tLObject4, Boolean.valueOf(z));
                    break;
                }
            case 10:
                TLObject tLObject6 = (TLObject) obj3;
                w59 w59Var = (w59) obj8;
                yk0 yk0Var3 = (yk0) obj5;
                b55 b55Var = (b55) obj4;
                Activity activity = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj;
                List list3 = (List) obj6;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (!(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                    boolean z3 = tLObject6 instanceof TLRPC.TL_boolFalse;
                    Boolean bool = Boolean.FALSE;
                    if (!z3) {
                        b55Var.a(bool, tL_error5 != null ? tL_error5.text : "SERVER_ERROR");
                        break;
                    } else {
                        b55Var.a(bool, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    vk0.h().c(w59Var.c, new ue0(yk0Var3, b55Var, b2));
                    vk0.h().h = new gfb(b55Var, (byte) 2);
                    vk0 h3 = vk0.h();
                    k5 a3 = k5.a(mfe.w0);
                    sl2 sl2Var3 = new sl2((byte) 8, false);
                    sl2Var3.c0((w59) list3.get(0));
                    h3.k(activity, a3, tL_inputStorePaymentStarsGift, Collections.singletonList(sl2Var3.k()));
                    break;
                }
            case 11:
                TLObject tLObject7 = (TLObject) obj3;
                w59 w59Var2 = (w59) obj8;
                yk0 yk0Var4 = (yk0) obj5;
                vi2 vi2Var2 = (vi2) obj4;
                Activity activity2 = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj;
                List list4 = (List) obj6;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj7;
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    boolean z4 = tLObject7 instanceof TLRPC.TL_boolFalse;
                    Boolean bool2 = Boolean.FALSE;
                    if (!z4) {
                        vi2Var2.a(bool2, tL_error6 != null ? tL_error6.text : "SERVER_ERROR");
                        break;
                    } else {
                        vi2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    vk0.h().c(w59Var2.c, new ue0(yk0Var4, vi2Var2, b3));
                    vk0.h().h = new lfb(vi2Var2, b4);
                    vk0 h4 = vk0.h();
                    k5 a4 = k5.a(mfe.w0);
                    sl2 sl2Var4 = new sl2((byte) 8, false);
                    sl2Var4.c0((w59) list4.get(0));
                    h4.k(activity2, a4, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(sl2Var4.k()));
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

    public /* synthetic */ iq0(TLObject tLObject, w59 w59Var, yk0 yk0Var, jhe jheVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = w59Var;
        this.e = yk0Var;
        this.n = jheVar;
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
