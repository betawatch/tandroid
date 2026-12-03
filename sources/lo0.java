// default package

import android.app.Activity;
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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ lo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        byte b4 = 7;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object obj = this.r;
        Object obj2 = this.f;
        Object obj3 = this.n;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        Object obj7 = this.b;
        Object obj8 = this.h;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj7;
                ro0 ro0Var = (ro0) obj8;
                TLObject tLObject = (TLObject) obj6;
                List list = (List) obj5;
                fj0 fj0Var = (fj0) obj4;
                ro0 ro0Var2 = (ro0) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj;
                if (tL_error == null) {
                    if (tLObject != null) {
                        bj0.h().c(((gu8) list.get(0)).c, new ad0(fj0Var, ro0Var2, b3));
                        bj0.h().h = new co0(ro0Var, c == true ? 1 : 0);
                        bj0 h = bj0.h();
                        Activity parentActivity = eVar.getParentActivity();
                        k5 a = k5.a(ygc.t0);
                        o17 o17Var = new o17(b4, (boolean) (objArr == true ? 1 : 0));
                        o17Var.V((gu8) list.get(0));
                        h.k(parentActivity, a, tL_inputStorePaymentPremiumGiveaway, Collections.singletonList(o17Var.t()));
                        break;
                    }
                } else {
                    ro0Var.a(tL_error);
                    break;
                }
                break;
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                qic qicVar = (qic) obj8;
                TLObject tLObject2 = (TLObject) obj6;
                List list2 = (List) obj5;
                fj0 fj0Var2 = (fj0) obj4;
                qic qicVar2 = (qic) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj;
                if (tL_error2 == null) {
                    if (tLObject2 != null) {
                        bj0.h().c(((gu8) list2.get(0)).c, new ad0(fj0Var2, qicVar2, c2 == true ? 1 : 0));
                        bj0.h().h = new ho0(qicVar, b3);
                        bj0 h2 = bj0.h();
                        Activity parentActivity2 = eVar2.getParentActivity();
                        k5 a2 = k5.a(ygc.t0);
                        o17 o17Var2 = new o17(b4, (boolean) (objArr2 == true ? 1 : 0));
                        o17Var2.V((gu8) list2.get(0));
                        h2.k(parentActivity2, a2, tL_inputStorePaymentPremiumGiftCode, Collections.singletonList(o17Var2.t()));
                        break;
                    }
                } else {
                    qicVar.a(tL_error2);
                    break;
                }
                break;
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                b61 b61Var = (b61) obj6;
                boolean[] zArr = (boolean[]) obj5;
                c cVar = (c) obj4;
                ImageView imageView = (ImageView) obj3;
                stb stbVar = (stb) obj2;
                int[] iArr = (int[]) obj;
                if (!TextUtils.isEmpty(strArr[0].trim())) {
                    boolean z2 = zArr[0];
                    String str2 = strArr[0];
                    cVar.a(str2, new z82(str2, strArr, imageView, stbVar, z2, iArr, b61Var, horizontalScrollView, zArr));
                    break;
                } else {
                    horizontalScrollView.setVisibility(8);
                    b61Var.setEnabled(false);
                    break;
                }
            case 3:
                t85 t85Var = (t85) obj7;
                o85 o85Var = (o85) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str3 = (String) obj5;
                byte[] bArr = (byte[]) obj4;
                String str4 = ((q85) obj3).a;
                v65 v65Var = (v65) obj2;
                n65 n65Var = (n65) obj;
                if (!t85Var.c(o85Var, tonconnectsession, str3, bArr) || ((str = o85Var.e.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    v65Var.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = str4;
                    t85Var.f.sendRequestTyped(tonconnectregisterkey, new qc(objArr3 == true ? 1 : 0), new s75(t85Var, v65Var, n65Var, tonconnectsession, str3, bArr, o85Var));
                    break;
                }
                break;
            case 4:
                t85 t85Var2 = (t85) obj7;
                n65 n65Var2 = (n65) obj8;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str5 = (String) obj5;
                byte[] bArr2 = (byte[]) obj4;
                o85 o85Var2 = (o85) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                v65 v65Var2 = (v65) obj;
                t85Var2.getClass();
                try {
                    pl.e3(new we7((Object) t85Var2, (Object) o85Var2, (Object) tonconnectsession2, (Object) str5, (Object) bArr2, (Object) t85.r(n65Var2, tonconnectsession2, str5, bArr2, o85Var2.a, o85Var2.b, o85Var2.d, tonconnectchallenge, t85Var2.f.getCurrentTime()), (Object) v65Var2, (byte) 9));
                    break;
                } catch (Exception e) {
                    pl.e3(new r75(v65Var2, t85.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                t85 t85Var3 = (t85) obj7;
                n65 n65Var3 = (n65) obj8;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj6;
                String str6 = (String) obj5;
                byte[] bArr3 = (byte[]) obj4;
                JSONArray jSONArray = (JSONArray) obj3;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj2;
                hg2 hg2Var = (hg2) obj;
                t85Var3.getClass();
                try {
                    pl.e3(new q75(t85Var3, str6, bArr3, tonconnectsession3, t85.s(n65Var3, tonconnectsession3, str6, bArr3, jSONArray, tL_urlAuthResultRequest.domain, null, null, t85Var3.f.getCurrentTime()), hg2Var, n65Var3, jSONArray, tL_urlAuthResultRequest));
                    break;
                } catch (Exception e2) {
                    hg2Var.a(null, t85.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str7 = (String) obj5;
                t85 t85Var4 = ((c) obj8).g;
                w96 w96Var = new w96((da6) obj7, (String) obj, c3 == true ? 1 : 0);
                t85Var4.getClass();
                TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                tonconnectcreatesession.dapp_client_id = (String) obj6;
                tonconnectcreatesession.manifest_url = str7;
                t85Var4.f.sendRequestTyped(tonconnectcreatesession, new qc(objArr4 == true ? 1 : 0), new t75((Object) t85Var4, (Object) w96Var, obj4, (Object) str7, obj3, obj2, (byte) 0));
                break;
            case 7:
                fu7 notificationsController = ((pj7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().k4((ArrayList) obj4, true);
                notificationsController.getMessagesController().d4((ArrayList) obj3, true);
                notificationsController.getMessagesController().h4((ArrayList) obj2);
                fu7.l0.b(new zt7(notificationsController, (ArrayList) obj6, (bm6) obj8, (ArrayList) obj5, values));
                break;
            case 8:
                gr7 gr7Var = (gr7) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                rn1 rn1Var = (rn1) obj4;
                String str8 = (String) obj3;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                du1 du1Var = (du1) obj;
                gr7Var.getClass();
                boolean z3 = tL_error3 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error3.text);
                if (tLObject3 == null && (tL_error3 != null || !(tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str8;
                    du1Var.b = new xu2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolveUsername, new xj1((Object) gr7Var, (Object) rn1Var, z3, (byte) 10)), (byte) 3);
                    du1Var.d();
                    break;
                } else {
                    rn1Var.a(tLObject3, Boolean.valueOf(z3));
                    break;
                }
            case 9:
                TLObject tLObject5 = (TLObject) obj6;
                gu8 gu8Var = (gu8) obj8;
                fj0 fj0Var3 = (fj0) obj4;
                sy4 sy4Var = (sy4) obj3;
                Activity activity = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj;
                List list3 = (List) obj5;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                    boolean z4 = tLObject5 instanceof TLRPC.TL_boolFalse;
                    Boolean bool = Boolean.FALSE;
                    if (!z4) {
                        sy4Var.a(bool, tL_error4 != null ? tL_error4.text : "SERVER_ERROR");
                        break;
                    } else {
                        sy4Var.a(bool, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    bj0.h().c(gu8Var.c, new ad0(fj0Var3, sy4Var, (byte) 4));
                    bj0.h().h = new q1b(sy4Var, b3);
                    bj0 h3 = bj0.h();
                    k5 a3 = k5.a(ygc.t0);
                    o17 o17Var3 = new o17(b4, (boolean) (objArr5 == true ? 1 : 0));
                    o17Var3.V((gu8) list3.get(0));
                    h3.k(activity, a3, tL_inputStorePaymentStarsGift, Collections.singletonList(o17Var3.t()));
                    break;
                }
            case 10:
                TLObject tLObject6 = (TLObject) obj6;
                gu8 gu8Var2 = (gu8) obj8;
                fj0 fj0Var4 = (fj0) obj4;
                hg2 hg2Var2 = (hg2) obj3;
                Activity activity2 = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj;
                List list4 = (List) obj5;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (!(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                    boolean z5 = tLObject6 instanceof TLRPC.TL_boolFalse;
                    Boolean bool2 = Boolean.FALSE;
                    if (!z5) {
                        hg2Var2.a(bool2, tL_error5 != null ? tL_error5.text : "SERVER_ERROR");
                        break;
                    } else {
                        hg2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    bj0.h().c(gu8Var2.c, new ad0(fj0Var4, hg2Var2, (byte) 5));
                    bj0.h().h = new v1b(hg2Var2, b2);
                    bj0 h4 = bj0.h();
                    k5 a4 = k5.a(ygc.t0);
                    o17 o17Var4 = new o17(b4, z);
                    o17Var4.V((gu8) list4.get(0));
                    h4.k(activity2, a4, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(o17Var4.t()));
                    break;
                }
            default:
                ((UserInfoActivity) obj8).g0((TLRPC.TL_error) obj7, (TLObject) obj6, (TL_account.TL_birthday) obj5, (TLRPC.UserFull) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj);
                break;
        }
    }

    public /* synthetic */ lo0(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.h = obj;
        this.b = tL_error;
        this.c = tLObject;
        this.d = tLObject2;
        this.e = obj2;
        this.n = obj3;
        this.f = obj4;
        this.r = obj5;
    }

    public /* synthetic */ lo0(TLObject tLObject, gu8 gu8Var, fj0 fj0Var, jic jicVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = gu8Var;
        this.e = fj0Var;
        this.n = jicVar;
        this.f = activity;
        this.r = inputStorePaymentPurpose;
        this.d = list;
        this.b = tL_error;
    }
}
