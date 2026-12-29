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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ lp0(UserInfoActivity userInfoActivity, TLRPC.TL_error tL_error, TLMethod tLMethod, osb osbVar, l2d l2dVar, TLObject tLObject, int[] iArr, ArrayList arrayList) {
        this.a = (byte) 12;
        this.h = userInfoActivity;
        this.b = tL_error;
        this.n = tLMethod;
        this.d = osbVar;
        this.e = l2dVar;
        this.c = tLObject;
        this.f = iArr;
        this.r = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x038f  */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.String, re] */
    /* JADX WARN: Type inference failed for: r6v14 */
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
        psb psbVar = psb.a;
        byte b2 = 3;
        psb psbVar2 = psb.b;
        Object obj = this.r;
        Object obj2 = this.f;
        Object obj3 = this.c;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.n;
        Object obj7 = this.b;
        Object obj8 = this.h;
        boolean z = false;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj7;
                ubf ubfVar = (ubf) obj8;
                TLObject tLObject = (TLObject) obj3;
                List list = (List) obj5;
                fk0 fk0Var = (fk0) obj4;
                ubf ubfVar2 = (ubf) obj6;
                e eVar = (e) obj2;
                gbc gbcVar = (gbc) obj;
                if (tL_error == null) {
                    if (tLObject != null) {
                        ck0.h().c(((zy8) list.get(0)).c, new ce0(fk0Var, ubfVar2, (byte) 1));
                        ck0.h().h = new gp0(ubfVar, (byte) 2);
                        ck0 h = ck0.h();
                        Activity parentActivity = eVar.getParentActivity();
                        j5 a = j5.a(t9f.w0);
                        gj2 gj2Var = new gj2((byte) 9, false);
                        gj2Var.l0((zy8) list.get(0));
                        h.k(parentActivity, a, gbcVar, Collections.singletonList(gj2Var.r()));
                        break;
                    }
                } else {
                    ubfVar.a(tL_error);
                    break;
                }
                break;
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                rp0 rp0Var = (rp0) obj8;
                TLObject tLObject2 = (TLObject) obj3;
                List list2 = (List) obj5;
                fk0 fk0Var2 = (fk0) obj4;
                rp0 rp0Var2 = (rp0) obj6;
                e eVar2 = (e) obj2;
                hbc hbcVar = (hbc) obj;
                if (tL_error2 == null) {
                    if (tLObject2 != null) {
                        ck0.h().c(((zy8) list2.get(0)).c, new ce0(fk0Var2, rp0Var2, (byte) 2));
                        ck0.h().h = new cp0(rp0Var, (byte) 1);
                        ck0 h2 = ck0.h();
                        Activity parentActivity2 = eVar2.getParentActivity();
                        j5 a2 = j5.a(t9f.w0);
                        gj2 gj2Var2 = new gj2((byte) 9, false);
                        gj2Var2.l0((zy8) list2.get(0));
                        h2.k(parentActivity2, a2, hbcVar, Collections.singletonList(gj2Var2.r()));
                        break;
                    }
                } else {
                    rp0Var.a(tL_error2);
                    break;
                }
                break;
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                w61 w61Var = (w61) obj6;
                boolean[] zArr = (boolean[]) obj3;
                d dVar = (d) obj5;
                ImageView imageView = (ImageView) obj4;
                ule uleVar = (ule) obj2;
                int[] iArr = (int[]) obj;
                if (!TextUtils.isEmpty(strArr[0].trim())) {
                    boolean z2 = zArr[0];
                    String str2 = strArr[0];
                    dVar.a(str2, new z82(str2, strArr, imageView, uleVar, z2, iArr, w61Var, horizontalScrollView, zArr));
                    break;
                } else {
                    horizontalScrollView.setVisibility(8);
                    w61Var.setEnabled(false);
                    break;
                }
            case 3:
                uc5 uc5Var = (uc5) obj7;
                qc5 qc5Var = (qc5) obj8;
                lvc lvcVar = (lvc) obj6;
                String str3 = (String) obj3;
                byte[] bArr = (byte[]) obj5;
                String str4 = (String) ((zzf) obj4).b;
                ca5 ca5Var = (ca5) obj2;
                pa5 pa5Var = (pa5) obj;
                if (!uc5Var.c(qc5Var, lvcVar, str3, bArr) || ((str = qc5Var.e.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    ca5Var.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    jfe jfeVar = new jfe();
                    jfeVar.session_id = lvcVar.id;
                    jfeVar.client_id = str4;
                    uc5Var.f.sendRequestTyped(jfeVar, new lc((byte) 0), new ub5(uc5Var, ca5Var, pa5Var, lvcVar, str3, bArr, qc5Var));
                    break;
                }
                break;
            case 4:
                uc5 uc5Var2 = (uc5) obj7;
                pa5 pa5Var2 = (pa5) obj8;
                lvc lvcVar2 = (lvc) obj6;
                String str5 = (String) obj3;
                byte[] bArr2 = (byte[]) obj5;
                qc5 qc5Var2 = (qc5) obj4;
                cmd cmdVar = (cmd) obj2;
                ca5 ca5Var2 = (ca5) obj;
                uc5Var2.getClass();
                try {
                    nm.h3(new di7((Object) uc5Var2, (Object) qc5Var2, (Object) lvcVar2, (Object) str5, (Object) bArr2, (Object) uc5.r(pa5Var2, lvcVar2, str5, bArr2, qc5Var2.a, qc5Var2.b, qc5Var2.d, cmdVar, uc5Var2.f.getCurrentTime()), (Object) ca5Var2, (byte) 9));
                    break;
                } catch (Exception e) {
                    nm.h3(new tb5(ca5Var2, uc5.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                uc5 uc5Var3 = (uc5) obj7;
                pa5 pa5Var3 = (pa5) obj8;
                lvc lvcVar3 = (lvc) obj6;
                String str6 = (String) obj3;
                byte[] bArr3 = (byte[]) obj5;
                JSONArray jSONArray = (JSONArray) obj4;
                j2d j2dVar = (j2d) obj2;
                kg2 kg2Var = (kg2) obj;
                uc5Var3.getClass();
                try {
                    nm.h3(new sb5(uc5Var3, str6, bArr3, lvcVar3, uc5.s(pa5Var3, lvcVar3, str6, bArr3, jSONArray, j2dVar.domain, null, null, uc5Var3.f.getCurrentTime()), kg2Var, pa5Var3, jSONArray, j2dVar));
                    break;
                } catch (Exception e2) {
                    kg2Var.a(null, uc5.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str7 = (String) obj3;
                uc5 uc5Var4 = ((c) obj8).g;
                yc6 yc6Var = new yc6((dd6) obj7, (String) obj, (byte) 1);
                uc5Var4.getClass();
                gfe gfeVar = new gfe();
                gfeVar.dapp_client_id = (String) obj6;
                gfeVar.manifest_url = str7;
                uc5Var4.f.sendRequestTyped(gfeVar, new lc((byte) 0), new rb5(uc5Var4, yc6Var, (String) obj5, str7, (String) obj4, (String) obj2));
                break;
            case 7:
                jp6 jp6Var = (jp6) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj3;
                Bundle bundle = (Bundle) obj6;
                String str8 = (String) obj5;
                cl2 cl2Var = (cl2) obj4;
                tzb tzbVar = (tzb) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                kp6 kp6Var = jp6Var.m0;
                jp6Var.Q = false;
                if (tL_error3 != null) {
                    String str9 = tL_error3.text;
                    if (str9 != null) {
                        if (str9.contains("SESSION_PASSWORD_NEEDED")) {
                            rnd rndVar = new rnd();
                            i3 = ((e) kp6Var).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(rndVar, new j04(jp6Var, str8, (byte) 24), 10);
                        } else if (tL_error3.text.contains("PHONE_NUMBER_INVALID")) {
                            kp6.Q1(kp6Var, str8, cl2Var, false);
                        } else if (tL_error3.text.contains("PHONE_PASSWORD_FLOOD")) {
                            kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131750605, "FloodWait"));
                        } else if (tL_error3.text.contains("PHONE_NUMBER_FLOOD")) {
                            kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131746818, "PhoneNumberFlood"));
                        } else if (tL_error3.text.contains("PHONE_NUMBER_BANNED")) {
                            kp6.Q1(kp6Var, str8, cl2Var, true);
                        } else if (tL_error3.text.contains("PHONE_CODE_EMPTY") || tL_error3.text.contains("PHONE_CODE_INVALID")) {
                            kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131748825, null));
                        } else if (tL_error3.text.contains("PHONE_CODE_EXPIRED")) {
                            kp6Var.a2(0, true, null, true);
                            kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, "CodeExpired"));
                        } else if (tL_error3.text.startsWith("FLOOD_WAIT")) {
                            kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131750605, "FloodWait"));
                        } else if ("SIM_STATUS_REQUIRED".equals(tL_error3.text) && tzbVar.sim_status == null && kp6Var.J == 0) {
                            jp6Var.a0 = str8;
                            nm.h3(new ap6(jp6Var, (byte) 4));
                        } else {
                            if (tL_error3.text.startsWith("SIM_")) {
                                String str10 = tL_error3.text;
                                f = kh8.g().f("+" + str8);
                                str10.getClass();
                                switch (str10) {
                                    case "SIM_UNSUPPORTED":
                                        r6 = 0;
                                        i2 = 2131744814;
                                        if (kp6Var.getParentActivity() != null) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kp6Var.getParentActivity());
                                            String M0 = fj6.M0(2131744832, r6);
                                            ze zeVar = alertDialog$Builder.a;
                                            zeVar.V = M0;
                                            zeVar.X = nm.X2(fj6.a0(r6, r6, i2, f));
                                            alertDialog$Builder.j(fj6.M0(2131747363, r6), r6);
                                            kp6Var.showDialog(zeVar);
                                        }
                                        y69.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case "SIM_PERMISSION_REQUIRED":
                                        Activity parentActivity3 = kp6Var.getParentActivity();
                                        if (parentActivity3 != null) {
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity3);
                                            String M02 = fj6.M0(2131744832, null);
                                            ze zeVar2 = alertDialog$Builder2.a;
                                            zeVar2.V = M02;
                                            zeVar2.X = nm.X2(fj6.a0(null, null, 2131744815, f));
                                            alertDialog$Builder2.j(fj6.M0(2131744834, null), new ao6(jp6Var, parentActivity3, (byte) 4));
                                            alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                            kp6Var.showDialog(zeVar2);
                                        }
                                        y69.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case "SIM_NUMBER_MISMATCH":
                                        i2 = 2131744816;
                                        r6 = 0;
                                        if (kp6Var.getParentActivity() != null) {
                                        }
                                        y69.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case "SIM_NOT_PRESENT":
                                        i2 = 2131744817;
                                        r6 = 0;
                                        if (kp6Var.getParentActivity() != null) {
                                        }
                                        y69.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                }
                            }
                            if (tL_error3.code != -1000) {
                                i = ((e) kp6Var).currentAccount;
                                qk.c0(i, tL_error3, kp6Var, tLMethod, (String) cl2Var.c);
                            }
                        }
                    }
                } else if (tLObject3 instanceof a9d) {
                    c8d c8dVar = ((a9d) tLObject3).authorization;
                    if (c8dVar instanceof e8d) {
                        e8d e8dVar = (e8d) c8dVar;
                        kp6Var.v0 = e8dVar.sim_check_required;
                        icd icdVar = e8dVar.terms_of_service;
                        if (icdVar != null) {
                            kp6Var.y0 = icdVar;
                        }
                        kp6Var.a2(5, true, bundle, false);
                    } else {
                        kp6Var.S1((d8d) c8dVar, false);
                    }
                } else {
                    kp6Var.F1(bundle, (l8d) tLObject3, true);
                }
                if (!kp6Var.x0) {
                    kp6Var.O1(false, true);
                    break;
                }
                break;
            case 8:
                dz7 notificationsController = ((cn7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().o4((ArrayList) obj5, true);
                notificationsController.getMessagesController().h4((ArrayList) obj4, true);
                notificationsController.getMessagesController().l4((ArrayList) obj2);
                dz7.o0.b(new rm7(notificationsController, (ArrayList) obj6, (sp6) obj8, (ArrayList) obj3, values));
                break;
            case 9:
                ov7 ov7Var = (ov7) obj8;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                TLObject tLObject4 = (TLObject) obj3;
                TLObject tLObject5 = (TLObject) obj6;
                ao1 ao1Var = (ao1) obj5;
                String str11 = (String) obj4;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                ev evVar = (ev) obj;
                ov7Var.getClass();
                if (tL_error4 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error4.text)) {
                    z = true;
                }
                if (tLObject4 == null && (tL_error4 != null || !mob.d(psbVar2, tLObject5))) {
                    lwd lwdVar = new lwd();
                    lwdVar.username = str11;
                    evVar.b = new gv2(connectionsManager, connectionsManager.sendRequest(lwdVar, new mk1((Object) ov7Var, (Object) ao1Var, z, (byte) 12)), (byte) 5);
                    evVar.d();
                    break;
                } else {
                    ao1Var.a(tLObject4, Boolean.valueOf(z));
                    break;
                }
            case 10:
                TLObject tLObject6 = (TLObject) obj3;
                zy8 zy8Var = (zy8) obj8;
                fk0 fk0Var3 = (fk0) obj4;
                b15 b15Var = (b15) obj6;
                Activity activity = (Activity) obj2;
                jbc jbcVar = (jbc) obj;
                List list3 = (List) obj5;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (!mob.d(psbVar2, tLObject6)) {
                    boolean d = mob.d(psbVar, tLObject6);
                    Boolean bool = Boolean.FALSE;
                    if (!d) {
                        b15Var.a(bool, tL_error5 != null ? tL_error5.text : "SERVER_ERROR");
                        break;
                    } else {
                        b15Var.a(bool, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    ck0.h().c(zy8Var.c, new ce0(fk0Var3, b15Var, (byte) 4));
                    ck0.h().h = new y5b(b15Var, (byte) 3);
                    ck0 h3 = ck0.h();
                    j5 a3 = j5.a(t9f.w0);
                    gj2 gj2Var3 = new gj2((byte) 9, false);
                    gj2Var3.l0((zy8) list3.get(0));
                    h3.k(activity, a3, jbcVar, Collections.singletonList(gj2Var3.r()));
                    break;
                }
            case 11:
                TLObject tLObject7 = (TLObject) obj3;
                zy8 zy8Var2 = (zy8) obj8;
                fk0 fk0Var4 = (fk0) obj4;
                kg2 kg2Var2 = (kg2) obj6;
                Activity activity2 = (Activity) obj2;
                kbc kbcVar = (kbc) obj;
                List list4 = (List) obj5;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj7;
                if (!mob.d(psbVar2, tLObject7)) {
                    boolean d2 = mob.d(psbVar, tLObject7);
                    Boolean bool2 = Boolean.FALSE;
                    if (!d2) {
                        kg2Var2.a(bool2, tL_error6 != null ? tL_error6.text : "SERVER_ERROR");
                        break;
                    } else {
                        kg2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    ck0.h().c(zy8Var2.c, new ce0(fk0Var4, kg2Var2, (byte) 5));
                    ck0.h().h = new x5b(kg2Var2, b2);
                    ck0 h4 = ck0.h();
                    j5 a4 = j5.a(t9f.w0);
                    gj2 gj2Var4 = new gj2((byte) 9, false);
                    gj2Var4.l0((zy8) list4.get(0));
                    h4.k(activity2, a4, kbcVar, Collections.singletonList(gj2Var4.r()));
                    break;
                }
            default:
                ((UserInfoActivity) obj8).o0((TLRPC.TL_error) obj7, (TLMethod) obj6, (osb) obj5, (l2d) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj);
                break;
        }
    }

    public /* synthetic */ lp0(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.h = obj;
        this.b = tL_error;
        this.c = tLObject;
        this.n = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.r = obj6;
    }

    public /* synthetic */ lp0(TLObject tLObject, zy8 zy8Var, fk0 fk0Var, nbf nbfVar, Activity activity, dbc dbcVar, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = zy8Var;
        this.e = fk0Var;
        this.n = nbfVar;
        this.f = activity;
        this.r = dbcVar;
        this.d = list;
        this.b = tL_error;
    }

    public /* synthetic */ lp0(TLRPC.TL_error tL_error, ubf ubfVar, TLObject tLObject, List list, fk0 fk0Var, ubf ubfVar2, e eVar, dbc dbcVar, byte b) {
        this.a = b;
        this.b = tL_error;
        this.h = ubfVar;
        this.c = tLObject;
        this.d = list;
        this.e = fk0Var;
        this.n = ubfVar2;
        this.f = eVar;
        this.r = dbcVar;
    }

    public /* synthetic */ lp0(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
}
