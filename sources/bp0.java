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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ bp0(UserInfoActivity userInfoActivity, bvb bvbVar, TLMethod tLMethod, wfb wfbVar, x8d x8dVar, TLObject tLObject, int[] iArr, ArrayList arrayList) {
        this.a = (byte) 12;
        this.h = userInfoActivity;
        this.b = bvbVar;
        this.n = tLMethod;
        this.d = wfbVar;
        this.e = x8dVar;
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
                bvb bvbVar = (bvb) this.b;
                xjf xjfVar = (xjf) this.h;
                TLObject tLObject = (TLObject) this.c;
                List list = (List) this.d;
                yj0 yj0Var = (yj0) this.e;
                xjf xjfVar2 = (xjf) this.n;
                e eVar = (e) this.f;
                u5c u5cVar = (u5c) this.r;
                if (bvbVar == null) {
                    if (tLObject != null) {
                        vj0.h().c(((wq8) list.get(0)).c, new wd0(yj0Var, xjfVar2, (byte) 1));
                        vj0.h().h = new xo0(xjfVar, b);
                        vj0 h = vj0.h();
                        Activity parentActivity = eVar.getParentActivity();
                        l5 a = l5.a(yhf.w0);
                        yg2 yg2Var = new yg2((byte) 8, false);
                        yg2Var.f0((wq8) list.get(0));
                        h.k(parentActivity, a, u5cVar, Collections.singletonList(yg2Var.e()));
                        break;
                    }
                } else {
                    xjfVar.a(bvbVar);
                    break;
                }
                break;
            case 1:
                bvb bvbVar2 = (bvb) this.b;
                hp0 hp0Var = (hp0) this.h;
                TLObject tLObject2 = (TLObject) this.c;
                List list2 = (List) this.d;
                yj0 yj0Var2 = (yj0) this.e;
                hp0 hp0Var2 = (hp0) this.n;
                e eVar2 = (e) this.f;
                v5c v5cVar = (v5c) this.r;
                if (bvbVar2 == null) {
                    if (tLObject2 != null) {
                        vj0.h().c(((wq8) list2.get(0)).c, new wd0(yj0Var2, hp0Var2, (byte) 2));
                        vj0.h().h = new so0(hp0Var, (byte) 1);
                        vj0 h2 = vj0.h();
                        Activity parentActivity2 = eVar2.getParentActivity();
                        l5 a2 = l5.a(yhf.w0);
                        yg2 yg2Var2 = new yg2((byte) 8, false);
                        yg2Var2.f0((wq8) list2.get(0));
                        h2.k(parentActivity2, a2, v5cVar, Collections.singletonList(yg2Var2.e()));
                        break;
                    }
                } else {
                    hp0Var.a(bvbVar2);
                    break;
                }
                break;
            case 2:
                String[] strArr = (String[]) this.b;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) this.h;
                e61 e61Var = (e61) this.n;
                boolean[] zArr = (boolean[]) this.c;
                d dVar = (d) this.d;
                ImageView imageView = (ImageView) this.e;
                ave aveVar = (ave) this.f;
                int[] iArr = (int[]) this.r;
                if (!TextUtils.isEmpty(strArr[0].trim())) {
                    boolean z = zArr[0];
                    String str2 = strArr[0];
                    dVar.a(str2, new c72(str2, strArr, imageView, aveVar, z, iArr, e61Var, horizontalScrollView, zArr));
                    break;
                } else {
                    horizontalScrollView.setVisibility(8);
                    e61Var.setEnabled(false);
                    break;
                }
            case 3:
                e85 e85Var = (e85) this.b;
                a85 a85Var = (a85) this.h;
                y1d y1dVar = (y1d) this.n;
                String str3 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                String str4 = (String) ((f8a) this.e).a;
                m55 m55Var = (m55) this.f;
                z55 z55Var = (z55) this.r;
                if (!e85Var.c(a85Var, y1dVar, str3, bArr) || ((str = a85Var.e.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    m55Var.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    roe roeVar = new roe();
                    roeVar.session_id = y1dVar.id;
                    roeVar.client_id = str4;
                    e85Var.f.sendRequestTyped(roeVar, new mc((byte) 0), new d75(e85Var, m55Var, z55Var, y1dVar, str3, bArr, a85Var));
                    break;
                }
            case 4:
                e85 e85Var2 = (e85) this.b;
                z55 z55Var2 = (z55) this.h;
                y1d y1dVar2 = (y1d) this.n;
                String str5 = (String) this.c;
                byte[] bArr2 = (byte[]) this.d;
                a85 a85Var2 = (a85) this.e;
                jvd jvdVar = (jvd) this.f;
                m55 m55Var2 = (m55) this.r;
                e85Var2.getClass();
                try {
                    pm.h3(new lb7((Object) e85Var2, (Object) a85Var2, (Object) y1dVar2, (Object) str5, (Object) bArr2, (Object) e85.r(z55Var2, y1dVar2, str5, bArr2, a85Var2.a, a85Var2.b, a85Var2.d, jvdVar, e85Var2.f.getCurrentTime()), (Object) m55Var2, (byte) 10));
                    break;
                } catch (Exception e) {
                    pm.h3(new b75(m55Var2, e85.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                e85 e85Var3 = (e85) this.b;
                z55 z55Var3 = (z55) this.h;
                y1d y1dVar3 = (y1d) this.n;
                String str6 = (String) this.c;
                byte[] bArr3 = (byte[]) this.d;
                JSONArray jSONArray = (JSONArray) this.e;
                v8d v8dVar = (v8d) this.f;
                de2 de2Var = (de2) this.r;
                e85Var3.getClass();
                try {
                    pm.h3(new c75(e85Var3, str6, bArr3, y1dVar3, e85.s(z55Var3, y1dVar3, str6, bArr3, jSONArray, v8dVar.domain, null, null, e85Var3.f.getCurrentTime()), de2Var, z55Var3, jSONArray, v8dVar));
                    break;
                } catch (Exception e2) {
                    de2Var.a(null, e85.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                m76 m76Var = (m76) this.b;
                c cVar = (c) this.h;
                String str7 = (String) this.n;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                String str10 = (String) this.e;
                String str11 = (String) this.f;
                String str12 = (String) this.r;
                e85 e85Var4 = cVar.g;
                h76 h76Var = new h76(m76Var, str12, c == true ? 1 : 0);
                e85Var4.getClass();
                ooe ooeVar = new ooe();
                ooeVar.dapp_client_id = str7;
                ooeVar.manifest_url = str8;
                e85Var4.f.sendRequestTyped(ooeVar, new mc((byte) 0), new e75(e85Var4, h76Var, str9, str8, str10, str11));
                break;
            case 7:
                oj6 oj6Var = (oj6) this.h;
                bvb bvbVar3 = (bvb) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.n;
                String str13 = (String) this.d;
                qg2 qg2Var = (qg2) this.e;
                jpb jpbVar = (jpb) this.f;
                TLMethod tLMethod = (TLMethod) this.r;
                oj6Var.Q = false;
                if (bvbVar3 != null) {
                    String str14 = bvbVar3.text;
                    if (str14 != null) {
                        if (str14.contains("SESSION_PASSWORD_NEEDED")) {
                            ywd ywdVar = new ywd();
                            i3 = ((e) oj6Var.n0).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(ywdVar, new fx3(oj6Var, str13, (byte) 24), 10);
                        } else if (bvbVar3.text.contains("PHONE_NUMBER_INVALID")) {
                            pj6.Q1(oj6Var.n0, str13, qg2Var, false);
                        } else if (bvbVar3.text.contains("PHONE_PASSWORD_FLOOD")) {
                            oj6Var.n0.P1(md6.M0(2131745599, null), md6.M0(2131750605, "FloodWait"));
                        } else if (bvbVar3.text.contains("PHONE_NUMBER_FLOOD")) {
                            oj6Var.n0.P1(md6.M0(2131745599, null), md6.M0(2131746818, "PhoneNumberFlood"));
                        } else if (bvbVar3.text.contains("PHONE_NUMBER_BANNED")) {
                            pj6.Q1(oj6Var.n0, str13, qg2Var, true);
                        } else if (bvbVar3.text.contains("PHONE_CODE_EMPTY") || bvbVar3.text.contains("PHONE_CODE_INVALID")) {
                            oj6Var.n0.P1(md6.M0(2131745599, null), md6.M0(2131748825, null));
                        } else if (bvbVar3.text.contains("PHONE_CODE_EXPIRED")) {
                            oj6Var.n0.a2(0, true, null, true);
                            oj6Var.n0.P1(md6.M0(2131745599, null), md6.M0(2131751944, "CodeExpired"));
                        } else if (bvbVar3.text.startsWith("FLOOD_WAIT")) {
                            oj6Var.n0.P1(md6.M0(2131745599, null), md6.M0(2131750605, "FloodWait"));
                        } else if ("SIM_STATUS_REQUIRED".equals(bvbVar3.text) && jpbVar.sim_status == null && oj6Var.n0.J == 0) {
                            oj6Var.a0 = str13;
                            pm.h3(new fj6(oj6Var, (byte) 3));
                        } else {
                            if (bvbVar3.text.startsWith("SIM_")) {
                                String str15 = bvbVar3.text;
                                String f = x98.g().f("+" + str13);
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
                                        if (oj6Var.n0.getParentActivity() != null) {
                                            pj6 pj6Var = oj6Var.n0;
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pj6Var.getParentActivity());
                                            alertDialog$Builder.a.V = md6.M0(2131744832, null);
                                            alertDialog$Builder.a.X = pm.X2(md6.a0(null, null, i2, f));
                                            alertDialog$Builder.j(md6.M0(2131747363, null), null);
                                            pj6Var.showDialog(alertDialog$Builder.a);
                                        }
                                        s98.q(bvbVar3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case 1:
                                        Activity parentActivity3 = oj6Var.n0.getParentActivity();
                                        if (parentActivity3 != null) {
                                            oj6Var.c0 = f;
                                            if (!oj6Var.b0 || v4.j(a.b) || parentActivity3.shouldShowRequestPermissionRationale(v4.l())) {
                                                pj6 pj6Var2 = oj6Var.n0;
                                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity3);
                                                alertDialog$Builder2.a.V = md6.M0(2131744832, null);
                                                alertDialog$Builder2.a.X = pm.X2(md6.a0(null, null, 2131744814, f));
                                                alertDialog$Builder2.j(md6.M0(2131744834, null), new kg(parentActivity3, (byte) 3));
                                                alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                                                pj6Var2.showDialog(alertDialog$Builder2.a);
                                            } else {
                                                oj6Var.v();
                                            }
                                        }
                                        s98.q(bvbVar3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case 2:
                                        i2 = 2131744816;
                                        if (oj6Var.n0.getParentActivity() != null) {
                                        }
                                        s98.q(bvbVar3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case 3:
                                        i2 = 2131744817;
                                        if (oj6Var.n0.getParentActivity() != null) {
                                        }
                                        s98.q(bvbVar3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                }
                            }
                            if (bvbVar3.code != -1000) {
                                i = ((e) oj6Var.n0).currentAccount;
                                sk.c0(i, bvbVar3, oj6Var.n0, tLMethod, (String) qg2Var.d);
                            }
                        }
                    }
                } else if (tLObject3 instanceof fhd) {
                    hgd hgdVar = ((fhd) tLObject3).authorization;
                    boolean z2 = hgdVar instanceof jgd;
                    pj6 pj6Var3 = oj6Var.n0;
                    if (z2) {
                        jgd jgdVar = (jgd) hgdVar;
                        pj6Var3.v0 = jgdVar.sim_check_required;
                        skd skdVar = jgdVar.terms_of_service;
                        if (skdVar != null) {
                            pj6Var3.y0 = skdVar;
                        }
                        pj6Var3.a2(5, true, bundle, false);
                    } else {
                        pj6Var3.S1((igd) hgdVar, false);
                    }
                } else {
                    oj6Var.n0.F1(bundle, (qgd) tLObject3, true);
                }
                pj6 pj6Var4 = oj6Var.n0;
                if (!pj6Var4.x0) {
                    pj6Var4.O1(false, true);
                    break;
                }
                break;
            case 8:
                hg7 hg7Var = (hg7) this.b;
                xj6 xj6Var = (xj6) this.h;
                ArrayList arrayList = (ArrayList) this.n;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = (ArrayList) this.f;
                HashMap hashMap = (HashMap) this.r;
                is7 notificationsController = hg7Var.getNotificationsController();
                Collection values = hashMap.values();
                notificationsController.getMessagesController().o4(arrayList3, true);
                notificationsController.getMessagesController().h4(arrayList4, true);
                notificationsController.getMessagesController().l4(arrayList5);
                is7.o0.b(new wf7(notificationsController, arrayList, xj6Var, arrayList2, values));
                break;
            case 9:
                m7g m7gVar = (m7g) this.h;
                bvb bvbVar4 = (bvb) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLObject tLObject5 = (TLObject) this.n;
                um1 um1Var = (um1) this.d;
                String str16 = (String) this.e;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.f;
                fv fvVar = (fv) this.r;
                m7gVar.getClass();
                boolean z3 = bvbVar4 != null && "USERNAME_PURCHASE_AVAILABLE".equals(bvbVar4.text);
                if (tLObject4 == null && (bvbVar4 != null || !dja.b(xfb.b, tLObject5))) {
                    s5e s5eVar = new s5e();
                    s5eVar.username = str16;
                    fvVar.b = new ns2(connectionsManager, connectionsManager.sendRequest(s5eVar, new oj1((Object) m7gVar, (Object) um1Var, z3, (byte) 12)), (byte) 3);
                    fvVar.d();
                    break;
                } else {
                    um1Var.a(tLObject4, Boolean.valueOf(z3));
                    break;
                }
                break;
            case 10:
                TLObject tLObject6 = (TLObject) this.c;
                wq8 wq8Var = (wq8) this.h;
                yj0 yj0Var3 = (yj0) this.e;
                rw4 rw4Var = (rw4) this.n;
                Activity activity = (Activity) this.f;
                x5c x5cVar = (x5c) this.r;
                List list3 = (List) this.d;
                bvb bvbVar5 = (bvb) this.b;
                if (!dja.b(xfb.b, tLObject6)) {
                    boolean b3 = dja.b(xfb.a, tLObject6);
                    Boolean bool = Boolean.FALSE;
                    if (!b3) {
                        rw4Var.a(bool, bvbVar5 != null ? bvbVar5.text : "SERVER_ERROR");
                        break;
                    } else {
                        rw4Var.a(bool, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    vj0.h().c(wq8Var.c, new wd0(yj0Var3, rw4Var, (byte) 4));
                    vj0.h().h = new bua(rw4Var, (byte) 3);
                    vj0 h3 = vj0.h();
                    l5 a3 = l5.a(yhf.w0);
                    yg2 yg2Var3 = new yg2((byte) 8, false);
                    yg2Var3.f0((wq8) list3.get(0));
                    h3.k(activity, a3, x5cVar, Collections.singletonList(yg2Var3.e()));
                    break;
                }
            case 11:
                TLObject tLObject7 = (TLObject) this.c;
                wq8 wq8Var2 = (wq8) this.h;
                yj0 yj0Var4 = (yj0) this.e;
                de2 de2Var2 = (de2) this.n;
                Activity activity2 = (Activity) this.f;
                y5c y5cVar = (y5c) this.r;
                List list4 = (List) this.d;
                bvb bvbVar6 = (bvb) this.b;
                if (!dja.b(xfb.b, tLObject7)) {
                    boolean b4 = dja.b(xfb.a, tLObject7);
                    Boolean bool2 = Boolean.FALSE;
                    if (!b4) {
                        de2Var2.a(bool2, bvbVar6 != null ? bvbVar6.text : "SERVER_ERROR");
                        break;
                    } else {
                        de2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    vj0.h().c(wq8Var2.c, new wd0(yj0Var4, de2Var2, (byte) 5));
                    vj0.h().h = new aua(de2Var2, b2);
                    vj0 h4 = vj0.h();
                    l5 a4 = l5.a(yhf.w0);
                    yg2 yg2Var4 = new yg2((byte) 8, false);
                    yg2Var4.f0((wq8) list4.get(0));
                    h4.k(activity2, a4, y5cVar, Collections.singletonList(yg2Var4.e()));
                    break;
                }
            default:
                ((UserInfoActivity) this.h).m0((bvb) this.b, (TLMethod) this.n, (wfb) this.d, (x8d) this.e, (TLObject) this.c, (int[]) this.f, (ArrayList) this.r);
                break;
        }
    }

    public /* synthetic */ bp0(Object obj, bvb bvbVar, TLObject tLObject, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.h = obj;
        this.b = bvbVar;
        this.c = tLObject;
        this.n = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.r = obj6;
    }

    public /* synthetic */ bp0(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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

    public /* synthetic */ bp0(TLObject tLObject, wq8 wq8Var, yj0 yj0Var, qjf qjfVar, Activity activity, r5c r5cVar, List list, bvb bvbVar, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = wq8Var;
        this.e = yj0Var;
        this.n = qjfVar;
        this.f = activity;
        this.r = r5cVar;
        this.d = list;
        this.b = bvbVar;
    }

    public /* synthetic */ bp0(bvb bvbVar, xjf xjfVar, TLObject tLObject, List list, yj0 yj0Var, xjf xjfVar2, e eVar, r5c r5cVar, byte b) {
        this.a = b;
        this.b = bvbVar;
        this.h = xjfVar;
        this.c = tLObject;
        this.d = list;
        this.e = yj0Var;
        this.n = xjfVar2;
        this.f = eVar;
        this.r = r5cVar;
    }
}
