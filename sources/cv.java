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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.l;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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

    public /* synthetic */ cv(bf bfVar, t11 t11Var, TLObject tLObject, int i, Activity activity, f2c f2cVar, jxb jxbVar) {
        this.a = (byte) 8;
        this.e = bfVar;
        this.f = t11Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = f2cVar;
        this.n = jxbVar;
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
        ij8 ij8Var;
        String h;
        JSONObject jSONObject;
        u1d u1dVar;
        JSONObject put;
        m mVar;
        j41 b0;
        int i;
        b36 b36Var;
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
                oce oceVar = (oce) obj;
                if (lVar.K0 != 0 && i3 == lVar.M0) {
                    if (fvVar != null) {
                        fvVar.b();
                    }
                    lVar.K0 = 0;
                    lVar.Z(false);
                    if (lVar.Z) {
                        if (tLObject instanceof spd) {
                            spd spdVar = (spd) tLObject;
                            gg7.w1(lVar.b0).o4(spdVar.users, false);
                            gg7.w1(lVar.b0).h4(spdVar.chats, false);
                            tcd tcdVar = spdVar.webpage;
                            if (tcdVar == null || !(tcdVar.cached_page instanceof mmc)) {
                                if (!((Boolean) avVar.run()).booleanValue()) {
                                    if (gg7.w1(lVar.b0).V2(oceVar.url)) {
                                        lVar.d(1, oceVar.url);
                                        break;
                                    } else {
                                        j4h.u(lVar.P, oceVar.url);
                                        break;
                                    }
                                }
                            } else {
                                lVar.e(tcdVar, str, 1);
                                break;
                            }
                        } else {
                            if (tLObject instanceof edd) {
                                edd eddVar = (edd) tLObject;
                                if (eddVar.cached_page instanceof mmc) {
                                    lVar.e(eddVar, str, 1);
                                    break;
                                }
                            }
                            if (!((Boolean) avVar.run()).booleanValue()) {
                                if (gg7.w1(lVar.b0).V2(oceVar.url)) {
                                    lVar.d(1, oceVar.url);
                                    break;
                                } else {
                                    j4h.u(lVar.P, oceVar.url);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                ww0 ww0Var = (ww0) obj6;
                String str2 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj4;
                jxb jxbVar = (jxb) obj5;
                sw0 sw0Var = (sw0) obj2;
                uw0 uw0Var = (uw0) obj;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("req_id", str2);
                    if (tLObject2 instanceof nub) {
                        jSONObject2.put("result", new JSONTokener(((nub) tLObject2).data).nextValue());
                    } else if (jxbVar != null) {
                        jSONObject2.put("error", jxbVar.text);
                    }
                    ww0.t(i3, sw0Var, uw0Var, "custom_method_invoked", jSONObject2);
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    ww0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj4;
                bf bfVar = (bf) obj6;
                Context context = (Context) obj5;
                vje vjeVar = (vje) obj3;
                wue wueVar = (wue) obj2;
                cg5 cg5Var = (cg5) obj;
                if (tLObject3 instanceof bsd) {
                    bfVar.dismiss();
                    la1.t0(context, this.d, vjeVar.call, ((bsd) tLObject3).link, wueVar, true, true);
                } else {
                    bfVar.dismiss();
                }
                pm.h3(cg5Var);
                break;
            case 3:
                c2c c2cVar = (c2c) obj6;
                wke wkeVar = new wke();
                wkeVar.call = c2cVar;
                wkeVar.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(wkeVar, new aa1(i4, c2cVar, (String[]) obj5, (FrameLayout) obj4, (aa6) obj3, (sy0) obj2, (wue) obj));
                break;
            case 4:
                c cVar2 = (c) obj6;
                wwf wwfVar = (wwf) obj5;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                owf owfVar = (owf) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                ij8 h6 = chatActivityEnterView.H3.h6(wwfVar, (dig) obj4);
                if (h6 == null) {
                    pm.F2(wwfVar);
                    break;
                } else {
                    int M0 = chatActivityEnterView.M0(ave.y8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        rwf rwfVar = i5 < arrayList2.size() ? (rwf) arrayList2.get(i5) : null;
                        if (rwfVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            t43 t43Var = xo3.M0;
                            h6.e(new m7(context2, charSequence, null, M0, z), 44, new ze((Object) owfVar, i5, (byte) 23));
                            cVar = cVar2;
                            ij8Var = h6;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = rwfVar.a;
                            boolean z2 = i5 == i3;
                            t43 t43Var2 = xo3.M0;
                            m7 m7Var = new m7(context3, charSequence2, str3, M0, z2);
                            h6.e(m7Var, 54, null);
                            cVar = cVar2;
                            ij8Var = h6;
                            m7Var.setOnClickListener(new ch((Object) cVar, (Object) rwfVar, M0, (Object) ij8Var, (byte) 2));
                        }
                        i5++;
                        h6 = ij8Var;
                        cVar2 = cVar;
                    }
                    ij8 ij8Var2 = h6;
                    ij8Var2.M = new ro1(wwfVar, (byte) 18);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    ij8Var2.I = iArr[1];
                    ij8Var2.K = pm.M(316.0f);
                    ij8Var2.o();
                    break;
                }
            case 5:
                TLObject tLObject4 = (TLObject) obj4;
                ArrayList arrayList3 = (ArrayList) obj5;
                AtomicInteger atomicInteger = (AtomicInteger) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                qo1 qo1Var = (qo1) obj;
                if (((jxb) obj6) == null && (tLObject4 instanceof ihd)) {
                    arrayList3.set(i3, (ihd) tLObject4);
                }
                atomicInteger.getAndIncrement();
                if (atomicInteger.get() == arrayList4.size()) {
                    qo1Var.run();
                    break;
                }
                break;
            case 6:
                aa5 aa5Var = (aa5) obj6;
                x95 x95Var = (x95) obj5;
                String str4 = (String) obj3;
                v75 v75Var = (v75) obj2;
                yjf yjfVar = (yjf) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = x95Var.d;
                    u1dVar = x95Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj4);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(v75Var, u1dVar, x95Var.h, x95Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", x95Var.i).put("disconnect", i3 < 0 && "disconnect".equals(x95Var.e));
                } catch (Exception e2) {
                    h = aa5.h("encrypt response", e2);
                    jSONObject = null;
                }
                if (!gg7.w1(aa5Var.a).d4.edit().putString(aa5.k(u1dVar.id, x95Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                h = null;
                pm.h3(new t05((Object) aa5Var, (Object) jSONObject, (Object) yjfVar, (Object) h, (Object) x95Var, (byte) 4));
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj6;
                Context context4 = (Context) obj5;
                s8d s8dVar = (s8d) obj4;
                JSONObject jSONObject4 = (JSONObject) obj3;
                wue wueVar2 = (wue) obj2;
                la5 la5Var = (la5) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i6 = this.d;
                    org.telegram.ui.Wallet.c F = org.telegram.ui.Wallet.c.F(i6);
                    String A = F.A();
                    byte[] G = F.G();
                    if (A == null || G == null || F.b == null) {
                        j41.d0(rf6.M0(2131742268, null));
                        la5Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                aa5.G(A, jSONObject5);
                                oa5.c(context4, i6, s8dVar, jSONObject5, A, (byte[]) G.clone(), wueVar2, la5Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                aa5.I(jSONObject6, A, currentTime);
                                oa5.d(context4, i6, s8dVar, new z95(jSONObject6), A, (byte[]) G.clone(), wueVar2, la5Var);
                            }
                            break;
                        } catch (Exception e3) {
                            j41.d0(aa5.h("widget call", e3));
                            la5Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                ej0.l((bf) obj6, (t11) obj5, (TLObject) obj4, this.d, (Activity) obj3, (f2c) obj2, (jxb) obj);
                break;
            case 9:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLObject tLObject5 = (TLObject) obj4;
                t11 t11Var = (t11) obj5;
                jxb jxbVar2 = (jxb) obj2;
                gg7 gg7Var = (gg7) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.I1;
                if (tLObject5 instanceof s8d) {
                    s8d s8dVar2 = (s8d) tLObject5;
                    gg7Var.n4(s8dVar2, false, false);
                    if (iif.D(s8dVar2)) {
                        if (t11Var != null) {
                            t11Var.b();
                        }
                        launchActivity2.n0(i3, s8dVar2.id, null);
                        break;
                    } else {
                        launchActivity2.Y(i3, s8dVar2, str6, t11Var);
                        break;
                    }
                } else {
                    if (t11Var != null) {
                        t11Var.b();
                    }
                    StringBuilder sb = new StringBuilder("cant import contact token, err=");
                    sb.append(jxbVar2 == null ? null : jxbVar2.text);
                    qe4.d(sb.toString());
                    e R = LaunchActivity.R();
                    if (R != null) {
                        loa.v(null, 2131747670, j41.b0(R), null);
                        break;
                    }
                }
                break;
            case 10:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                jl3 jl3Var = (jl3) obj5;
                e eVar = (e) obj2;
                s8d s8dVar3 = (s8d) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.I1;
                if (loa.d(flb.b, (TLObject) obj4)) {
                    cw6.e0(i3).I0(false, true, new t05((Object) launchActivity3, (Object) jl3Var, (Object) eVar, (Object) s8dVar3, (Object) str8, (byte) 13));
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                jxb jxbVar3 = (jxb) obj5;
                TLObject tLObject6 = (TLObject) obj4;
                m2c m2cVar = (m2c) obj2;
                b36 b36Var2 = (b36) obj;
                String str10 = (String) obj3;
                String str11 = LaunchActivity.I1;
                if (jxbVar3 != null) {
                    boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(jxbVar3.text);
                    ArrayList arrayList5 = launchActivity4.h0;
                    if (equalsIgnoreCase) {
                        b0 = j41.b0((e) c50.g(1, arrayList5));
                        i = 2131746927;
                    } else {
                        b0 = j41.b0((e) c50.g(1, arrayList5));
                        i = 2131746928;
                    }
                    loa.v(null, i, b0, null);
                } else if (!launchActivity4.isFinishing()) {
                    if (tLObject6 instanceof kqd) {
                        m8a m8aVar = launchActivity4.b1;
                        launchActivity4.b1 = null;
                        l0b.v(launchActivity4.S, false).X(null, m2cVar, (kqd) tLObject6, new q36(b36Var2, c == true ? 1 : 0), new v36(m8aVar, b2));
                        break;
                    } else {
                        if (tLObject6 instanceof hqd) {
                            hqd hqdVar = (hqd) tLObject6;
                            gg7.w1(i3).o4(hqdVar.users, false);
                            mVar = new m(hqdVar, null, str10, launchActivity4.O().getLastFragment());
                        } else {
                            mVar = tLObject6 instanceof lqd ? new m((lqd) tLObject6) : null;
                        }
                        if (mVar != null) {
                            m8a m8aVar2 = launchActivity4.b1;
                            if (m8aVar2 != null) {
                                launchActivity4.b1 = null;
                                mVar.d1 = new w36(m8aVar2, b2);
                            }
                            launchActivity4.u0(mVar);
                        }
                    }
                }
                try {
                    b36Var2.run();
                    break;
                } catch (Exception e4) {
                    qe4.g(e4, true);
                    return;
                }
            case 12:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                jxb jxbVar4 = (jxb) obj5;
                TLObject tLObject7 = (TLObject) obj4;
                bf bfVar2 = (bf) obj2;
                b36 b36Var3 = (b36) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.I1;
                ArrayList arrayList6 = launchActivity5.h0;
                if (!launchActivity5.isFinishing()) {
                    if (jxbVar4 != null) {
                        b36Var = b36Var3;
                        launchActivity = launchActivity5;
                        if (jxbVar4.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.T() != null) {
                            os2.v(null, 2131748794, j41.b0(LaunchActivity.T()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M02 = rf6.M0(R.string.AppName, null);
                        bf bfVar3 = alertDialog$Builder.a;
                        bfVar3.V = M02;
                        if (!jxbVar4.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                        launchActivity.G0(alertDialog$Builder);
                    } else if (launchActivity5.s0 != null) {
                        bsb bsbVar = (bsb) tLObject7;
                        iqb iqbVar = bsbVar.chat;
                        if (iqbVar != null) {
                            if (gd2.l0(iqbVar)) {
                                iqb iqbVar2 = bsbVar.chat;
                                if (!iqbVar2.kicked) {
                                    if (!gd2.t0(iqbVar2)) {
                                        if (!(bsbVar instanceof fsb)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            gg7.w1(i3).f4(false, bsbVar.chat);
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(bsbVar.chat);
                            wi7.c0(i3).s1(null, arrayList7, false, true);
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", bsbVar.chat.id);
                            if (arrayList6.isEmpty() || gg7.w1(i3).C(bundle, (e) c50.g(1, arrayList6), null, null)) {
                                boolean[] zArr2 = new boolean[1];
                                bfVar2.setOnCancelListener(new vo1(zArr2, c2 == true ? 1 : 0));
                                if (!bsbVar.chat.forum) {
                                    gg7.w1(i3).s0(-bsbVar.chat.id, 0, new hm2((byte) 10, launchActivity5, b36Var3, zArr2, bundle, bsbVar, false));
                                    break;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", bsbVar.chat.id);
                                    launchActivity5.u0(l6f.O0(launchActivity5, bundle2));
                                }
                            }
                            b36Var = b36Var3;
                        }
                        b36Var = b36Var3;
                        gyc gycVar = bsbVar.subscription_pricing;
                        if (gycVar == null || bsbVar.can_refulfill_subscription) {
                            e eVar2 = (e) c50.g(1, arrayList6);
                            eVar2.showDialog(new wz5(launchActivity5, bsbVar, str12, eVar2, eVar2 instanceof wu1 ? ((wu1) eVar2).Na : null));
                        } else {
                            long j = gycVar.amount;
                            gg7.w1(i3).f4(false, bsbVar.chat);
                            l0b.v(launchActivity5.S, false).i0(str12, bsbVar, new f00((Object) launchActivity5, j, (byte) 3));
                        }
                    } else {
                        b36Var = b36Var3;
                        launchActivity = launchActivity5;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity);
                        String M022 = rf6.M0(R.string.AppName, null);
                        bf bfVar32 = alertDialog$Builder2.a;
                        bfVar32.V = M022;
                        if (!jxbVar4.text.startsWith("FLOOD_WAIT")) {
                            bfVar32.X = rf6.M0(2131750605, null);
                        } else if (jxbVar4.text.startsWith("INVITE_HASH_EXPIRED")) {
                            bfVar32.V = rf6.M0(2131750798, null);
                            bfVar32.X = rf6.M0(2131748794, null);
                        } else {
                            bfVar32.X = rf6.M0(2131748717, null);
                        }
                        alertDialog$Builder2.j(rf6.M0(2131747363, null), null);
                        launchActivity.G0(alertDialog$Builder2);
                    }
                    try {
                        b36Var.run();
                        break;
                    } catch (Exception e5) {
                        qe4.g(e5, true);
                        return;
                    }
                }
                break;
            case 13:
                dl6 dl6Var = (dl6) obj6;
                String str14 = (String) obj3;
                zj0 zj0Var = (zj0) obj5;
                List list = (List) obj4;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                tl6 tl6Var = dl6Var.w;
                StringBuilder p = qp8.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(wj0.i(zj0Var.a));
                qe4.b(p.toString());
                int i7 = zj0Var.a;
                if (i7 != 0) {
                    dl6Var.e = "BILLING_".concat(wj0.i(i7));
                    new j41(tl6Var.d0, null).H(R.raw.error, rf6.a0(null, null, 2131743291, wj0.i(zj0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    zt8 zt8Var = (zt8) list.get(0);
                    wt8 a = zt8Var.a();
                    i7c i7cVar = new i7c();
                    i7cVar.currency = a.c;
                    i7cVar.amount = (long) (Math.pow(10.0d, wj0.h().g(i7cVar.currency)) * (a.b / 1000000.0d));
                    i7cVar.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    i7cVar.phone_number = str16;
                    int i8 = this.d;
                    i7cVar.premium_days = i8;
                    StringBuilder p2 = qp8.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(i7cVar.currency);
                    p2.append(" amount=");
                    p2.append(i7cVar.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    qe4.b(p2.toString());
                    pge pgeVar = new pge();
                    pgeVar.purpose = i7cVar;
                    i2 = ((e) tl6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(pgeVar, new aa1(dl6Var, a, i8, zt8Var, i7cVar, str14, pgeVar, (byte) 3), 10);
                    break;
                } else {
                    dl6Var.e = "PRODUCT_NOT_FOUND";
                    new j41(tl6Var.d0, null).H(R.raw.error, rf6.a0(null, null, 2131743291, "PRODUCT_NOT_FOUND"));
                    break;
                }
                break;
            case 14:
                ArrayList arrayList8 = (ArrayList) obj5;
                bm6 bm6Var = (bm6) obj3;
                jxb jxbVar5 = (jxb) obj2;
                TLObject tLObject8 = (TLObject) obj4;
                gg7 gg7Var2 = (gg7) obj;
                d57 d57Var = ((z47) obj6).h;
                if (d57Var.n0 != 0 && i3 == d57Var.m0 && d57Var.H != null && d57Var.y != null) {
                    d57Var.W(bm6Var, arrayList8, false);
                    if (jxbVar5 == null) {
                        ihd ihdVar = (ihd) tLObject8;
                        gg7Var2.o4(ihdVar.users, false);
                        gg7Var2.h4(ihdVar.chats, false);
                        d57Var.y.isEmpty();
                        if (!ihdVar.participants.isEmpty()) {
                            long e6 = zhf.h(d57Var.f).e();
                            for (int i9 = 0; i9 < ihdVar.participants.size(); i9++) {
                                long G1 = z77.G1(ihdVar.participants.get(i9).peer);
                                if (d57Var.H.h(G1) < 0 && ((G1 != 0 || d57Var.H.h(e6) < 0) && (d57Var.o0 || (G1 != e6 && G1 != 0)))) {
                                    if (G1 < 0) {
                                        iqb O0 = gg7Var2.O0(Long.valueOf(-G1));
                                        if (O0 == null) {
                                            break;
                                        } else {
                                            d57Var.y.add(O0);
                                        }
                                    } else {
                                        s8d b22 = gg7Var2.b2(Long.valueOf(G1));
                                        if (b22 == null) {
                                            break;
                                        } else {
                                            d57Var.y.add(b22);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    d57Var.f();
                    d57Var.Z.T(!d57Var.y.isEmpty());
                }
                d57Var.n0 = 0;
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
                    wx5 K = wx5.K(profileActivity, view);
                    K.Z(profileActivity.a.c1(view, false));
                    K.w = false;
                    K.b(R.drawable.msg_copy, rf6.M0(2131751690, null), new t85((Object) profileActivity, (Object) str17, i3, (byte) 29), false);
                    K.l(R.drawable.msg_translate, rf6.M0(2131743369, null), new pu8((Object) profileActivity, (Object) strArr, (Object) str18, (Object) str17, (byte) 1), zArr3[0]);
                    K.c0();
                    break;
                }
                break;
            case 16:
                StringBuilder sb2 = new StringBuilder();
                dd8.r(sb2, gg7.w1(i3).S2, "/", (String) obj3, "/c/");
                sb2.append(((kxc) obj5).collection_id);
                String sb3 = sb2.toString();
                new fu1((sja) obj6, (Context) obj4, sb3, sb3, (wue) obj2, (e) obj).show();
                break;
            case 17:
                hba hbaVar = (hba) obj6;
                TLObject tLObject9 = (TLObject) obj4;
                k1c k1cVar = (k1c) obj5;
                n3c n3cVar = (n3c) obj2;
                waa waaVar = (waa) obj;
                String str19 = (String) obj3;
                if (tLObject9 instanceof rfc) {
                    o3c o3cVar = new o3c();
                    o3cVar.live_photo = true;
                    o3cVar.file = k1cVar;
                    o3cVar.spoiler = n3cVar.spoiler;
                    d1c d1cVar = new d1c((byte) 0);
                    o3cVar.video = d1cVar;
                    TLRPC.Document document = ((rfc) tLObject9).document;
                    d1cVar.id = document.id;
                    d1cVar.access_hash = document.access_hash;
                    byte[] bArr = document.file_reference;
                    d1cVar.file_reference = bArr;
                    if (bArr == null) {
                        d1cVar.file_reference = new byte[0];
                    }
                    wee weeVar = (wee) waaVar.c;
                    if (i3 >= 0 && i3 < weeVar.multi_media.size()) {
                        weeVar.multi_media.get(i3).media = o3cVar;
                    }
                    ArrayList arrayList9 = waaVar.A;
                    if (arrayList9 != null && i3 >= 0 && i3 < arrayList9.size()) {
                        waaVar.A.set(i3, o3cVar);
                    }
                    waaVar.j = null;
                    waaVar.i = null;
                    HashMap hashMap = waaVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    hbaVar.z0(waaVar, o3cVar, null, str19);
                    break;
                } else {
                    waaVar.c();
                    break;
                }
                break;
            case 18:
                TLObject tLObject10 = (TLObject) obj4;
                TLRPC.Document document2 = (TLRPC.Document) obj5;
                jxb jxbVar6 = (jxb) obj3;
                ole oleVar = (ole) obj;
                ((bf) obj6).dismiss();
                if (tLObject10 instanceof dpd) {
                    dpd dpdVar = (dpd) tLObject10;
                    cw6.e0(i3).N1(dpdVar, true);
                    if (!cw6.e0(i3).E0(dpdVar.set.id, true)) {
                        cw6.e0(i3).j2(null, tLObject10, 2, null, false, false);
                    }
                    pm.i3(new jua((Object) tLObject10, (Object) document2, (byte) 24), 250L);
                    break;
                } else if (jxbVar6 != null) {
                    if (nf4.r(jxbVar6.text)) {
                        nf4.n(i3).u(new Object[]{oleVar}, obj2);
                        break;
                    } else {
                        j41.c0(jxbVar6);
                        break;
                    }
                }
                break;
            default:
                long[] jArr = (long[]) obj3;
                try {
                    ((float[][]) obj5)[i3] = qab.d((nab) obj4, jArr[i3] - 200, jArr[i3 + 1], ((long[][]) obj2)[i3], (qab) obj6, (AtomicBoolean) obj);
                    break;
                } catch (Throwable th) {
                    qe4.e("Dictation: captions: can't hear the video", th);
                }
        }
    }

    public /* synthetic */ cv(bf bfVar, TLObject tLObject, int i, TLRPC.Document document, jxb jxbVar, Object obj, ole oleVar) {
        this.a = (byte) 18;
        this.e = bfVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = jxbVar;
        this.h = obj;
        this.n = oleVar;
    }

    public /* synthetic */ cv(ww0 ww0Var, String str, TLObject tLObject, jxb jxbVar, int i, sw0 sw0Var, uw0 uw0Var) {
        this.a = (byte) 1;
        this.e = ww0Var;
        this.b = str;
        this.c = tLObject;
        this.f = jxbVar;
        this.d = i;
        this.h = sw0Var;
        this.n = uw0Var;
    }

    public /* synthetic */ cv(dl6 dl6Var, String str, zj0 zj0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = dl6Var;
        this.b = str;
        this.f = zj0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ cv(z47 z47Var, int i, ArrayList arrayList, bm6 bm6Var, jxb jxbVar, TLObject tLObject, gg7 gg7Var) {
        this.a = (byte) 14;
        this.e = z47Var;
        this.d = i;
        this.f = arrayList;
        this.b = bm6Var;
        this.h = jxbVar;
        this.c = tLObject;
        this.n = gg7Var;
    }

    public /* synthetic */ cv(ss7 ss7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = ss7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ cv(sja sjaVar, int i, String str, kxc kxcVar, Context context, wue wueVar, e eVar) {
        this.a = (byte) 16;
        this.e = sjaVar;
        this.d = i;
        this.b = str;
        this.f = kxcVar;
        this.c = context;
        this.h = wueVar;
        this.n = eVar;
    }

    public /* synthetic */ cv(jxb jxbVar, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, qo1 qo1Var) {
        this.a = (byte) 5;
        this.e = jxbVar;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = qo1Var;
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

    public /* synthetic */ cv(TLObject tLObject, bf bfVar, Context context, int i, vje vjeVar, wue wueVar, cg5 cg5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = bfVar;
        this.f = context;
        this.d = i;
        this.b = vjeVar;
        this.h = wueVar;
        this.n = cg5Var;
    }

    public /* synthetic */ cv(c cVar, wwf wwfVar, dig digVar, ArrayList arrayList, ArrayList arrayList2, int i, owf owfVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = wwfVar;
        this.c = digVar;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = owfVar;
    }

    public /* synthetic */ cv(LaunchActivity launchActivity, jxb jxbVar, TLObject tLObject, int i, bf bfVar, b36 b36Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = jxbVar;
        this.c = tLObject;
        this.d = i;
        this.h = bfVar;
        this.n = b36Var;
        this.b = str;
    }

    public /* synthetic */ cv(LaunchActivity launchActivity, jxb jxbVar, TLObject tLObject, m2c m2cVar, b36 b36Var, int i, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = jxbVar;
        this.c = tLObject;
        this.h = m2cVar;
        this.n = b36Var;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ cv(LaunchActivity launchActivity, TLObject tLObject, int i, jl3 jl3Var, e eVar, s8d s8dVar, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = jl3Var;
        this.h = eVar;
        this.n = s8dVar;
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
