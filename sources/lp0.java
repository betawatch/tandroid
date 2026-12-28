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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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

    public /* synthetic */ lp0(UserInfoActivity userInfoActivity, TLRPC.TL_error tL_error, TLMethod tLMethod, gqb gqbVar, rzc rzcVar, TLObject tLObject, int[] iArr, ArrayList arrayList) {
        this.a = (byte) 12;
        this.h = userInfoActivity;
        this.b = tL_error;
        this.n = tLMethod;
        this.d = gqbVar;
        this.e = rzcVar;
        this.c = tLObject;
        this.f = iArr;
        this.r = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x038e  */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.String, re] */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        int i;
        String f;
        ?? r7;
        int i2;
        int i3;
        byte b = this.a;
        hqb hqbVar = hqb.a;
        hqb hqbVar2 = hqb.b;
        byte b2 = 3;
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
                d8f d8fVar = (d8f) obj8;
                TLObject tLObject = (TLObject) obj3;
                List list = (List) obj5;
                fk0 fk0Var = (fk0) obj4;
                d8f d8fVar2 = (d8f) obj6;
                e eVar = (e) obj2;
                p8c p8cVar = (p8c) obj;
                if (tL_error == null) {
                    if (tLObject != null) {
                        ck0.h().c(((ix8) list.get(0)).c, new ce0(fk0Var, d8fVar2, (byte) 1));
                        ck0.h().h = new gp0(d8fVar, (byte) 2);
                        ck0 h = ck0.h();
                        Activity parentActivity = eVar.getParentActivity();
                        j5 a = j5.a(b6f.w0);
                        fj2 fj2Var = new fj2((byte) 9, false);
                        fj2Var.m0((ix8) list.get(0));
                        h.k(parentActivity, a, p8cVar, Collections.singletonList(fj2Var.r()));
                        break;
                    }
                } else {
                    d8fVar.a(tL_error);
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
                q8c q8cVar = (q8c) obj;
                if (tL_error2 == null) {
                    if (tLObject2 != null) {
                        ck0.h().c(((ix8) list2.get(0)).c, new ce0(fk0Var2, rp0Var2, (byte) 2));
                        ck0.h().h = new cp0(rp0Var, (byte) 1);
                        ck0 h2 = ck0.h();
                        Activity parentActivity2 = eVar2.getParentActivity();
                        j5 a2 = j5.a(b6f.w0);
                        fj2 fj2Var2 = new fj2((byte) 9, false);
                        fj2Var2.m0((ix8) list2.get(0));
                        h2.k(parentActivity2, a2, q8cVar, Collections.singletonList(fj2Var2.r()));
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
                v61 v61Var = (v61) obj6;
                boolean[] zArr = (boolean[]) obj3;
                d dVar = (d) obj5;
                ImageView imageView = (ImageView) obj4;
                wie wieVar = (wie) obj2;
                int[] iArr = (int[]) obj;
                if (!TextUtils.isEmpty(strArr[0].trim())) {
                    boolean z2 = zArr[0];
                    String str2 = strArr[0];
                    dVar.a(str2, new y82(str2, strArr, imageView, wieVar, z2, iArr, v61Var, horizontalScrollView, zArr));
                    break;
                } else {
                    horizontalScrollView.setVisibility(8);
                    v61Var.setEnabled(false);
                    break;
                }
            case 3:
                sc5 sc5Var = (sc5) obj7;
                oc5 oc5Var = (oc5) obj8;
                ssc sscVar = (ssc) obj6;
                String str3 = (String) obj3;
                byte[] bArr = (byte[]) obj5;
                String str4 = (String) ((ewf) obj4).b;
                aa5 aa5Var = (aa5) obj2;
                oa5 oa5Var = (oa5) obj;
                if (!sc5Var.c(oc5Var, sscVar, str3, bArr) || ((str = oc5Var.e.client_id) != null && !str4.equalsIgnoreCase(str))) {
                    aa5Var.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                } else {
                    nce nceVar = new nce();
                    nceVar.session_id = sscVar.id;
                    nceVar.client_id = str4;
                    sc5Var.f.sendRequestTyped(nceVar, new lc((byte) 0), new sb5(sc5Var, aa5Var, oa5Var, sscVar, str3, bArr, oc5Var));
                    break;
                }
                break;
            case 4:
                sc5 sc5Var2 = (sc5) obj7;
                oa5 oa5Var2 = (oa5) obj8;
                ssc sscVar2 = (ssc) obj6;
                String str5 = (String) obj3;
                byte[] bArr2 = (byte[]) obj5;
                oc5 oc5Var2 = (oc5) obj4;
                ijd ijdVar = (ijd) obj2;
                aa5 aa5Var2 = (aa5) obj;
                sc5Var2.getClass();
                try {
                    nm.h3(new xg7((Object) sc5Var2, (Object) oc5Var2, (Object) sscVar2, (Object) str5, (Object) bArr2, (Object) sc5.r(oa5Var2, sscVar2, str5, bArr2, oc5Var2.a, oc5Var2.b, oc5Var2.d, ijdVar, sc5Var2.f.getCurrentTime()), (Object) aa5Var2, (byte) 9));
                    break;
                } catch (Exception e) {
                    nm.h3(new rb5(aa5Var2, sc5.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                sc5 sc5Var3 = (sc5) obj7;
                oa5 oa5Var3 = (oa5) obj8;
                ssc sscVar3 = (ssc) obj6;
                String str6 = (String) obj3;
                byte[] bArr3 = (byte[]) obj5;
                JSONArray jSONArray = (JSONArray) obj4;
                pzc pzcVar = (pzc) obj2;
                jg2 jg2Var = (jg2) obj;
                sc5Var3.getClass();
                try {
                    nm.h3(new qb5(sc5Var3, str6, bArr3, sscVar3, sc5.s(oa5Var3, sscVar3, str6, bArr3, jSONArray, pzcVar.domain, null, null, sc5Var3.f.getCurrentTime()), jg2Var, oa5Var3, jSONArray, pzcVar));
                    break;
                } catch (Exception e2) {
                    jg2Var.a(null, sc5.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str7 = (String) obj3;
                sc5 sc5Var4 = ((c) obj8).g;
                uc6 uc6Var = new uc6((zc6) obj7, (String) obj, (byte) 1);
                sc5Var4.getClass();
                kce kceVar = new kce();
                kceVar.dapp_client_id = (String) obj6;
                kceVar.manifest_url = str7;
                sc5Var4.f.sendRequestTyped(kceVar, new lc((byte) 0), new pb5(sc5Var4, uc6Var, (String) obj5, str7, (String) obj4, (String) obj2));
                break;
            case 7:
                oo6 oo6Var = (oo6) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj3;
                Bundle bundle = (Bundle) obj6;
                String str8 = (String) obj5;
                bl2 bl2Var = (bl2) obj4;
                lxb lxbVar = (lxb) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                po6 po6Var = oo6Var.m0;
                oo6Var.Q = false;
                if (tL_error3 != null) {
                    String str9 = tL_error3.text;
                    if (str9 != null) {
                        if (str9.contains("SESSION_PASSWORD_NEEDED")) {
                            wkd wkdVar = new wkd();
                            i3 = ((e) po6Var).currentAccount;
                            ConnectionsManager.getInstance(i3).sendRequest(wkdVar, new i04(oo6Var, str8, (byte) 24), 10);
                        } else if (tL_error3.text.contains("PHONE_NUMBER_INVALID")) {
                            po6.Q1(po6Var, str8, bl2Var, false);
                        } else if (tL_error3.text.contains("PHONE_PASSWORD_FLOOD")) {
                            po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131750605, "FloodWait"));
                        } else if (tL_error3.text.contains("PHONE_NUMBER_FLOOD")) {
                            po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131746851, "PhoneNumberFlood"));
                        } else if (tL_error3.text.contains("PHONE_NUMBER_BANNED")) {
                            po6.Q1(po6Var, str8, bl2Var, true);
                        } else if (tL_error3.text.contains("PHONE_CODE_EMPTY") || tL_error3.text.contains("PHONE_CODE_INVALID")) {
                            po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131748825, null));
                        } else if (tL_error3.text.contains("PHONE_CODE_EXPIRED")) {
                            po6Var.a2(0, true, null, true);
                            po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, "CodeExpired"));
                        } else if (tL_error3.text.startsWith("FLOOD_WAIT")) {
                            po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131750605, "FloodWait"));
                        } else if ("SIM_STATUS_REQUIRED".equals(tL_error3.text) && lxbVar.sim_status == null && po6Var.J == 0) {
                            oo6Var.a0 = str8;
                            nm.h3(new fo6(oo6Var, (byte) 4));
                        } else {
                            if (tL_error3.text.startsWith("SIM_")) {
                                String str10 = tL_error3.text;
                                f = sf8.g().f("+" + str8);
                                str10.getClass();
                                switch (str10) {
                                    case "SIM_UNSUPPORTED":
                                        r7 = 0;
                                        i2 = 2131744847;
                                        if (po6Var.getParentActivity() != null) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(po6Var.getParentActivity());
                                            String M0 = ki6.M0(2131744865, r7);
                                            ze zeVar = alertDialog$Builder.a;
                                            zeVar.V = M0;
                                            zeVar.X = nm.X2(ki6.a0(r7, r7, i2, f));
                                            alertDialog$Builder.j(ki6.M0(2131747396, r7), r7);
                                            po6Var.showDialog(zeVar);
                                        }
                                        g59.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case "SIM_PERMISSION_REQUIRED":
                                        Activity parentActivity3 = po6Var.getParentActivity();
                                        if (parentActivity3 != null) {
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(parentActivity3);
                                            String M02 = ki6.M0(2131744865, null);
                                            ze zeVar2 = alertDialog$Builder2.a;
                                            zeVar2.V = M02;
                                            zeVar2.X = nm.X2(ki6.a0(null, null, 2131744848, f));
                                            alertDialog$Builder2.j(ki6.M0(2131744867, null), new ln6(oo6Var, parentActivity3, b2));
                                            alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                                            po6Var.showDialog(zeVar2);
                                        }
                                        g59.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case "SIM_NUMBER_MISMATCH":
                                        i2 = 2131744849;
                                        r7 = 0;
                                        if (po6Var.getParentActivity() != null) {
                                        }
                                        g59.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                    case "SIM_NOT_PRESENT":
                                        i2 = 2131744850;
                                        r7 = 0;
                                        if (po6Var.getParentActivity() != null) {
                                        }
                                        g59.r(tL_error3.text, new StringBuilder("sendCode refused by the SIM: "));
                                        break;
                                }
                            }
                            if (tL_error3.code != -1000) {
                                i = ((e) po6Var).currentAccount;
                                qk.c0(i, tL_error3, po6Var, tLMethod, (String) bl2Var.c);
                            }
                        }
                    }
                } else if (tLObject3 instanceof g6d) {
                    i5d i5dVar = ((g6d) tLObject3).authorization;
                    if (i5dVar instanceof k5d) {
                        k5d k5dVar = (k5d) i5dVar;
                        po6Var.v0 = k5dVar.sim_check_required;
                        o9d o9dVar = k5dVar.terms_of_service;
                        if (o9dVar != null) {
                            po6Var.y0 = o9dVar;
                        }
                        po6Var.a2(5, true, bundle, false);
                    } else {
                        po6Var.S1((j5d) i5dVar, false);
                    }
                } else {
                    po6Var.F1(bundle, (r5d) tLObject3, true);
                }
                if (!po6Var.x0) {
                    po6Var.O1(false, true);
                    break;
                }
                break;
            case 8:
                xx7 notificationsController = ((xl7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().q4((ArrayList) obj5, true);
                notificationsController.getMessagesController().j4((ArrayList) obj4, true);
                notificationsController.getMessagesController().n4((ArrayList) obj2);
                xx7.o0.b(new ml7(notificationsController, (ArrayList) obj6, (xo6) obj8, (ArrayList) obj3, values));
                break;
            case 9:
                gu7 gu7Var = (gu7) obj8;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                TLObject tLObject4 = (TLObject) obj3;
                TLObject tLObject5 = (TLObject) obj6;
                zn1 zn1Var = (zn1) obj5;
                String str11 = (String) obj4;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                bu1 bu1Var = (bu1) obj;
                gu7Var.getClass();
                if (tL_error4 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error4.text)) {
                    z = true;
                }
                if (tLObject4 == null && (tL_error4 != null || !emb.d(hqbVar2, tLObject5))) {
                    qtd qtdVar = new qtd();
                    qtdVar.username = str11;
                    bu1Var.b = new fv2(connectionsManager, connectionsManager.sendRequest(qtdVar, new lk1((Object) gu7Var, (Object) zn1Var, z, (byte) 12)), (byte) 3);
                    bu1Var.d();
                    break;
                } else {
                    zn1Var.a(tLObject4, Boolean.valueOf(z));
                    break;
                }
            case 10:
                TLObject tLObject6 = (TLObject) obj3;
                ix8 ix8Var = (ix8) obj8;
                fk0 fk0Var3 = (fk0) obj4;
                a15 a15Var = (a15) obj6;
                Activity activity = (Activity) obj2;
                s8c s8cVar = (s8c) obj;
                List list3 = (List) obj5;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (!emb.d(hqbVar2, tLObject6)) {
                    boolean d = emb.d(hqbVar, tLObject6);
                    Boolean bool = Boolean.FALSE;
                    if (!d) {
                        a15Var.a(bool, tL_error5 != null ? tL_error5.text : "SERVER_ERROR");
                        break;
                    } else {
                        a15Var.a(bool, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    ck0.h().c(ix8Var.c, new ce0(fk0Var3, a15Var, (byte) 4));
                    ck0.h().h = new f4b(a15Var, (byte) 3);
                    ck0 h3 = ck0.h();
                    j5 a3 = j5.a(b6f.w0);
                    fj2 fj2Var3 = new fj2((byte) 9, false);
                    fj2Var3.m0((ix8) list3.get(0));
                    h3.k(activity, a3, s8cVar, Collections.singletonList(fj2Var3.r()));
                    break;
                }
            case 11:
                TLObject tLObject7 = (TLObject) obj3;
                ix8 ix8Var2 = (ix8) obj8;
                fk0 fk0Var4 = (fk0) obj4;
                jg2 jg2Var2 = (jg2) obj6;
                Activity activity2 = (Activity) obj2;
                t8c t8cVar = (t8c) obj;
                List list4 = (List) obj5;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj7;
                if (!emb.d(hqbVar2, tLObject7)) {
                    boolean d2 = emb.d(hqbVar, tLObject7);
                    Boolean bool2 = Boolean.FALSE;
                    if (!d2) {
                        jg2Var2.a(bool2, tL_error6 != null ? tL_error6.text : "SERVER_ERROR");
                        break;
                    } else {
                        jg2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                        break;
                    }
                } else {
                    ck0.h().c(ix8Var2.c, new ce0(fk0Var4, jg2Var2, (byte) 5));
                    ck0.h().h = new e4b(jg2Var2, b2);
                    ck0 h4 = ck0.h();
                    j5 a4 = j5.a(b6f.w0);
                    fj2 fj2Var4 = new fj2((byte) 9, false);
                    fj2Var4.m0((ix8) list4.get(0));
                    h4.k(activity2, a4, t8cVar, Collections.singletonList(fj2Var4.r()));
                    break;
                }
            default:
                ((UserInfoActivity) obj8).o0((TLRPC.TL_error) obj7, (TLMethod) obj6, (gqb) obj5, (rzc) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj);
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

    public /* synthetic */ lp0(TLObject tLObject, ix8 ix8Var, fk0 fk0Var, w7f w7fVar, Activity activity, m8c m8cVar, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = ix8Var;
        this.e = fk0Var;
        this.n = w7fVar;
        this.f = activity;
        this.r = m8cVar;
        this.d = list;
        this.b = tL_error;
    }

    public /* synthetic */ lp0(TLRPC.TL_error tL_error, d8f d8fVar, TLObject tLObject, List list, fk0 fk0Var, d8f d8fVar2, e eVar, m8c m8cVar, byte b) {
        this.a = b;
        this.b = tL_error;
        this.h = d8fVar;
        this.c = tLObject;
        this.d = list;
        this.e = fk0Var;
        this.n = d8fVar2;
        this.f = eVar;
        this.r = m8cVar;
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
