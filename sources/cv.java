// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.l;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cv implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ cv(bf bfVar, o11 o11Var, TLObject tLObject, int i, Activity activity, m0c m0cVar, bvb bvbVar) {
        this.a = (byte) 8;
        this.e = bfVar;
        this.f = o11Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = m0cVar;
        this.n = bvbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x03b9, code lost:
    
        if (r11.chat.has_geo != false) goto L118;
     */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x04c4  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        c cVar;
        og8 og8Var;
        String h;
        JSONObject jSONObject;
        y1d y1dVar;
        JSONObject put;
        m mVar;
        d41 b0;
        int i;
        y06 y06Var;
        LaunchActivity launchActivity;
        int i2;
        byte b = this.a;
        int i3 = this.d;
        byte b2 = 0;
        char c = 1;
        char c2 = 1;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.b;
        Object obj4 = this.c;
        Object obj5 = this.f;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                l lVar = (l) obj6;
                fv fvVar = (fv) obj5;
                TLObject tLObject = (TLObject) obj4;
                String str = (String) obj3;
                av avVar = (av) obj2;
                uce uceVar = (uce) obj;
                if (lVar.K0 != 0 && i3 == lVar.M0) {
                    if (fvVar != null) {
                        fvVar.b();
                    }
                    lVar.K0 = 0;
                    lVar.Z(false);
                    if (lVar.Z) {
                        if (tLObject instanceof xpd) {
                            xpd xpdVar = (xpd) tLObject;
                            rd7.w1(lVar.b0).o4(xpdVar.users, false);
                            rd7.w1(lVar.b0).h4(xpdVar.chats, false);
                            xcd xcdVar = xpdVar.webpage;
                            if (xcdVar == null || !(xcdVar.cached_page instanceof flc)) {
                                if (!((Boolean) avVar.run()).booleanValue()) {
                                    if (rd7.w1(lVar.b0).V2(uceVar.url)) {
                                        lVar.d(1, uceVar.url);
                                        break;
                                    } else {
                                        i4h.u(lVar.P, uceVar.url);
                                        break;
                                    }
                                }
                            } else {
                                lVar.e(xcdVar, str, 1);
                                break;
                            }
                        } else {
                            if (tLObject instanceof hdd) {
                                hdd hddVar = (hdd) tLObject;
                                if (hddVar.cached_page instanceof flc) {
                                    lVar.e(hddVar, str, 1);
                                    break;
                                }
                            }
                            if (!((Boolean) avVar.run()).booleanValue()) {
                                if (rd7.w1(lVar.b0).V2(uceVar.url)) {
                                    lVar.d(1, uceVar.url);
                                    break;
                                } else {
                                    i4h.u(lVar.P, uceVar.url);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                sw0 sw0Var = (sw0) obj6;
                String str2 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj4;
                bvb bvbVar = (bvb) obj5;
                ow0 ow0Var = (ow0) obj2;
                qw0 qw0Var = (qw0) obj;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("req_id", str2);
                    if (tLObject2 instanceof vpb) {
                        jSONObject2.put("result", new JSONTokener(((vpb) tLObject2).data).nextValue());
                    } else if (bvbVar != null) {
                        jSONObject2.put("error", bvbVar.text);
                    }
                    sw0.t(i3, ow0Var, qw0Var, "custom_method_invoked", jSONObject2);
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    sw0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj4;
                bf bfVar = (bf) obj6;
                Context context = (Context) obj5;
                dke dkeVar = (dke) obj3;
                ave aveVar = (ave) obj2;
                ge5 ge5Var = (ge5) obj;
                if (tLObject3 instanceof gsd) {
                    bfVar.dismiss();
                    fa1.u0(context, this.d, dkeVar.call, ((gsd) tLObject3).link, aveVar, true, true);
                } else {
                    bfVar.dismiss();
                }
                pm.h3(ge5Var);
                break;
            case 3:
                j0c j0cVar = (j0c) obj6;
                ele eleVar = new ele();
                eleVar.call = j0cVar;
                eleVar.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(eleVar, new u91(i4, j0cVar, (String[]) obj5, (FrameLayout) obj4, (x76) obj3, (ny0) obj2, (ave) obj));
                break;
            case 4:
                c cVar2 = (c) obj6;
                uwf uwfVar = (uwf) obj5;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                mwf mwfVar = (mwf) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                og8 h6 = chatActivityEnterView.H3.h6(uwfVar, (pk6) obj4);
                if (h6 == null) {
                    pm.F2(uwfVar);
                    break;
                } else {
                    int M0 = chatActivityEnterView.M0(eve.y8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        pwf pwfVar = i5 < arrayList2.size() ? (pwf) arrayList2.get(i5) : null;
                        if (pwfVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            q33 q33Var = on3.M0;
                            h6.e(new m7(context2, charSequence, null, M0, z), 44, new ze((Object) mwfVar, i5, (byte) 23));
                            cVar = cVar2;
                            og8Var = h6;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = pwfVar.a;
                            boolean z2 = i5 == i3;
                            q33 q33Var2 = on3.M0;
                            m7 m7Var = new m7(context3, charSequence2, str3, M0, z2);
                            h6.e(m7Var, 54, null);
                            cVar = cVar2;
                            og8Var = h6;
                            m7Var.setOnClickListener(new eh((Object) cVar, (Object) pwfVar, M0, (Object) og8Var, (byte) 2));
                        }
                        i5++;
                        h6 = og8Var;
                        cVar2 = cVar;
                    }
                    og8 og8Var2 = h6;
                    og8Var2.M = new ko1(uwfVar, (byte) 18);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    og8Var2.I = iArr[1];
                    og8Var2.K = pm.M(316.0f);
                    og8Var2.o();
                    break;
                }
            case 5:
                TLObject tLObject4 = (TLObject) obj4;
                ArrayList arrayList3 = (ArrayList) obj5;
                AtomicInteger atomicInteger = (AtomicInteger) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                jo1 jo1Var = (jo1) obj;
                if (((bvb) obj6) == null && (tLObject4 instanceof mhd)) {
                    arrayList3.set(i3, (mhd) tLObject4);
                }
                atomicInteger.getAndIncrement();
                if (atomicInteger.get() == arrayList4.size()) {
                    jo1Var.run();
                    break;
                }
                break;
            case 6:
                e85 e85Var = (e85) obj6;
                b85 b85Var = (b85) obj5;
                String str4 = (String) obj3;
                z55 z55Var = (z55) obj2;
                xjf xjfVar = (xjf) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = b85Var.d;
                    y1dVar = b85Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj4);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(z55Var, y1dVar, b85Var.h, b85Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", b85Var.i).put("disconnect", i3 < 0 && "disconnect".equals(b85Var.e));
                } catch (Exception e2) {
                    h = e85.h("encrypt response", e2);
                    jSONObject = null;
                }
                if (!rd7.w1(e85Var.a).d4.edit().putString(e85.k(y1dVar.id, b85Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                h = null;
                pm.h3(new xy4((Object) e85Var, (Object) jSONObject, (Object) xjfVar, (Object) h, (Object) b85Var, (byte) 4));
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj6;
                Context context4 = (Context) obj5;
                w8d w8dVar = (w8d) obj4;
                JSONObject jSONObject4 = (JSONObject) obj3;
                ave aveVar2 = (ave) obj2;
                p85 p85Var = (p85) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i6 = this.d;
                    org.telegram.ui.Wallet.c F = org.telegram.ui.Wallet.c.F(i6);
                    String A = F.A();
                    byte[] G = F.G();
                    if (A == null || G == null || F.b == null) {
                        d41.d0(md6.M0(2131742206, null));
                        p85Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                e85.G(A, jSONObject5);
                                s85.c(context4, i6, w8dVar, jSONObject5, A, (byte[]) G.clone(), aveVar2, p85Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                e85.I(jSONObject6, A, currentTime);
                                s85.d(context4, i6, w8dVar, new d85(jSONObject6), A, (byte[]) G.clone(), aveVar2, p85Var);
                            }
                            break;
                        } catch (Exception e3) {
                            d41.d0(e85.h("widget call", e3));
                            p85Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                dj0.t((bf) obj6, (o11) obj5, (TLObject) obj4, this.d, (Activity) obj3, (m0c) obj2, (bvb) obj);
                break;
            case 9:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLObject tLObject5 = (TLObject) obj4;
                o11 o11Var = (o11) obj5;
                bvb bvbVar2 = (bvb) obj2;
                rd7 rd7Var = (rd7) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.I1;
                if (tLObject5 instanceof w8d) {
                    w8d w8dVar2 = (w8d) tLObject5;
                    rd7Var.n4(w8dVar2, false, false);
                    if (hif.D(w8dVar2)) {
                        if (o11Var != null) {
                            o11Var.b();
                        }
                        launchActivity2.n0(i3, w8dVar2.id, null);
                        break;
                    } else {
                        launchActivity2.Y(i3, w8dVar2, str6, o11Var);
                        break;
                    }
                } else {
                    if (o11Var != null) {
                        o11Var.b();
                    }
                    StringBuilder sb = new StringBuilder("cant import contact token, err=");
                    sb.append(bvbVar2 == null ? null : bvbVar2.text);
                    xc4.d(sb.toString());
                    e R = LaunchActivity.R();
                    if (R != null) {
                        dja.u(null, 2131747670, d41.b0(R), null);
                        break;
                    }
                }
                break;
            case 10:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                dk3 dk3Var = (dk3) obj5;
                e eVar = (e) obj2;
                w8d w8dVar3 = (w8d) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.I1;
                if (dja.b(xfb.b, (TLObject) obj4)) {
                    ut6.e0(i3).I0(false, true, new xy4((Object) launchActivity3, (Object) dk3Var, (Object) eVar, (Object) w8dVar3, (Object) str8, (byte) 13));
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                bvb bvbVar3 = (bvb) obj5;
                TLObject tLObject6 = (TLObject) obj4;
                t0c t0cVar = (t0c) obj2;
                y06 y06Var2 = (y06) obj;
                String str10 = (String) obj3;
                String str11 = LaunchActivity.I1;
                if (bvbVar3 != null) {
                    boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(bvbVar3.text);
                    ArrayList arrayList5 = launchActivity4.h0;
                    if (equalsIgnoreCase) {
                        b0 = d41.b0((e) b50.g(1, arrayList5));
                        i = 2131746927;
                    } else {
                        b0 = d41.b0((e) b50.g(1, arrayList5));
                        i = 2131746928;
                    }
                    dja.u(null, i, b0, null);
                } else if (!launchActivity4.isFinishing()) {
                    if (tLObject6 instanceof pqd) {
                        a4a a4aVar = launchActivity4.b1;
                        launchActivity4.b1 = null;
                        nva.v(launchActivity4.S, false).X(null, t0cVar, (pqd) tLObject6, new m16(y06Var2, c == true ? 1 : 0), new r16(a4aVar, b2));
                        break;
                    } else {
                        if (tLObject6 instanceof mqd) {
                            mqd mqdVar = (mqd) tLObject6;
                            rd7.w1(i3).o4(mqdVar.users, false);
                            mVar = new m(mqdVar, null, str10, launchActivity4.O().getLastFragment());
                        } else {
                            mVar = tLObject6 instanceof qqd ? new m((qqd) tLObject6) : null;
                        }
                        if (mVar != null) {
                            a4a a4aVar2 = launchActivity4.b1;
                            if (a4aVar2 != null) {
                                launchActivity4.b1 = null;
                                mVar.d1 = new s16(a4aVar2, b2);
                            }
                            launchActivity4.u0(mVar);
                        }
                    }
                }
                try {
                    y06Var2.run();
                    break;
                } catch (Exception e4) {
                    xc4.g(e4, true);
                    return;
                }
            case 12:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                bvb bvbVar4 = (bvb) obj5;
                TLObject tLObject7 = (TLObject) obj4;
                bf bfVar2 = (bf) obj2;
                y06 y06Var3 = (y06) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.I1;
                ArrayList arrayList6 = launchActivity5.h0;
                if (!launchActivity5.isFinishing()) {
                    if (bvbVar4 != null) {
                        y06Var = y06Var3;
                        launchActivity = launchActivity5;
                        if (bvbVar4.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.T() != null) {
                            sr2.u(null, 2131748794, d41.b0(LaunchActivity.T()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M02 = md6.M0(R.string.AppName, null);
                        bf bfVar3 = alertDialog$Builder.a;
                        bfVar3.V = M02;
                        if (!bvbVar4.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder.j(md6.M0(2131747363, null), null);
                        launchActivity.G0(alertDialog$Builder);
                    } else if (launchActivity5.s0 != null) {
                        hnb hnbVar = (hnb) tLObject7;
                        jlb jlbVar = hnbVar.chat;
                        if (jlbVar != null) {
                            if (lc2.l0(jlbVar)) {
                                jlb jlbVar2 = hnbVar.chat;
                                if (!jlbVar2.kicked) {
                                    if (!lc2.t0(jlbVar2)) {
                                        if (!(hnbVar instanceof lnb)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            rd7.w1(i3).f4(false, hnbVar.chat);
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(hnbVar.chat);
                            hg7.c0(i3).s1(null, arrayList7, false, true);
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", hnbVar.chat.id);
                            if (arrayList6.isEmpty() || rd7.w1(i3).C(bundle, (e) b50.g(1, arrayList6), null, null)) {
                                boolean[] zArr2 = new boolean[1];
                                bfVar2.setOnCancelListener(new oo1(zArr2, c2 == true ? 1 : 0));
                                if (!hnbVar.chat.forum) {
                                    rd7.w1(i3).s0(-hnbVar.chat.id, 0, new ll2((byte) 10, launchActivity5, y06Var3, zArr2, bundle, hnbVar, false));
                                    break;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", hnbVar.chat.id);
                                    launchActivity5.u0(n6f.O0(launchActivity5, bundle2));
                                }
                            }
                            y06Var = y06Var3;
                        }
                        y06Var = y06Var3;
                        jyc jycVar = hnbVar.subscription_pricing;
                        if (jycVar == null || hnbVar.can_refulfill_subscription) {
                            e eVar2 = (e) b50.g(1, arrayList6);
                            eVar2.showDialog(new ux5(launchActivity5, hnbVar, str12, eVar2, eVar2 instanceof ku1 ? ((ku1) eVar2).Na : null));
                        } else {
                            long j = jycVar.amount;
                            rd7.w1(i3).f4(false, hnbVar.chat);
                            nva.v(launchActivity5.S, false).i0(str12, hnbVar, new e00((Object) launchActivity5, j, (byte) 3));
                        }
                    } else {
                        y06Var = y06Var3;
                        launchActivity = launchActivity5;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity);
                        String M022 = md6.M0(R.string.AppName, null);
                        bf bfVar32 = alertDialog$Builder2.a;
                        bfVar32.V = M022;
                        if (!bvbVar4.text.startsWith("FLOOD_WAIT")) {
                            bfVar32.X = md6.M0(2131750605, null);
                        } else if (bvbVar4.text.startsWith("INVITE_HASH_EXPIRED")) {
                            bfVar32.V = md6.M0(2131750798, null);
                            bfVar32.X = md6.M0(2131748794, null);
                        } else {
                            bfVar32.X = md6.M0(2131748717, null);
                        }
                        alertDialog$Builder2.j(md6.M0(2131747363, null), null);
                        launchActivity.G0(alertDialog$Builder2);
                    }
                    try {
                        y06Var.run();
                        break;
                    } catch (Exception e5) {
                        xc4.g(e5, true);
                        return;
                    }
                }
                break;
            case 13:
                zi6 zi6Var = (zi6) obj6;
                String str14 = (String) obj3;
                yj0 yj0Var = (yj0) obj5;
                List list = (List) obj4;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                pj6 pj6Var = zi6Var.w;
                StringBuilder p = qm8.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(vj0.i(yj0Var.a));
                xc4.b(p.toString());
                int i7 = yj0Var.a;
                if (i7 != 0) {
                    zi6Var.e = "BILLING_".concat(vj0.i(i7));
                    new d41(pj6Var.d0, null).H(R.raw.error, md6.a0(null, null, 2131743229, vj0.i(yj0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    wq8 wq8Var = (wq8) list.get(0);
                    tq8 a = wq8Var.a();
                    s5c s5cVar = new s5c();
                    s5cVar.currency = a.c;
                    s5cVar.amount = (long) (Math.pow(10.0d, vj0.h().g(s5cVar.currency)) * (a.b / 1000000.0d));
                    s5cVar.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    s5cVar.phone_number = str16;
                    int i8 = this.d;
                    s5cVar.premium_days = i8;
                    StringBuilder p2 = qm8.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(s5cVar.currency);
                    p2.append(" amount=");
                    p2.append(s5cVar.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    xc4.b(p2.toString());
                    xge xgeVar = new xge();
                    xgeVar.purpose = s5cVar;
                    i2 = ((e) pj6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(xgeVar, new u91(zi6Var, a, i8, wq8Var, s5cVar, str14, xgeVar, (byte) 3), 10);
                    break;
                } else {
                    zi6Var.e = "PRODUCT_NOT_FOUND";
                    new d41(pj6Var.d0, null).H(R.raw.error, md6.a0(null, null, 2131743229, "PRODUCT_NOT_FOUND"));
                    break;
                }
                break;
            case 14:
                ArrayList arrayList8 = (ArrayList) obj5;
                xj6 xj6Var = (xj6) obj3;
                bvb bvbVar5 = (bvb) obj2;
                TLObject tLObject8 = (TLObject) obj4;
                rd7 rd7Var2 = (rd7) obj;
                u27 u27Var = ((q27) obj6).h;
                if (u27Var.n0 != 0 && i3 == u27Var.m0 && u27Var.H != null && u27Var.y != null) {
                    u27Var.W(xj6Var, arrayList8, false);
                    if (bvbVar5 == null) {
                        mhd mhdVar = (mhd) tLObject8;
                        rd7Var2.o4(mhdVar.users, false);
                        rd7Var2.h4(mhdVar.chats, false);
                        u27Var.y.isEmpty();
                        if (!mhdVar.participants.isEmpty()) {
                            long e6 = yhf.h(u27Var.f).e();
                            for (int i9 = 0; i9 < mhdVar.participants.size(); i9++) {
                                long G1 = n57.G1(mhdVar.participants.get(i9).peer);
                                if (u27Var.H.h(G1) < 0 && ((G1 != 0 || u27Var.H.h(e6) < 0) && (u27Var.o0 || (G1 != e6 && G1 != 0)))) {
                                    if (G1 < 0) {
                                        jlb O0 = rd7Var2.O0(Long.valueOf(-G1));
                                        if (O0 == null) {
                                            break;
                                        } else {
                                            u27Var.y.add(O0);
                                        }
                                    } else {
                                        w8d b22 = rd7Var2.b2(Long.valueOf(G1));
                                        if (b22 == null) {
                                            break;
                                        } else {
                                            u27Var.y.add(b22);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    u27Var.f();
                    u27Var.Z.B(!u27Var.y.isEmpty());
                }
                u27Var.n0 = 0;
                break;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) obj6;
                View view = (View) obj5;
                String str17 = (String) obj3;
                boolean[] zArr3 = (boolean[]) obj4;
                String[] strArr = (String[]) obj2;
                String str18 = (String) obj;
                RectF rectF = ProfileActivity.o7;
                if (profileActivity.getParentActivity() != null) {
                    uv5 K = uv5.K(profileActivity, view);
                    K.Z(profileActivity.a.c1(view, false));
                    K.w = false;
                    K.b(R.drawable.msg_copy, md6.M0(2131751690, null), new x65((Object) profileActivity, (Object) str17, i3, (byte) 29), false);
                    K.l(R.drawable.msg_translate, md6.M0(2131743307, null), new mr8((Object) profileActivity, (Object) strArr, (Object) str18, (Object) str17, (byte) 1), zArr3[0]);
                    K.c0();
                    break;
                }
                break;
            case 16:
                StringBuilder sb2 = new StringBuilder();
                s98.r(sb2, rd7.w1(i3).S2, "/", (String) obj3, "/c/");
                sb2.append(((hxc) obj5).collection_id);
                String sb3 = sb2.toString();
                new ut1((cfa) obj6, (Context) obj4, sb3, sb3, (ave) obj2, (e) obj).show();
                break;
            case 17:
                u6a u6aVar = (u6a) obj6;
                TLObject tLObject9 = (TLObject) obj4;
                qzb qzbVar = (qzb) obj5;
                w1c w1cVar = (w1c) obj2;
                k6a k6aVar = (k6a) obj;
                String str19 = (String) obj3;
                if (tLObject9 instanceof kec) {
                    x1c x1cVar = new x1c();
                    x1cVar.live_photo = true;
                    x1cVar.file = qzbVar;
                    x1cVar.spoiler = w1cVar.spoiler;
                    izb izbVar = new izb((byte) 0);
                    x1cVar.video = izbVar;
                    dsb dsbVar = ((kec) tLObject9).document;
                    izbVar.id = dsbVar.id;
                    izbVar.access_hash = dsbVar.access_hash;
                    byte[] bArr = dsbVar.file_reference;
                    izbVar.file_reference = bArr;
                    if (bArr == null) {
                        izbVar.file_reference = new byte[0];
                    }
                    efe efeVar = (efe) k6aVar.c;
                    if (i3 >= 0 && i3 < efeVar.multi_media.size()) {
                        efeVar.multi_media.get(i3).media = x1cVar;
                    }
                    ArrayList arrayList9 = k6aVar.A;
                    if (arrayList9 != null && i3 >= 0 && i3 < arrayList9.size()) {
                        k6aVar.A.set(i3, x1cVar);
                    }
                    k6aVar.j = null;
                    k6aVar.i = null;
                    HashMap hashMap = k6aVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    u6aVar.z0(k6aVar, x1cVar, null, str19);
                    break;
                } else {
                    k6aVar.c();
                    break;
                }
                break;
            case 18:
                TLObject tLObject10 = (TLObject) obj4;
                dsb dsbVar2 = (dsb) obj5;
                bvb bvbVar6 = (bvb) obj3;
                wle wleVar = (wle) obj;
                ((bf) obj6).dismiss();
                if (tLObject10 instanceof jpd) {
                    jpd jpdVar = (jpd) tLObject10;
                    ut6.e0(i3).N1(jpdVar, true);
                    if (!ut6.e0(i3).E0(jpdVar.set.id, true)) {
                        ut6.e0(i3).j2(null, tLObject10, 2, null, false, false);
                    }
                    pm.i3(new npa((Object) tLObject10, (Object) dsbVar2, (byte) 24), 250L);
                    break;
                } else if (bvbVar6 != null) {
                    if (ud4.r(bvbVar6.text)) {
                        ud4.n(i3).u(new Object[]{wleVar}, obj2);
                        break;
                    } else {
                        d41.c0(bvbVar6);
                        break;
                    }
                }
                break;
            default:
                long[] jArr = (long[]) obj3;
                try {
                    ((float[][]) obj5)[i3] = j5b.d((g5b) obj4, jArr[i3] - 200, jArr[i3 + 1], ((long[][]) obj2)[i3], (j5b) obj6, (AtomicBoolean) obj);
                    break;
                } catch (Throwable th) {
                    xc4.e("Dictation: captions: can't hear the video", th);
                }
        }
    }

    public /* synthetic */ cv(bf bfVar, TLObject tLObject, int i, dsb dsbVar, bvb bvbVar, Object obj, wle wleVar) {
        this.a = (byte) 18;
        this.e = bfVar;
        this.c = tLObject;
        this.d = i;
        this.f = dsbVar;
        this.b = bvbVar;
        this.h = obj;
        this.n = wleVar;
    }

    public /* synthetic */ cv(sw0 sw0Var, String str, TLObject tLObject, bvb bvbVar, int i, ow0 ow0Var, qw0 qw0Var) {
        this.a = (byte) 1;
        this.e = sw0Var;
        this.b = str;
        this.c = tLObject;
        this.f = bvbVar;
        this.d = i;
        this.h = ow0Var;
        this.n = qw0Var;
    }

    public /* synthetic */ cv(zi6 zi6Var, String str, yj0 yj0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = zi6Var;
        this.b = str;
        this.f = yj0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ cv(q27 q27Var, int i, ArrayList arrayList, xj6 xj6Var, bvb bvbVar, TLObject tLObject, rd7 rd7Var) {
        this.a = (byte) 14;
        this.e = q27Var;
        this.d = i;
        this.f = arrayList;
        this.b = xj6Var;
        this.h = bvbVar;
        this.c = tLObject;
        this.n = rd7Var;
    }

    public /* synthetic */ cv(fq7 fq7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = fq7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ cv(cfa cfaVar, int i, String str, hxc hxcVar, Context context, ave aveVar, e eVar) {
        this.a = (byte) 16;
        this.e = cfaVar;
        this.d = i;
        this.b = str;
        this.f = hxcVar;
        this.c = context;
        this.h = aveVar;
        this.n = eVar;
    }

    public /* synthetic */ cv(bvb bvbVar, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, jo1 jo1Var) {
        this.a = (byte) 5;
        this.e = bvbVar;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = jo1Var;
    }

    public /* synthetic */ cv(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ cv(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ cv(TLObject tLObject, bf bfVar, Context context, int i, dke dkeVar, ave aveVar, ge5 ge5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = bfVar;
        this.f = context;
        this.d = i;
        this.b = dkeVar;
        this.h = aveVar;
        this.n = ge5Var;
    }

    public /* synthetic */ cv(c cVar, uwf uwfVar, pk6 pk6Var, ArrayList arrayList, ArrayList arrayList2, int i, mwf mwfVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = uwfVar;
        this.c = pk6Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = mwfVar;
    }

    public /* synthetic */ cv(LaunchActivity launchActivity, bvb bvbVar, TLObject tLObject, int i, bf bfVar, y06 y06Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = bvbVar;
        this.c = tLObject;
        this.d = i;
        this.h = bfVar;
        this.n = y06Var;
        this.b = str;
    }

    public /* synthetic */ cv(LaunchActivity launchActivity, bvb bvbVar, TLObject tLObject, t0c t0cVar, y06 y06Var, int i, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = bvbVar;
        this.c = tLObject;
        this.h = t0cVar;
        this.n = y06Var;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ cv(LaunchActivity launchActivity, TLObject tLObject, int i, dk3 dk3Var, e eVar, w8d w8dVar, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = dk3Var;
        this.h = eVar;
        this.n = w8dVar;
        this.b = str;
    }

    public /* synthetic */ cv(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
        this.a = (byte) 15;
        this.e = profileActivity;
        this.f = view;
        this.b = str;
        this.d = i;
        this.c = zArr;
        this.h = strArr;
        this.n = str2;
    }
}
