// default package

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ep0(UserInfoActivity userInfoActivity, jxb jxbVar, TLMethod tLMethod, elb elbVar, t8d t8dVar, TLObject tLObject, int[] iArr, ArrayList arrayList) {
        this.a = (byte) 12;
        this.h = userInfoActivity;
        this.b = jxbVar;
        this.n = tLMethod;
        this.d = elbVar;
        this.e = t8dVar;
        this.c = tLObject;
        this.f = iArr;
        this.r = arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x036e, code lost:
    
        if (r4.equals("SIM_NUMBER_MISMATCH") == false) goto L102;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0407  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        int i;
        int i2;
        int i3;
        byte b = 2;
        byte b2 = 3;
        char c = 1;
        switch (this.a) {
            case 0:
                jxb jxbVar = (jxb) this.b;
                yjf yjfVar = (yjf) this.h;
                TLObject tLObject = (TLObject) this.c;
                List list = (List) this.d;
                zj0 zj0Var = (zj0) this.e;
                yjf yjfVar2 = (yjf) this.n;
                e eVar = (e) this.f;
                k7c k7cVar = (k7c) this.r;
                if (jxbVar == null) {
                    if (tLObject != null) {
                        wj0.h().c(((zt8) list.get(0)).c, new xd0(zj0Var, yjfVar2, (byte) 1));
                        wj0.h().h = new ap0(yjfVar, b);
                        wj0 h = wj0.h();
                        Activity parentActivity = eVar.getParentActivity();
                        l5 a = l5.a(zhf.w0);
                        uh2 uh2Var = new uh2((byte) 8, false);
                        uh2Var.q0((zt8) list.get(0));
                        h.k(parentActivity, a, k7cVar, Collections.singletonList(uh2Var.S()));
                        break;
                    }
                } else {
                    yjfVar.a(jxbVar);
                    break;
                }
                break;
            case 1:
                jxb jxbVar2 = (jxb) this.b;
                kp0 kp0Var = (kp0) this.h;
                TLObject tLObject2 = (TLObject) this.c;
                List list2 = (List) this.d;
                zj0 zj0Var2 = (zj0) this.e;
                kp0 kp0Var2 = (kp0) this.n;
                e eVar2 = (e) this.f;
                l7c l7cVar = (l7c) this.r;
                if (jxbVar2 == null) {
                    if (tLObject2 != null) {
                        wj0.h().c(((zt8) list2.get(0)).c, new xd0(zj0Var2, kp0Var2, (byte) 2));
                        wj0.h().h = new vo0(kp0Var, (byte) 1);
                        wj0 h2 = wj0.h();
                        Activity parentActivity2 = eVar2.getParentActivity();
                        l5 a2 = l5.a(zhf.w0);
                        uh2 uh2Var2 = new uh2((byte) 8, false);
                        uh2Var2.q0((zt8) list2.get(0));
                        h2.k(parentActivity2, a2, l7cVar, Collections.singletonList(uh2Var2.S()));
                        break;
                    }
                } else {
                    kp0Var.a(jxbVar2);
                    break;
                }
                break;
            case 2:
                String[] strArr = (String[]) this.b;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) this.h;
                k61 k61Var = (k61) this.n;
                boolean[] zArr = (boolean[]) this.c;
                d dVar = (d) this.d;
                ImageView imageView = (ImageView) this.e;
                wue wueVar = (wue) this.f;
                int[] iArr = (int[]) this.r;
                if (!TextUtils.isEmpty(strArr[0].trim())) {
                    boolean z = zArr[0];
                    String str2 = strArr[0];
                    dVar.a(str2, new s72(str2, strArr, imageView, wueVar, z, iArr, k61Var, horizontalScrollView, zArr));
                    break;
                } else {
                    horizontalScrollView.setVisibility(8);
                    k61Var.setEnabled(false);
                    break;
                }
            case 3:
                aa5 aa5Var = (aa5) this.b;
                w95 w95Var = (w95) this.h;
                u1d u1dVar = (u1d) this.n;
                String str3 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                String str4 = (String) ((r7g) this.e).a;
                i75 i75Var = (i75) this.f;
                v75 v75Var = (v75) this.r;
                if (!aa5Var.c(w95Var, u1dVar, str3, bArr) || ((str = w95Var.e.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    i75Var.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    koe koeVar = new koe();
                    koeVar.session_id = u1dVar.id;
                    koeVar.client_id = str4;
                    aa5Var.f.sendRequestTyped(koeVar, new mc((byte) 0), new z85(aa5Var, i75Var, v75Var, u1dVar, str3, bArr, w95Var));
                    break;
                }
            case 4:
                aa5 aa5Var2 = (aa5) this.b;
                v75 v75Var2 = (v75) this.h;
                u1d u1dVar2 = (u1d) this.n;
                String str5 = (String) this.c;
                byte[] bArr2 = (byte[]) this.d;
                w95 w95Var2 = (w95) this.e;
                evd evdVar = (evd) this.f;
                i75 i75Var2 = (i75) this.r;
                aa5Var2.getClass();
                try {
                    pm.h3(new yd7((Object) aa5Var2, (Object) w95Var2, (Object) u1dVar2, (Object) str5, (Object) bArr2, (Object) aa5.r(v75Var2, u1dVar2, str5, bArr2, w95Var2.a, w95Var2.b, w95Var2.d, evdVar, aa5Var2.f.getCurrentTime()), (Object) i75Var2, (byte) 10));
                    break;
                } catch (Exception e) {
                    pm.h3(new x85(i75Var2, aa5.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                aa5 aa5Var3 = (aa5) this.b;
                v75 v75Var3 = (v75) this.h;
                u1d u1dVar3 = (u1d) this.n;
                String str6 = (String) this.c;
                byte[] bArr3 = (byte[]) this.d;
                JSONArray jSONArray = (JSONArray) this.e;
                r8d r8dVar = (r8d) this.f;
                ye2 ye2Var = (ye2) this.r;
                aa5Var3.getClass();
                try {
                    pm.h3(new y85(aa5Var3, str6, bArr3, u1dVar3, aa5.s(v75Var3, u1dVar3, str6, bArr3, jSONArray, r8dVar.domain, null, null, aa5Var3.f.getCurrentTime()), ye2Var, v75Var3, jSONArray, r8dVar));
                    break;
                } catch (Exception e2) {
                    ye2Var.a(null, aa5.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                p96 p96Var = (p96) this.b;
                c cVar = (c) this.h;
                String str7 = (String) this.n;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                String str10 = (String) this.e;
                String str11 = (String) this.f;
                String str12 = (String) this.r;
                aa5 aa5Var4 = cVar.g;
                k96 k96Var = new k96(p96Var, str12, c == true ? 1 : 0);
                aa5Var4.getClass();
                hoe hoeVar = new hoe();
                hoeVar.dapp_client_id = str7;
                hoeVar.manifest_url = str8;
                aa5Var4.f.sendRequestTyped(hoeVar, new mc((byte) 0), new a95(aa5Var4, k96Var, str9, str8, str10, str11));
                break;
            case 7:
                sl6 sl6Var = (sl6) this.h;
                jxb jxbVar3 = (jxb) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.n;
                String str13 = (String) this.d;
                oh2 oh2Var = (oh2) this.e;
                dub dubVar = (dub) this.f;
                TLMethod tLMethod = (TLMethod) this.r;
                sl6Var.Q = false;
                if (jxbVar3 != null) {
                    String str14 = jxbVar3.text;
                    if (str14 != null) {
                        if (str14.contains("SESSION_PASSWORD_NEEDED")) {
                            twd twdVar = new twd();
                            i3 = ((e) sl6Var.n0).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(twdVar, new sy3(sl6Var, str13, (byte) 24), 10);
                        } else if (jxbVar3.text.contains("PHONE_NUMBER_INVALID")) {
                            tl6.Q1(sl6Var.n0, str13, oh2Var, false);
                        } else if (jxbVar3.text.contains("PHONE_PASSWORD_FLOOD")) {
                            sl6Var.n0.P1(rf6.M0(2131745599, null), rf6.M0(2131750605, "FloodWait"));
                        } else if (jxbVar3.text.contains("PHONE_NUMBER_FLOOD")) {
                            sl6Var.n0.P1(rf6.M0(2131745599, null), rf6.M0(2131746818, "PhoneNumberFlood"));
                        } else if (jxbVar3.text.contains("PHONE_NUMBER_BANNED")) {
                            tl6.Q1(sl6Var.n0, str13, oh2Var, true);
                        } else if (jxbVar3.text.contains("PHONE_CODE_EMPTY") || jxbVar3.text.contains("PHONE_CODE_INVALID")) {
                            sl6Var.n0.P1(rf6.M0(2131745599, null), rf6.M0(2131748825, null));
                        } else if (jxbVar3.text.contains("PHONE_CODE_EXPIRED")) {
                            sl6Var.n0.a2(0, true, null, true);
                            sl6Var.n0.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, "CodeExpired"));
                        } else if (jxbVar3.text.startsWith("FLOOD_WAIT")) {
                            sl6Var.n0.P1(rf6.M0(2131745599, null), rf6.M0(2131750605, "FloodWait"));
                        } else if ("SIM_STATUS_REQUIRED".equals(jxbVar3.text) && dubVar.sim_status == null && sl6Var.n0.J == 0) {
                            sl6Var.a0 = str13;
                            pm.h3(new jl6(sl6Var, (byte) 3));
                        } else {
                            if (jxbVar3.text.startsWith("SIM_")) {
                                String str15 = jxbVar3.text;
                                String f = oc8.g().f("+" + str13);
                                str15.getClass();
                                switch (str15.hashCode()) {
                                    case -1510933875:
                                        if (str15.equals("SIM_UNSUPPORTED")) {
                                            b = 0;
                                            break;
                                        }
                                        b = -1;
                                        break;
                                    case -145915769:
                                        if (str15.equals("SIM_PERMISSION_REQUIRED")) {
                                            b = 1;
                                            break;
                                        }
                                        b = -1;
                                        break;
                                    case 431181436:
                                        break;
                                    case 770096007:
                                        if (str15.equals("SIM_NOT_PRESENT")) {
                                            b = 3;
                                            break;
                                        }
                                        b = -1;
                                        break;
                                    default:
                                        b = -1;
                                        break;
                                }
                                switch (b) {
                                    case 0:
                                        i2 = 2131744812;
                                        if (sl6Var.n0.getParentActivity() != null) {
                                            tl6 tl6Var = sl6Var.n0;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                                            alertDialog$Builder.a.V = rf6.M0(2131744832, null);
                                            alertDialog$Builder.a.X = pm.X2(rf6.a0(null, null, i2, f));
                                            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                            tl6Var.showDialog(alertDialog$Builder.a);
                                        }
                                        dd8.q(jxbVar3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case 1:
                                        Activity parentActivity3 = sl6Var.n0.getParentActivity();
                                        if (parentActivity3 != null) {
                                            sl6Var.c0 = f;
                                            if (!sl6Var.b0 || v4.j(a.b) || parentActivity3.shouldShowRequestPermissionRationale(v4.l())) {
                                                tl6 tl6Var2 = sl6Var.n0;
                                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity3);
                                                alertDialog$Builder2.a.V = rf6.M0(2131744832, null);
                                                alertDialog$Builder2.a.X = pm.X2(rf6.a0(null, null, 2131744814, f));
                                                alertDialog$Builder2.j(rf6.M0(2131744834, null), new ig(parentActivity3, (byte) 3));
                                                alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                                                tl6Var2.showDialog(alertDialog$Builder2.a);
                                            } else {
                                                sl6Var.v();
                                            }
                                        }
                                        dd8.q(jxbVar3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case 2:
                                        i2 = 2131744816;
                                        if (sl6Var.n0.getParentActivity() != null) {
                                        }
                                        dd8.q(jxbVar3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case 3:
                                        i2 = 2131744817;
                                        if (sl6Var.n0.getParentActivity() != null) {
                                        }
                                        dd8.q(jxbVar3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                }
                            }
                            if (jxbVar3.code != -1000) {
                                i = ((e) sl6Var.n0).currentAccount;
                                sk.c0(i, jxbVar3, sl6Var.n0, tLMethod, (String) oh2Var.d);
                            }
                        }
                    }
                } else if (tLObject3 instanceof chd) {
                    egd egdVar = ((chd) tLObject3).authorization;
                    boolean z2 = egdVar instanceof ggd;
                    tl6 tl6Var3 = sl6Var.n0;
                    if (z2) {
                        ggd ggdVar = (ggd) egdVar;
                        tl6Var3.v0 = ggdVar.sim_check_required;
                        okd okdVar = ggdVar.terms_of_service;
                        if (okdVar != null) {
                            tl6Var3.y0 = okdVar;
                        }
                        tl6Var3.a2(5, true, bundle, false);
                    } else {
                        tl6Var3.S1((fgd) egdVar, false);
                    }
                } else {
                    sl6Var.n0.F1(bundle, (ngd) tLObject3, true);
                }
                tl6 tl6Var4 = sl6Var.n0;
                if (!tl6Var4.x0) {
                    tl6Var4.O1(false, true);
                    break;
                }
                break;
            case 8:
                wi7 wi7Var = (wi7) this.b;
                bm6 bm6Var = (bm6) this.h;
                ArrayList arrayList = (ArrayList) this.n;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = (ArrayList) this.f;
                HashMap hashMap = (HashMap) this.r;
                vu7 notificationsController = wi7Var.getNotificationsController();
                Collection values = hashMap.values();
                notificationsController.getMessagesController().o4(arrayList3, true);
                notificationsController.getMessagesController().h4(arrayList4, true);
                notificationsController.getMessagesController().l4(arrayList5);
                vu7.o0.b(new li7(notificationsController, arrayList, bm6Var, arrayList2, values));
                break;
            case 9:
                sca scaVar = (sca) this.h;
                jxb jxbVar4 = (jxb) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLObject tLObject5 = (TLObject) this.n;
                bn1 bn1Var = (bn1) this.d;
                String str16 = (String) this.e;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.f;
                fv fvVar = (fv) this.r;
                scaVar.getClass();
                boolean z3 = jxbVar4 != null && "USERNAME_PURCHASE_AVAILABLE".equals(jxbVar4.text);
                if (tLObject4 == null && (jxbVar4 != null || !loa.d(flb.b, tLObject5))) {
                    n5e n5eVar = new n5e();
                    n5eVar.username = str16;
                    fvVar.b = new kt2(connectionsManager, connectionsManager.sendRequest(n5eVar, new vj1((Object) scaVar, (Object) bn1Var, z3, (byte) 12)), (byte) 3);
                    fvVar.d();
                    break;
                } else {
                    bn1Var.a(tLObject4, Boolean.valueOf(z3));
                    break;
                }
                break;
            case 10:
                TLObject tLObject6 = (TLObject) this.c;
                zt8 zt8Var = (zt8) this.h;
                zj0 zj0Var3 = (zj0) this.e;
                ly4 ly4Var = (ly4) this.n;
                Activity activity = (Activity) this.f;
                n7c n7cVar = (n7c) this.r;
                List list3 = (List) this.d;
                jxb jxbVar5 = (jxb) this.b;
                if (!loa.d(flb.b, tLObject6)) {
                    boolean d = loa.d(flb.a, tLObject6);
                    Boolean bool = Boolean.FALSE;
                    if (!d) {
                        ly4Var.a(bool, jxbVar5 != null ? jxbVar5.text : "SERVER_ERROR");
                        break;
                    } else {
                        ly4Var.a(bool, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    wj0.h().c(zt8Var.c, new xd0(zj0Var3, ly4Var, (byte) 4));
                    wj0.h().h = new aza(ly4Var, (byte) 3);
                    wj0 h3 = wj0.h();
                    l5 a3 = l5.a(zhf.w0);
                    uh2 uh2Var3 = new uh2((byte) 8, false);
                    uh2Var3.q0((zt8) list3.get(0));
                    h3.k(activity, a3, n7cVar, Collections.singletonList(uh2Var3.S()));
                    break;
                }
            case 11:
                TLObject tLObject7 = (TLObject) this.c;
                zt8 zt8Var2 = (zt8) this.h;
                zj0 zj0Var4 = (zj0) this.e;
                ye2 ye2Var2 = (ye2) this.n;
                Activity activity2 = (Activity) this.f;
                o7c o7cVar = (o7c) this.r;
                List list4 = (List) this.d;
                jxb jxbVar6 = (jxb) this.b;
                if (!loa.d(flb.b, tLObject7)) {
                    boolean d2 = loa.d(flb.a, tLObject7);
                    Boolean bool2 = Boolean.FALSE;
                    if (!d2) {
                        ye2Var2.a(bool2, jxbVar6 != null ? jxbVar6.text : "SERVER_ERROR");
                        break;
                    } else {
                        ye2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    wj0.h().c(zt8Var2.c, new xd0(zj0Var4, ye2Var2, (byte) 5));
                    wj0.h().h = new zya(ye2Var2, b2);
                    wj0 h4 = wj0.h();
                    l5 a4 = l5.a(zhf.w0);
                    uh2 uh2Var4 = new uh2((byte) 8, false);
                    uh2Var4.q0((zt8) list4.get(0));
                    h4.k(activity2, a4, o7cVar, Collections.singletonList(uh2Var4.S()));
                    break;
                }
            default:
                ((UserInfoActivity) this.h).n0((jxb) this.b, (TLMethod) this.n, (elb) this.d, (t8d) this.e, (TLObject) this.c, (int[]) this.f, (ArrayList) this.r);
                break;
        }
    }

    public /* synthetic */ ep0(Object obj, jxb jxbVar, TLObject tLObject, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.h = obj;
        this.b = jxbVar;
        this.c = tLObject;
        this.n = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.r = obj6;
    }

    public /* synthetic */ ep0(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.h = obj2;
        this.n = obj3;
        this.c = serializable;
        this.d = obj4;
        this.e = obj5;
        this.f = obj6;
        this.r = obj7;
    }

    public /* synthetic */ ep0(TLObject tLObject, zt8 zt8Var, zj0 zj0Var, rjf rjfVar, Activity activity, h7c h7cVar, List list, jxb jxbVar, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = zt8Var;
        this.e = zj0Var;
        this.n = rjfVar;
        this.f = activity;
        this.r = h7cVar;
        this.d = list;
        this.b = jxbVar;
    }

    public /* synthetic */ ep0(jxb jxbVar, yjf yjfVar, TLObject tLObject, List list, zj0 zj0Var, yjf yjfVar2, e eVar, h7c h7cVar, byte b) {
        this.a = b;
        this.b = jxbVar;
        this.h = yjfVar;
        this.c = tLObject;
        this.d = list;
        this.e = zj0Var;
        this.n = yjfVar2;
        this.f = eVar;
        this.r = h7cVar;
    }
}
