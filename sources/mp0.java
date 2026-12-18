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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ mp0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        byte b4 = 0;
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
                sp0 sp0Var = (sp0) obj8;
                TLObject tLObject = (TLObject) obj6;
                List list = (List) obj5;
                bk0 bk0Var = (bk0) obj4;
                sp0 sp0Var2 = (sp0) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj;
                if (tL_error == null) {
                    if (tLObject != null) {
                        yj0.h().c(((n49) list.get(0)).c, new wd0(bk0Var, sp0Var2, b3));
                        yj0.h().h = new dp0(sp0Var, c == true ? 1 : 0);
                        yj0 h = yj0.h();
                        Activity parentActivity = eVar.getParentActivity();
                        k5 a = k5.a(ztc.w0);
                        o97 o97Var = new o97();
                        o97Var.W((n49) list.get(0));
                        h.k(parentActivity, a, tL_inputStorePaymentPremiumGiveaway, Collections.singletonList(o97Var.o()));
                        break;
                    }
                } else {
                    sp0Var.a(tL_error);
                    break;
                }
                break;
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                yvc yvcVar = (yvc) obj8;
                TLObject tLObject2 = (TLObject) obj6;
                List list2 = (List) obj5;
                bk0 bk0Var2 = (bk0) obj4;
                yvc yvcVar2 = (yvc) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj;
                if (tL_error2 == null) {
                    if (tLObject2 != null) {
                        yj0.h().c(((n49) list2.get(0)).c, new wd0(bk0Var2, yvcVar2, c2 == true ? 1 : 0));
                        yj0.h().h = new ip0(yvcVar, b3);
                        yj0 h2 = yj0.h();
                        Activity parentActivity2 = eVar2.getParentActivity();
                        k5 a2 = k5.a(ztc.w0);
                        o97 o97Var2 = new o97();
                        o97Var2.W((n49) list2.get(0));
                        h2.k(parentActivity2, a2, tL_inputStorePaymentPremiumGiftCode, Collections.singletonList(o97Var2.o()));
                        break;
                    }
                } else {
                    yvcVar.a(tL_error2);
                    break;
                }
                break;
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                f71 f71Var = (f71) obj6;
                boolean[] zArr = (boolean[]) obj5;
                c cVar = (c) obj4;
                ImageView imageView = (ImageView) obj3;
                f6c f6cVar = (f6c) obj2;
                int[] iArr = (int[]) obj;
                if (!TextUtils.isEmpty(strArr[0].trim())) {
                    boolean z = zArr[0];
                    String str2 = strArr[0];
                    cVar.a(str2, new ia2(str2, strArr, imageView, f6cVar, z, iArr, f71Var, horizontalScrollView, zArr));
                    break;
                } else {
                    horizontalScrollView.setVisibility(8);
                    f71Var.setEnabled(false);
                    break;
                }
            case 3:
                wf5 wf5Var = (wf5) obj7;
                rf5 rf5Var = (rf5) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str3 = (String) obj5;
                byte[] bArr = (byte[]) obj4;
                String str4 = ((tf5) obj3).a;
                cd5 cd5Var = (cd5) obj2;
                pd5 pd5Var = (pd5) obj;
                if (!wf5Var.c(rf5Var, tonconnectsession, str3, bArr) || ((str = rf5Var.e.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    cd5Var.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = str4;
                    wf5Var.f.sendRequestTyped(tonconnectregisterkey, new tc(b4), new ue5(wf5Var, cd5Var, pd5Var, tonconnectsession, str3, bArr, rf5Var));
                    break;
                }
                break;
            case 4:
                wf5 wf5Var2 = (wf5) obj7;
                pd5 pd5Var2 = (pd5) obj8;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str5 = (String) obj5;
                byte[] bArr2 = (byte[]) obj4;
                rf5 rf5Var2 = (rf5) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                cd5 cd5Var2 = (cd5) obj;
                wf5Var2.getClass();
                try {
                    cm.f3(new wm7((Object) wf5Var2, (Object) rf5Var2, (Object) tonconnectsession2, (Object) str5, (Object) bArr2, (Object) wf5.r(pd5Var2, tonconnectsession2, str5, bArr2, rf5Var2.a, rf5Var2.b, rf5Var2.d, tonconnectchallenge, wf5Var2.f.getCurrentTime()), (Object) cd5Var2, (byte) 9));
                    break;
                } catch (Exception e) {
                    cm.f3(new te5(cd5Var2, wf5.h("prepare connect challenge", e), c3 == true ? 1 : 0));
                    return;
                }
            case 5:
                wf5 wf5Var3 = (wf5) obj7;
                pd5 pd5Var3 = (pd5) obj8;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj6;
                String str6 = (String) obj5;
                byte[] bArr3 = (byte[]) obj4;
                JSONArray jSONArray = (JSONArray) obj3;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj2;
                ai2 ai2Var = (ai2) obj;
                wf5Var3.getClass();
                try {
                    cm.f3(new se5(wf5Var3, str6, bArr3, tonconnectsession3, wf5.s(pd5Var3, tonconnectsession3, str6, bArr3, jSONArray, tL_urlAuthResultRequest.domain, null, null, wf5Var3.f.getCurrentTime()), ai2Var, pd5Var3, jSONArray, tL_urlAuthResultRequest));
                    break;
                } catch (Exception e2) {
                    ai2Var.a(null, wf5.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str7 = (String) obj5;
                wf5 wf5Var4 = ((c) obj8).g;
                vh6 vh6Var = new vh6((bi6) obj7, (String) obj, c4 == true ? 1 : 0);
                wf5Var4.getClass();
                TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                tonconnectcreatesession.dapp_client_id = (String) obj6;
                tonconnectcreatesession.manifest_url = str7;
                wf5Var4.f.sendRequestTyped(tonconnectcreatesession, new tc(b4), new ve5((Object) wf5Var4, (Object) vh6Var, obj4, (Object) str7, obj3, obj2, (byte) 0));
                break;
            case 7:
                t38 notificationsController = ((sr7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().k4((ArrayList) obj4, true);
                notificationsController.getMessagesController().d4((ArrayList) obj3, true);
                notificationsController.getMessagesController().h4((ArrayList) obj2);
                t38.o0.b(new q65((Object) notificationsController, obj6, obj8, obj5, (Object) values, (byte) 29));
                break;
            case 8:
                e08 e08Var = (e08) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                so1 so1Var = (so1) obj4;
                String str8 = (String) obj3;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                zu1 zu1Var = (zu1) obj;
                e08Var.getClass();
                boolean z2 = tL_error3 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error3.text);
                if (tLObject3 == null && (tL_error3 != null || !(tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str8;
                    zu1Var.b = new ww2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolveUsername, new el1((Object) e08Var, (Object) so1Var, z2, (byte) 12)), (byte) 3);
                    zu1Var.d();
                    break;
                } else {
                    so1Var.a(tLObject3, Boolean.valueOf(z2));
                    break;
                }
                break;
            case 9:
                TLObject tLObject5 = (TLObject) obj6;
                n49 n49Var = (n49) obj8;
                bk0 bk0Var3 = (bk0) obj4;
                c45 c45Var = (c45) obj3;
                Activity activity = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj;
                List list3 = (List) obj5;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                if (!(tLObject5 instanceof TLRPC.TL_boolTrue)) {
                    boolean z3 = tLObject5 instanceof TLRPC.TL_boolFalse;
                    Boolean bool = Boolean.FALSE;
                    if (!z3) {
                        c45Var.a(bool, tL_error4 != null ? tL_error4.text : "SERVER_ERROR");
                        break;
                    } else {
                        c45Var.a(bool, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    yj0.h().c(n49Var.c, new wd0(bk0Var3, c45Var, (byte) 4));
                    yj0.h().h = new pdb(c45Var, b3);
                    yj0 h3 = yj0.h();
                    k5 a3 = k5.a(ztc.w0);
                    o97 o97Var3 = new o97();
                    o97Var3.W((n49) list3.get(0));
                    h3.k(activity, a3, tL_inputStorePaymentStarsGift, Collections.singletonList(o97Var3.o()));
                    break;
                }
            case 10:
                TLObject tLObject6 = (TLObject) obj6;
                n49 n49Var2 = (n49) obj8;
                bk0 bk0Var4 = (bk0) obj4;
                ai2 ai2Var2 = (ai2) obj3;
                Activity activity2 = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj;
                List list4 = (List) obj5;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (!(tLObject6 instanceof TLRPC.TL_boolTrue)) {
                    boolean z4 = tLObject6 instanceof TLRPC.TL_boolFalse;
                    Boolean bool2 = Boolean.FALSE;
                    if (!z4) {
                        ai2Var2.a(bool2, tL_error5 != null ? tL_error5.text : "SERVER_ERROR");
                        break;
                    } else {
                        ai2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    yj0.h().c(n49Var2.c, new wd0(bk0Var4, ai2Var2, (byte) 5));
                    yj0.h().h = new udb(ai2Var2, b2);
                    yj0 h4 = yj0.h();
                    k5 a4 = k5.a(ztc.w0);
                    o97 o97Var4 = new o97();
                    o97Var4.W((n49) list4.get(0));
                    h4.k(activity2, a4, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(o97Var4.o()));
                    break;
                }
            default:
                ((UserInfoActivity) obj8).n0((TLRPC.TL_error) obj7, (TLObject) obj6, (TL_account.TL_birthday) obj5, (TLRPC.UserFull) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj);
                break;
        }
    }

    public /* synthetic */ mp0(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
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

    public /* synthetic */ mp0(TLObject tLObject, n49 n49Var, bk0 bk0Var, rvc rvcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = n49Var;
        this.e = bk0Var;
        this.n = rvcVar;
        this.f = activity;
        this.r = inputStorePaymentPurpose;
        this.d = list;
        this.b = tL_error;
    }
}
