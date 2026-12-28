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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bv implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ bv(ze zeVar, d21 d21Var, TLObject tLObject, int i, Activity activity, k4c k4cVar, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = zeVar;
        this.f = d21Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = k4cVar;
        this.n = tL_error;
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
        km8 km8Var;
        String h;
        JSONObject jSONObject;
        ssc sscVar;
        JSONObject put;
        m mVar;
        u41 b0;
        int i;
        j66 j66Var;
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
                ev evVar = (ev) obj5;
                TLObject tLObject = (TLObject) obj4;
                String str = (String) obj3;
                zu zuVar = (zu) obj2;
                q0e q0eVar = (q0e) obj;
                if (lVar.K0 != 0 && i3 == lVar.M0) {
                    if (evVar != null) {
                        evVar.b();
                    }
                    lVar.K0 = 0;
                    lVar.Z(false);
                    if (lVar.Z) {
                        if (tLObject instanceof ked) {
                            ked kedVar = (ked) tLObject;
                            gj7.w1(lVar.b0).q4(kedVar.users, false);
                            gj7.w1(lVar.b0).j4(kedVar.chats, false);
                            j2d j2dVar = kedVar.webpage;
                            if (j2dVar == null || !(j2dVar.cached_page instanceof shc)) {
                                if (!((Boolean) zuVar.run()).booleanValue()) {
                                    if (gj7.w1(lVar.b0).X2(q0eVar.url)) {
                                        lVar.d(1, q0eVar.url);
                                        break;
                                    } else {
                                        e21.u(lVar.P, q0eVar.url);
                                        break;
                                    }
                                }
                            } else {
                                lVar.e(j2dVar, str, 1);
                                break;
                            }
                        } else {
                            if (tLObject instanceof k2d) {
                                k2d k2dVar = (k2d) tLObject;
                                if (k2dVar.cached_page instanceof shc) {
                                    lVar.e(k2dVar, str, 1);
                                    break;
                                }
                            }
                            if (!((Boolean) zuVar.run()).booleanValue()) {
                                if (gj7.w1(lVar.b0).X2(q0eVar.url)) {
                                    lVar.d(1, q0eVar.url);
                                    break;
                                } else {
                                    e21.u(lVar.P, q0eVar.url);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                hx0 hx0Var = (hx0) obj6;
                String str2 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                cx0 cx0Var = (cx0) obj2;
                ex0 ex0Var = (ex0) obj;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("req_id", str2);
                    if (tLObject2 instanceof vxb) {
                        jSONObject2.put("result", new JSONTokener(((vxb) tLObject2).data).nextValue());
                    } else if (tL_error != null) {
                        jSONObject2.put("error", tL_error.text);
                    }
                    hx0.t(i3, cx0Var, ex0Var, "custom_method_invoked", jSONObject2);
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                    hx0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj4;
                ze zeVar = (ze) obj6;
                Context context = (Context) obj5;
                x7e x7eVar = (x7e) obj3;
                wie wieVar = (wie) obj2;
                zi5 zi5Var = (zi5) obj;
                if (tLObject3 instanceof ngd) {
                    zeVar.dismiss();
                    za1.u0(context, this.d, x7eVar.call, ((ngd) tLObject3).link, wieVar, true, true);
                } else {
                    zeVar.dismiss();
                }
                nm.h3(zi5Var);
                break;
            case 3:
                h4c h4cVar = (h4c) obj6;
                y8e y8eVar = new y8e();
                y8eVar.call = h4cVar;
                y8eVar.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(y8eVar, new na1(i4, h4cVar, (String[]) obj5, (FrameLayout) obj4, (kd6) obj3, (dz0) obj2, (wie) obj));
                break;
            case 4:
                c cVar2 = (c) obj6;
                zkf zkfVar = (zkf) obj5;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                rkf rkfVar = (rkf) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                km8 h6 = chatActivityEnterView.H3.h6(zkfVar, (yu9) obj4);
                if (h6 == null) {
                    nm.F2(zkfVar);
                    break;
                } else {
                    int M0 = chatActivityEnterView.M0(aje.y8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        ukf ukfVar = i5 < arrayList2.size() ? (ukf) arrayList2.get(i5) : null;
                        if (ukfVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            h63 h63Var = mq3.M0;
                            h6.e(new k7(context2, charSequence, null, M0, z), 44, new xe((Object) rkfVar, i5, (byte) 23));
                            cVar = cVar2;
                            km8Var = h6;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = ukfVar.a;
                            boolean z2 = i5 == i3;
                            h63 h63Var2 = mq3.M0;
                            k7 k7Var = new k7(context3, charSequence2, str3, M0, z2);
                            h6.e(k7Var, 54, null);
                            cVar = cVar2;
                            km8Var = h6;
                            k7Var.setOnClickListener(new ah((Object) cVar, (Object) ukfVar, M0, (Object) km8Var, (byte) 2));
                        }
                        i5++;
                        h6 = km8Var;
                        cVar2 = cVar;
                    }
                    km8 km8Var2 = h6;
                    km8Var2.M = new ep1(zkfVar, (byte) 18);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    km8Var2.I = iArr[1];
                    km8Var2.K = nm.M(316.0f);
                    km8Var2.o();
                    break;
                }
            case 5:
                TLObject tLObject4 = (TLObject) obj4;
                ArrayList arrayList3 = (ArrayList) obj5;
                AtomicInteger atomicInteger = (AtomicInteger) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                up1 up1Var = (up1) obj;
                if (((TLRPC.TL_error) obj6) == null && (tLObject4 instanceof m6d)) {
                    arrayList3.set(i3, (m6d) tLObject4);
                }
                atomicInteger.getAndIncrement();
                if (atomicInteger.get() == arrayList4.size()) {
                    up1Var.run();
                    break;
                }
                break;
            case 6:
                sc5 sc5Var = (sc5) obj6;
                pc5 pc5Var = (pc5) obj5;
                String str4 = (String) obj3;
                oa5 oa5Var = (oa5) obj2;
                d8f d8fVar = (d8f) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = pc5Var.d;
                    sscVar = pc5Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj4);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(oa5Var, sscVar, pc5Var.h, pc5Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", pc5Var.i).put("disconnect", i3 < 0 && "disconnect".equals(pc5Var.e));
                } catch (Exception e2) {
                    h = sc5.h("encrypt response", e2);
                    jSONObject = null;
                }
                if (!gj7.w1(sc5Var.a).d4.edit().putString(sc5.k(sscVar.id, pc5Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                h = null;
                nm.h3(new i35((Object) sc5Var, (Object) jSONObject, (Object) d8fVar, (Object) h, (Object) pc5Var, (byte) 4));
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj6;
                Context context4 = (Context) obj5;
                qzc qzcVar = (qzc) obj4;
                JSONObject jSONObject4 = (JSONObject) obj3;
                wie wieVar2 = (wie) obj2;
                dd5 dd5Var = (dd5) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i6 = this.d;
                    org.telegram.ui.Wallet.c F = org.telegram.ui.Wallet.c.F(i6);
                    String A = F.A();
                    byte[] G = F.G();
                    if (A == null || G == null || F.b == null) {
                        u41.c0(ki6.M0(2131742305, null));
                        dd5Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                sc5.G(A, jSONObject5);
                                gd5.c(context4, i6, qzcVar, jSONObject5, A, (byte[]) G.clone(), wieVar2, dd5Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                sc5.I(jSONObject6, A, currentTime);
                                gd5.d(context4, i6, qzcVar, new rc5(jSONObject6), A, (byte[]) G.clone(), wieVar2, dd5Var);
                            }
                            break;
                        } catch (Exception e3) {
                            u41.c0(sc5.h("widget call", e3));
                            dd5Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                hi5.a((ze) obj6, (d21) obj5, (TLObject) obj4, this.d, (Activity) obj3, (k4c) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                r4c r4cVar = (r4c) obj2;
                j66 j66Var2 = (j66) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.I1;
                if (tL_error2 != null) {
                    boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error2.text);
                    ArrayList arrayList5 = launchActivity2.h0;
                    if (equalsIgnoreCase) {
                        b0 = u41.b0((e) h50.g(1, arrayList5));
                        i = 2131746960;
                    } else {
                        b0 = u41.b0((e) h50.g(1, arrayList5));
                        i = 2131746961;
                    }
                    emb.w(null, i, b0, null);
                } else if (!launchActivity2.isFinishing()) {
                    if (tLObject5 instanceof bfd) {
                        uca ucaVar = launchActivity2.b1;
                        launchActivity2.b1 = null;
                        o5b.v(launchActivity2.S, false).X(null, r4cVar, (bfd) tLObject5, new w66(j66Var2, c == true ? 1 : 0), new b76(ucaVar, b2));
                        break;
                    } else {
                        if (tLObject5 instanceof yed) {
                            yed yedVar = (yed) tLObject5;
                            gj7.w1(i3).q4(yedVar.users, false);
                            mVar = new m(yedVar, null, str6, launchActivity2.O().getLastFragment());
                        } else {
                            mVar = tLObject5 instanceof cfd ? new m((cfd) tLObject5) : null;
                        }
                        if (mVar != null) {
                            uca ucaVar2 = launchActivity2.b1;
                            if (ucaVar2 != null) {
                                launchActivity2.b1 = null;
                                mVar.d1 = new c76(ucaVar2, b2);
                            }
                            launchActivity2.u0(mVar);
                        }
                    }
                }
                try {
                    j66Var2.run();
                    break;
                } catch (Exception e4) {
                    tg4.g(e4, true);
                    return;
                }
            case 10:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                TLObject tLObject6 = (TLObject) obj4;
                d21 d21Var = (d21) obj5;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                gj7 gj7Var = (gj7) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.I1;
                if (tLObject6 instanceof qzc) {
                    qzc qzcVar2 = (qzc) tLObject6;
                    gj7Var.p4(qzcVar2, false, false);
                    if (n6f.D(qzcVar2)) {
                        if (d21Var != null) {
                            d21Var.b();
                        }
                        launchActivity3.n0(i3, qzcVar2.id, null);
                        break;
                    } else {
                        launchActivity3.Y(i3, qzcVar2, str8, d21Var);
                        break;
                    }
                } else {
                    if (d21Var != null) {
                        d21Var.b();
                    }
                    StringBuilder sb = new StringBuilder("cant import contact token, err=");
                    sb.append(tL_error3 == null ? null : tL_error3.text);
                    tg4.d(sb.toString());
                    e R = LaunchActivity.R();
                    if (R != null) {
                        emb.w(null, 2131747703, u41.b0(R), null);
                        break;
                    }
                }
                break;
            case 11:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                zm3 zm3Var = (zm3) obj5;
                e eVar = (e) obj2;
                qzc qzcVar3 = (qzc) obj;
                String str10 = (String) obj3;
                String str11 = LaunchActivity.I1;
                if (emb.d(hqb.b, (TLObject) obj4)) {
                    sy6.e0(i3).I0(false, true, new i35((Object) launchActivity4, (Object) zm3Var, (Object) eVar, (Object) qzcVar3, (Object) str10, (byte) 12));
                    break;
                }
                break;
            case 12:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj5;
                TLObject tLObject7 = (TLObject) obj4;
                ze zeVar2 = (ze) obj2;
                j66 j66Var3 = (j66) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.I1;
                ArrayList arrayList6 = launchActivity5.h0;
                if (!launchActivity5.isFinishing()) {
                    if (tL_error4 != null) {
                        j66Var = j66Var3;
                        launchActivity = launchActivity5;
                        if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.T() != null) {
                            du2.v(null, 2131748794, u41.b0(LaunchActivity.T()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M02 = ki6.M0(R.string.AppName, null);
                        ze zeVar3 = alertDialog$Builder.a;
                        zeVar3.V = M02;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                        launchActivity.G0(alertDialog$Builder);
                    } else if (launchActivity5.s0 != null) {
                        dwb dwbVar = (dwb) tLObject7;
                        tub tubVar = dwbVar.chat;
                        if (tubVar != null) {
                            if (pe2.l0(tubVar)) {
                                tub tubVar2 = dwbVar.chat;
                                if (!tubVar2.kicked) {
                                    if (!pe2.t0(tubVar2)) {
                                        if (!(dwbVar instanceof hwb)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            gj7.w1(i3).h4(dwbVar.chat, false);
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(dwbVar.chat);
                            xl7.b0(i3).r1(null, arrayList7, false, true);
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", dwbVar.chat.id);
                            if (arrayList6.isEmpty() || gj7.w1(i3).C(bundle, (e) h50.g(1, arrayList6), null, null)) {
                                boolean[] zArr2 = new boolean[1];
                                zeVar2.setOnCancelListener(new lp1(zArr2, c2 == true ? 1 : 0));
                                if (!dwbVar.chat.forum) {
                                    gj7.w1(i3).s0(-dwbVar.chat.id, 0, new un2((byte) 9, launchActivity5, j66Var3, zArr2, bundle, dwbVar, false));
                                    break;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", dwbVar.chat.id);
                                    launchActivity5.u0(uue.O0(launchActivity5, bundle2));
                                }
                            }
                            j66Var = j66Var3;
                        }
                        j66Var = j66Var3;
                        rqc rqcVar = dwbVar.subscription_pricing;
                        if (rqcVar == null || dwbVar.can_refulfill_subscription) {
                            e eVar2 = (e) h50.g(1, arrayList6);
                            eVar2.showDialog(new g36(launchActivity5, dwbVar, str12, eVar2, eVar2 instanceof yv1 ? ((yv1) eVar2).Na : null));
                        } else {
                            long j = rqcVar.amount;
                            gj7.w1(i3).h4(dwbVar.chat, false);
                            o5b.v(launchActivity5.S, false).i0(str12, dwbVar, new j00((Object) launchActivity5, j, (byte) 3));
                        }
                    } else {
                        j66Var = j66Var3;
                        launchActivity = launchActivity5;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity);
                        String M022 = ki6.M0(R.string.AppName, null);
                        ze zeVar32 = alertDialog$Builder2.a;
                        zeVar32.V = M022;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                            zeVar32.X = ki6.M0(2131750605, null);
                        } else if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED")) {
                            zeVar32.V = ki6.M0(2131750798, null);
                            zeVar32.X = ki6.M0(2131748794, null);
                        } else {
                            zeVar32.X = ki6.M0(2131748717, null);
                        }
                        alertDialog$Builder2.j(ki6.M0(2131747396, null), null);
                        launchActivity.G0(alertDialog$Builder2);
                    }
                    try {
                        j66Var.run();
                        break;
                    } catch (Exception e5) {
                        tg4.g(e5, true);
                        return;
                    }
                }
                break;
            case 13:
                zn6 zn6Var = (zn6) obj6;
                String str14 = (String) obj3;
                fk0 fk0Var = (fk0) obj5;
                List list = (List) obj4;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                po6 po6Var = zn6Var.w;
                StringBuilder p = vs8.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(ck0.i(fk0Var.a));
                tg4.b(p.toString());
                int i7 = fk0Var.a;
                if (i7 != 0) {
                    zn6Var.e = "BILLING_".concat(ck0.i(i7));
                    new u41(po6Var.d0, null).H(R.raw.error, ki6.a0(null, null, 2131743327, ck0.i(fk0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    ix8 ix8Var = (ix8) list.get(0);
                    fx8 a = ix8Var.a();
                    n8c n8cVar = new n8c();
                    n8cVar.currency = a.c;
                    n8cVar.amount = (long) (Math.pow(10.0d, ck0.h().g(n8cVar.currency)) * (a.b / 1000000.0d));
                    n8cVar.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    n8cVar.phone_number = str16;
                    int i8 = this.d;
                    n8cVar.premium_days = i8;
                    StringBuilder p2 = vs8.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(n8cVar.currency);
                    p2.append(" amount=");
                    p2.append(n8cVar.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    tg4.b(p2.toString());
                    r4e r4eVar = new r4e();
                    r4eVar.purpose = n8cVar;
                    i2 = ((e) po6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(r4eVar, new na1(zn6Var, a, i8, ix8Var, n8cVar, str14, r4eVar, (byte) 3), 10);
                    break;
                } else {
                    zn6Var.e = "PRODUCT_NOT_FOUND";
                    new u41(po6Var.d0, null).H(R.raw.error, ki6.a0(null, null, 2131743327, "PRODUCT_NOT_FOUND"));
                    break;
                }
                break;
            case 14:
                ArrayList arrayList8 = (ArrayList) obj5;
                xo6 xo6Var = (xo6) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject8 = (TLObject) obj4;
                gj7 gj7Var2 = (gj7) obj;
                x77 x77Var = ((t77) obj6).h;
                if (x77Var.n0 != 0 && i3 == x77Var.m0 && x77Var.H != null && x77Var.y != null) {
                    x77Var.W(xo6Var, arrayList8, false);
                    if (tL_error5 == null) {
                        m6d m6dVar = (m6d) tLObject8;
                        gj7Var2.q4(m6dVar.users, false);
                        gj7Var2.j4(m6dVar.chats, false);
                        x77Var.y.isEmpty();
                        if (!m6dVar.participants.isEmpty()) {
                            long e6 = b6f.h(x77Var.f).e();
                            for (int i9 = 0; i9 < m6dVar.participants.size(); i9++) {
                                long G1 = xa7.G1(m6dVar.participants.get(i9).peer);
                                if (x77Var.H.h(G1) < 0 && ((G1 != 0 || x77Var.H.h(e6) < 0) && (x77Var.o0 || (G1 != e6 && G1 != 0)))) {
                                    if (G1 < 0) {
                                        tub O0 = gj7Var2.O0(Long.valueOf(-G1));
                                        if (O0 == null) {
                                            break;
                                        } else {
                                            x77Var.y.add(O0);
                                        }
                                    } else {
                                        qzc b22 = gj7Var2.b2(Long.valueOf(G1));
                                        if (b22 == null) {
                                            break;
                                        } else {
                                            x77Var.y.add(b22);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    x77Var.f();
                    x77Var.Z.O(!x77Var.y.isEmpty());
                }
                x77Var.n0 = 0;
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
                    g16 K = g16.K(profileActivity, view);
                    K.Z(profileActivity.a.c1(view, false));
                    K.w = false;
                    K.b(R.drawable.msg_copy, ki6.M0(2131751690, null), new lb5((Object) profileActivity, (Object) str17, i3, (byte) 29), false);
                    K.l(R.drawable.msg_translate, ki6.M0(2131743405, null), new xx8((Object) profileActivity, (Object) strArr, (Object) str18, (Object) str17, (byte) 0), zArr3[0]);
                    K.c0();
                    break;
                }
                break;
            case 16:
                StringBuilder sb2 = new StringBuilder();
                ss6.x(sb2, gj7.w1(i3).S2, "/", (String) obj3, "/c/");
                sb2.append(((iqc) obj5).collection_id);
                String sb3 = sb2.toString();
                new g29((loa) obj6, (Context) obj4, sb3, sb3, (wie) obj2, (e) obj).show();
                break;
            case 17:
                vfa vfaVar = (vfa) obj6;
                TLObject tLObject9 = (TLObject) obj4;
                p3c p3cVar = (p3c) obj5;
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) obj2;
                hfa hfaVar = (hfa) obj;
                String str19 = (String) obj3;
                if (tLObject9 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = p3cVar;
                    tL_inputMediaUploadedPhoto.spoiler = tL_inputMediaUploadedDocument.spoiler;
                    i3c i3cVar = new i3c((byte) 0);
                    tL_inputMediaUploadedPhoto.video = i3cVar;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject9).document;
                    i3cVar.id = document.id;
                    i3cVar.access_hash = document.access_hash;
                    byte[] bArr = document.file_reference;
                    i3cVar.file_reference = bArr;
                    if (bArr == null) {
                        i3cVar.file_reference = new byte[0];
                    }
                    y2e y2eVar = (y2e) hfaVar.c;
                    if (i3 >= 0 && i3 < y2eVar.multi_media.size()) {
                        y2eVar.multi_media.get(i3).media = tL_inputMediaUploadedPhoto;
                    }
                    ArrayList arrayList9 = hfaVar.A;
                    if (arrayList9 != null && i3 >= 0 && i3 < arrayList9.size()) {
                        hfaVar.A.set(i3, tL_inputMediaUploadedPhoto);
                    }
                    hfaVar.j = null;
                    hfaVar.i = null;
                    HashMap hashMap = hfaVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    vfaVar.z0(hfaVar, tL_inputMediaUploadedPhoto, null, str19);
                    break;
                } else {
                    hfaVar.c();
                    break;
                }
                break;
            case 18:
                TLObject tLObject10 = (TLObject) obj4;
                TLRPC.Document document2 = (TLRPC.Document) obj5;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                q9e q9eVar = (q9e) obj;
                ((ze) obj6).dismiss();
                if (tLObject10 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject10;
                    sy6.e0(i3).N1(tL_messages_stickerSet, true);
                    if (!sy6.e0(i3).E0(tL_messages_stickerSet.set.id, true)) {
                        sy6.e0(i3).j2(null, tLObject10, 2, null, false, false);
                    }
                    nm.i3(new r0b((Object) tLObject10, (Object) document2, (byte) 19), 250L);
                    break;
                } else if (tL_error6 != null) {
                    if (qh4.r(tL_error6.text)) {
                        qh4.n(i3).u(new Object[]{q9eVar}, obj2);
                        break;
                    } else {
                        u41.e0(tL_error6);
                        break;
                    }
                }
                break;
            default:
                long[] jArr = (long[]) obj3;
                try {
                    ((float[][]) obj5)[i3] = zfb.c((xfb) obj4, jArr[i3] - 200, jArr[i3 + 1], ((long[][]) obj2)[i3], (zfb) obj6, (AtomicBoolean) obj);
                    break;
                } catch (Throwable th) {
                    tg4.e("Dictation: captions: can't hear the video", th);
                }
        }
    }

    public /* synthetic */ bv(ze zeVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, q9e q9eVar) {
        this.a = (byte) 18;
        this.e = zeVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = q9eVar;
    }

    public /* synthetic */ bv(hx0 hx0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, cx0 cx0Var, ex0 ex0Var) {
        this.a = (byte) 1;
        this.e = hx0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = cx0Var;
        this.n = ex0Var;
    }

    public /* synthetic */ bv(zn6 zn6Var, String str, fk0 fk0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = zn6Var;
        this.b = str;
        this.f = fk0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ bv(t77 t77Var, int i, ArrayList arrayList, xo6 xo6Var, TLRPC.TL_error tL_error, TLObject tLObject, gj7 gj7Var) {
        this.a = (byte) 14;
        this.e = t77Var;
        this.d = i;
        this.f = arrayList;
        this.b = xo6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = gj7Var;
    }

    public /* synthetic */ bv(uv7 uv7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = uv7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ bv(loa loaVar, int i, String str, iqc iqcVar, Context context, wie wieVar, e eVar) {
        this.a = (byte) 16;
        this.e = loaVar;
        this.d = i;
        this.b = str;
        this.f = iqcVar;
        this.c = context;
        this.h = wieVar;
        this.n = eVar;
    }

    public /* synthetic */ bv(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ bv(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ bv(TLObject tLObject, ze zeVar, Context context, int i, x7e x7eVar, wie wieVar, zi5 zi5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = zeVar;
        this.f = context;
        this.d = i;
        this.b = x7eVar;
        this.h = wieVar;
        this.n = zi5Var;
    }

    public /* synthetic */ bv(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, up1 up1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = up1Var;
    }

    public /* synthetic */ bv(c cVar, zkf zkfVar, yu9 yu9Var, ArrayList arrayList, ArrayList arrayList2, int i, rkf rkfVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = zkfVar;
        this.c = yu9Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = rkfVar;
    }

    public /* synthetic */ bv(LaunchActivity launchActivity, TLObject tLObject, int i, zm3 zm3Var, e eVar, qzc qzcVar, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = zm3Var;
        this.h = eVar;
        this.n = qzcVar;
        this.b = str;
    }

    public /* synthetic */ bv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, ze zeVar, j66 j66Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = zeVar;
        this.n = j66Var;
        this.b = str;
    }

    public /* synthetic */ bv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, r4c r4cVar, j66 j66Var, int i, String str) {
        this.a = (byte) 9;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = r4cVar;
        this.n = j66Var;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ bv(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
