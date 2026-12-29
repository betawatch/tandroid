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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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

    public /* synthetic */ bv(ze zeVar, e21 e21Var, TLObject tLObject, int i, Activity activity, b7c b7cVar, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = zeVar;
        this.f = e21Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = b7cVar;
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
        co8 co8Var;
        String h;
        JSONObject jSONObject;
        lvc lvcVar;
        JSONObject put;
        m mVar;
        v41 b0;
        int i;
        m66 m66Var;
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
                n3e n3eVar = (n3e) obj;
                if (lVar.K0 != 0 && i3 == lVar.M0) {
                    if (evVar != null) {
                        evVar.b();
                    }
                    lVar.K0 = 0;
                    lVar.Z(false);
                    if (lVar.Z) {
                        if (tLObject instanceof ehd) {
                            ehd ehdVar = (ehd) tLObject;
                            mk7.w1(lVar.b0).o4(ehdVar.users, false);
                            mk7.w1(lVar.b0).h4(ehdVar.chats, false);
                            d5d d5dVar = ehdVar.webpage;
                            if (d5dVar == null || !(d5dVar.cached_page instanceof kkc)) {
                                if (!((Boolean) zuVar.run()).booleanValue()) {
                                    if (mk7.w1(lVar.b0).V2(n3eVar.url)) {
                                        lVar.d(1, n3eVar.url);
                                        break;
                                    } else {
                                        f21.u(lVar.P, n3eVar.url);
                                        break;
                                    }
                                }
                            } else {
                                lVar.e(d5dVar, str, 1);
                                break;
                            }
                        } else {
                            if (tLObject instanceof e5d) {
                                e5d e5dVar = (e5d) tLObject;
                                if (e5dVar.cached_page instanceof kkc) {
                                    lVar.e(e5dVar, str, 1);
                                    break;
                                }
                            }
                            if (!((Boolean) zuVar.run()).booleanValue()) {
                                if (mk7.w1(lVar.b0).V2(n3eVar.url)) {
                                    lVar.d(1, n3eVar.url);
                                    break;
                                } else {
                                    f21.u(lVar.P, n3eVar.url);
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
                dx0 dx0Var = (dx0) obj2;
                fx0 fx0Var = (fx0) obj;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("req_id", str2);
                    if (tLObject2 instanceof d0c) {
                        jSONObject2.put("result", new JSONTokener(((d0c) tLObject2).data).nextValue());
                    } else if (tL_error != null) {
                        jSONObject2.put("error", tL_error.text);
                    }
                    hx0.t(i3, dx0Var, fx0Var, "custom_method_invoked", jSONObject2);
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    hx0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj4;
                ze zeVar = (ze) obj6;
                Context context = (Context) obj5;
                uae uaeVar = (uae) obj3;
                ule uleVar = (ule) obj2;
                bj5 bj5Var = (bj5) obj;
                if (tLObject3 instanceof hjd) {
                    zeVar.dismiss();
                    ab1.u0(context, this.d, uaeVar.call, ((hjd) tLObject3).link, uleVar, true, true);
                } else {
                    zeVar.dismiss();
                }
                nm.h3(bj5Var);
                break;
            case 3:
                y6c y6cVar = (y6c) obj6;
                vbe vbeVar = new vbe();
                vbeVar.call = y6cVar;
                vbeVar.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(vbeVar, new oa1(i4, y6cVar, (String[]) obj5, (FrameLayout) obj4, (od6) obj3, (dz0) obj2, (ule) obj));
                break;
            case 4:
                c cVar2 = (c) obj6;
                tof tofVar = (tof) obj5;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                lof lofVar = (lof) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                co8 h6 = chatActivityEnterView.H3.h6(tofVar, (sw9) obj4);
                if (h6 == null) {
                    nm.F2(tofVar);
                    break;
                } else {
                    int M0 = chatActivityEnterView.M0(yle.y8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        oof oofVar = i5 < arrayList2.size() ? (oof) arrayList2.get(i5) : null;
                        if (oofVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            i63 i63Var = nq3.M0;
                            h6.e(new k7(context2, charSequence, null, M0, z), 44, new xe((Object) lofVar, i5, (byte) 23));
                            cVar = cVar2;
                            co8Var = h6;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = oofVar.a;
                            boolean z2 = i5 == i3;
                            i63 i63Var2 = nq3.M0;
                            k7 k7Var = new k7(context3, charSequence2, str3, M0, z2);
                            h6.e(k7Var, 54, null);
                            cVar = cVar2;
                            co8Var = h6;
                            k7Var.setOnClickListener(new ah((Object) cVar, (Object) oofVar, M0, (Object) co8Var, (byte) 2));
                        }
                        i5++;
                        h6 = co8Var;
                        cVar2 = cVar;
                    }
                    co8 co8Var2 = h6;
                    co8Var2.M = new jp1(tofVar, (byte) 18);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    co8Var2.I = iArr[1];
                    co8Var2.K = nm.M(316.0f);
                    co8Var2.o();
                    break;
                }
            case 5:
                TLObject tLObject4 = (TLObject) obj4;
                ArrayList arrayList3 = (ArrayList) obj5;
                AtomicInteger atomicInteger = (AtomicInteger) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                ip1 ip1Var = (ip1) obj;
                if (((TLRPC.TL_error) obj6) == null && (tLObject4 instanceof g9d)) {
                    arrayList3.set(i3, (g9d) tLObject4);
                }
                atomicInteger.getAndIncrement();
                if (atomicInteger.get() == arrayList4.size()) {
                    ip1Var.run();
                    break;
                }
                break;
            case 6:
                uc5 uc5Var = (uc5) obj6;
                rc5 rc5Var = (rc5) obj5;
                String str4 = (String) obj3;
                pa5 pa5Var = (pa5) obj2;
                ubf ubfVar = (ubf) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = rc5Var.d;
                    lvcVar = rc5Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj4);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(pa5Var, lvcVar, rc5Var.h, rc5Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", rc5Var.i).put("disconnect", i3 < 0 && "disconnect".equals(rc5Var.e));
                } catch (Exception e2) {
                    h = uc5.h("encrypt response", e2);
                    jSONObject = null;
                }
                if (!mk7.w1(uc5Var.a).d4.edit().putString(uc5.k(lvcVar.id, rc5Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                h = null;
                nm.h3(new j35((Object) uc5Var, (Object) jSONObject, (Object) ubfVar, (Object) h, (Object) rc5Var, (byte) 4));
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj6;
                Context context4 = (Context) obj5;
                k2d k2dVar = (k2d) obj4;
                JSONObject jSONObject4 = (JSONObject) obj3;
                ule uleVar2 = (ule) obj2;
                fd5 fd5Var = (fd5) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i6 = this.d;
                    org.telegram.ui.Wallet.c F = org.telegram.ui.Wallet.c.F(i6);
                    String A = F.A();
                    byte[] G = F.G();
                    if (A == null || G == null || F.b == null) {
                        v41.c0(fj6.M0(2131742270, null));
                        fd5Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                uc5.G(A, jSONObject5);
                                id5.c(context4, i6, k2dVar, jSONObject5, A, (byte[]) G.clone(), uleVar2, fd5Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                uc5.I(jSONObject6, A, currentTime);
                                id5.d(context4, i6, k2dVar, new tc5(jSONObject6), A, (byte[]) G.clone(), uleVar2, fd5Var);
                            }
                            break;
                        } catch (Exception e3) {
                            v41.c0(uc5.h("widget call", e3));
                            fd5Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                ji5.a((ze) obj6, (e21) obj5, (TLObject) obj4, this.d, (Activity) obj3, (b7c) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                i7c i7cVar = (i7c) obj2;
                m66 m66Var2 = (m66) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.I1;
                if (tL_error2 != null) {
                    boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error2.text);
                    ArrayList arrayList5 = launchActivity2.h0;
                    if (equalsIgnoreCase) {
                        b0 = v41.b0((e) h50.g(1, arrayList5));
                        i = 2131746927;
                    } else {
                        b0 = v41.b0((e) h50.g(1, arrayList5));
                        i = 2131746928;
                    }
                    mob.w(null, i, b0, null);
                } else if (!launchActivity2.isFinishing()) {
                    if (tLObject5 instanceof vhd) {
                        oea oeaVar = launchActivity2.b1;
                        launchActivity2.b1 = null;
                        h7b.v(launchActivity2.S, false).X(null, i7cVar, (vhd) tLObject5, new z66(m66Var2, c == true ? 1 : 0), new e76(oeaVar, b2));
                        break;
                    } else {
                        if (tLObject5 instanceof shd) {
                            shd shdVar = (shd) tLObject5;
                            mk7.w1(i3).o4(shdVar.users, false);
                            mVar = new m(shdVar, null, str6, launchActivity2.O().getLastFragment());
                        } else {
                            mVar = tLObject5 instanceof whd ? new m((whd) tLObject5) : null;
                        }
                        if (mVar != null) {
                            oea oeaVar2 = launchActivity2.b1;
                            if (oeaVar2 != null) {
                                launchActivity2.b1 = null;
                                mVar.d1 = new f76(oeaVar2, b2);
                            }
                            launchActivity2.u0(mVar);
                        }
                    }
                }
                try {
                    m66Var2.run();
                    break;
                } catch (Exception e4) {
                    ug4.g(e4, true);
                    return;
                }
            case 10:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                TLObject tLObject6 = (TLObject) obj4;
                e21 e21Var = (e21) obj5;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                mk7 mk7Var = (mk7) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.I1;
                if (tLObject6 instanceof k2d) {
                    k2d k2dVar2 = (k2d) tLObject6;
                    mk7Var.n4(k2dVar2, false, false);
                    if (faf.D(k2dVar2)) {
                        if (e21Var != null) {
                            e21Var.b();
                        }
                        launchActivity3.n0(i3, k2dVar2.id, null);
                        break;
                    } else {
                        launchActivity3.Y(i3, k2dVar2, str8, e21Var);
                        break;
                    }
                } else {
                    if (e21Var != null) {
                        e21Var.b();
                    }
                    StringBuilder sb = new StringBuilder("cant import contact token, err=");
                    sb.append(tL_error3 == null ? null : tL_error3.text);
                    ug4.d(sb.toString());
                    e R = LaunchActivity.R();
                    if (R != null) {
                        mob.w(null, 2131747670, v41.b0(R), null);
                        break;
                    }
                }
                break;
            case 11:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                an3 an3Var = (an3) obj5;
                e eVar = (e) obj2;
                k2d k2dVar3 = (k2d) obj;
                String str10 = (String) obj3;
                String str11 = LaunchActivity.I1;
                if (mob.d(psb.b, (TLObject) obj4)) {
                    zz6.e0(i3).I0(false, true, new j35((Object) launchActivity4, (Object) an3Var, (Object) eVar, (Object) k2dVar3, (Object) str10, (byte) 12));
                    break;
                }
                break;
            case 12:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj5;
                TLObject tLObject7 = (TLObject) obj4;
                ze zeVar2 = (ze) obj2;
                m66 m66Var3 = (m66) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.I1;
                ArrayList arrayList6 = launchActivity5.h0;
                if (!launchActivity5.isFinishing()) {
                    if (tL_error4 != null) {
                        m66Var = m66Var3;
                        launchActivity = launchActivity5;
                        if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.T() != null) {
                            eu2.v(null, 2131748794, v41.b0(LaunchActivity.T()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M02 = fj6.M0(R.string.AppName, null);
                        ze zeVar3 = alertDialog$Builder.a;
                        zeVar3.V = M02;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                        launchActivity.G0(alertDialog$Builder);
                    } else if (launchActivity5.s0 != null) {
                        lyb lybVar = (lyb) tLObject7;
                        bxb bxbVar = lybVar.chat;
                        if (bxbVar != null) {
                            if (qe2.l0(bxbVar)) {
                                bxb bxbVar2 = lybVar.chat;
                                if (!bxbVar2.kicked) {
                                    if (!qe2.t0(bxbVar2)) {
                                        if (!(lybVar instanceof pyb)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            mk7.w1(i3).f4(lybVar.chat, false);
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(lybVar.chat);
                            cn7.c0(i3).s1(null, arrayList7, false, true);
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", lybVar.chat.id);
                            if (arrayList6.isEmpty() || mk7.w1(i3).C(bundle, (e) h50.g(1, arrayList6), null, null)) {
                                boolean[] zArr2 = new boolean[1];
                                zeVar2.setOnCancelListener(new op1(zArr2, c2 == true ? 1 : 0));
                                if (!lybVar.chat.forum) {
                                    mk7.w1(i3).s0(-lybVar.chat.id, 0, new vn2((byte) 9, launchActivity5, m66Var3, zArr2, bundle, lybVar, false));
                                    break;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", lybVar.chat.id);
                                    launchActivity5.u0(xxe.O0(launchActivity5, bundle2));
                                }
                            }
                            m66Var = m66Var3;
                        }
                        m66Var = m66Var3;
                        jtc jtcVar = lybVar.subscription_pricing;
                        if (jtcVar == null || lybVar.can_refulfill_subscription) {
                            e eVar2 = (e) h50.g(1, arrayList6);
                            eVar2.showDialog(new h36(launchActivity5, lybVar, str12, eVar2, eVar2 instanceof yv1 ? ((yv1) eVar2).Na : null));
                        } else {
                            long j = jtcVar.amount;
                            mk7.w1(i3).f4(lybVar.chat, false);
                            h7b.v(launchActivity5.S, false).i0(str12, lybVar, new j00((Object) launchActivity5, j, (byte) 3));
                        }
                    } else {
                        m66Var = m66Var3;
                        launchActivity = launchActivity5;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity);
                        String M022 = fj6.M0(R.string.AppName, null);
                        ze zeVar32 = alertDialog$Builder2.a;
                        zeVar32.V = M022;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                            zeVar32.X = fj6.M0(2131750605, null);
                        } else if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED")) {
                            zeVar32.V = fj6.M0(2131750798, null);
                            zeVar32.X = fj6.M0(2131748794, null);
                        } else {
                            zeVar32.X = fj6.M0(2131748717, null);
                        }
                        alertDialog$Builder2.j(fj6.M0(2131747363, null), null);
                        launchActivity.G0(alertDialog$Builder2);
                    }
                    try {
                        m66Var.run();
                        break;
                    } catch (Exception e5) {
                        ug4.g(e5, true);
                        return;
                    }
                }
                break;
            case 13:
                uo6 uo6Var = (uo6) obj6;
                String str14 = (String) obj3;
                fk0 fk0Var = (fk0) obj5;
                List list = (List) obj4;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                kp6 kp6Var = uo6Var.w;
                StringBuilder p = nu8.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(ck0.i(fk0Var.a));
                ug4.b(p.toString());
                int i7 = fk0Var.a;
                if (i7 != 0) {
                    uo6Var.e = "BILLING_".concat(ck0.i(i7));
                    new v41(kp6Var.d0, null).H(R.raw.error, fj6.a0(null, null, 2131743293, ck0.i(fk0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    zy8 zy8Var = (zy8) list.get(0);
                    wy8 a = zy8Var.a();
                    ebc ebcVar = new ebc();
                    ebcVar.currency = a.c;
                    ebcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(ebcVar.currency)) * (a.b / 1000000.0d));
                    ebcVar.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    ebcVar.phone_number = str16;
                    int i8 = this.d;
                    ebcVar.premium_days = i8;
                    StringBuilder p2 = nu8.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(ebcVar.currency);
                    p2.append(" amount=");
                    p2.append(ebcVar.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    ug4.b(p2.toString());
                    o7e o7eVar = new o7e();
                    o7eVar.purpose = ebcVar;
                    i2 = ((e) kp6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(o7eVar, new oa1(uo6Var, a, i8, zy8Var, ebcVar, str14, o7eVar, (byte) 3), 10);
                    break;
                } else {
                    uo6Var.e = "PRODUCT_NOT_FOUND";
                    new v41(kp6Var.d0, null).H(R.raw.error, fj6.a0(null, null, 2131743293, "PRODUCT_NOT_FOUND"));
                    break;
                }
                break;
            case 14:
                ArrayList arrayList8 = (ArrayList) obj5;
                sp6 sp6Var = (sp6) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject8 = (TLObject) obj4;
                mk7 mk7Var2 = (mk7) obj;
                d97 d97Var = ((z87) obj6).h;
                if (d97Var.n0 != 0 && i3 == d97Var.m0 && d97Var.H != null && d97Var.y != null) {
                    d97Var.W(sp6Var, arrayList8, false);
                    if (tL_error5 == null) {
                        g9d g9dVar = (g9d) tLObject8;
                        mk7Var2.o4(g9dVar.users, false);
                        mk7Var2.h4(g9dVar.chats, false);
                        d97Var.y.isEmpty();
                        if (!g9dVar.participants.isEmpty()) {
                            long e6 = t9f.h(d97Var.f).e();
                            for (int i9 = 0; i9 < g9dVar.participants.size(); i9++) {
                                long G1 = dc7.G1(g9dVar.participants.get(i9).peer);
                                if (d97Var.H.h(G1) < 0 && ((G1 != 0 || d97Var.H.h(e6) < 0) && (d97Var.o0 || (G1 != e6 && G1 != 0)))) {
                                    if (G1 < 0) {
                                        bxb O0 = mk7Var2.O0(Long.valueOf(-G1));
                                        if (O0 == null) {
                                            break;
                                        } else {
                                            d97Var.y.add(O0);
                                        }
                                    } else {
                                        k2d b22 = mk7Var2.b2(Long.valueOf(G1));
                                        if (b22 == null) {
                                            break;
                                        } else {
                                            d97Var.y.add(b22);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    d97Var.f();
                    d97Var.Z.O(!d97Var.y.isEmpty());
                }
                d97Var.n0 = 0;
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
                    h16 K = h16.K(profileActivity, view);
                    K.Z(profileActivity.a.c1(view, false));
                    K.w = false;
                    K.b(R.drawable.msg_copy, fj6.M0(2131751690, null), new nb5((Object) profileActivity, (Object) str17, i3, (byte) 29), false);
                    K.l(R.drawable.msg_translate, fj6.M0(2131743371, null), new pz8((Object) profileActivity, (Object) strArr, (Object) str18, (Object) str17, (byte) 1), zArr3[0]);
                    K.c0();
                    break;
                }
                break;
            case 16:
                StringBuilder sb2 = new StringBuilder();
                zt6.x(sb2, mk7.w1(i3).S2, "/", (String) obj3, "/c/");
                sb2.append(((atc) obj5).collection_id);
                String sb3 = sb2.toString();
                new x39((eqa) obj6, (Context) obj4, sb3, sb3, (ule) obj2, (e) obj).show();
                break;
            case 17:
                oha ohaVar = (oha) obj6;
                TLObject tLObject9 = (TLObject) obj4;
                g6c g6cVar = (g6c) obj5;
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) obj2;
                aha ahaVar = (aha) obj;
                String str19 = (String) obj3;
                if (tLObject9 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = g6cVar;
                    tL_inputMediaUploadedPhoto.spoiler = tL_inputMediaUploadedDocument.spoiler;
                    z5c z5cVar = new z5c((byte) 0);
                    tL_inputMediaUploadedPhoto.video = z5cVar;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject9).document;
                    z5cVar.id = document.id;
                    z5cVar.access_hash = document.access_hash;
                    byte[] bArr = document.file_reference;
                    z5cVar.file_reference = bArr;
                    if (bArr == null) {
                        z5cVar.file_reference = new byte[0];
                    }
                    v5e v5eVar = (v5e) ahaVar.c;
                    if (i3 >= 0 && i3 < v5eVar.multi_media.size()) {
                        v5eVar.multi_media.get(i3).media = tL_inputMediaUploadedPhoto;
                    }
                    ArrayList arrayList9 = ahaVar.A;
                    if (arrayList9 != null && i3 >= 0 && i3 < arrayList9.size()) {
                        ahaVar.A.set(i3, tL_inputMediaUploadedPhoto);
                    }
                    ahaVar.j = null;
                    ahaVar.i = null;
                    HashMap hashMap = ahaVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    ohaVar.z0(ahaVar, tL_inputMediaUploadedPhoto, null, str19);
                    break;
                } else {
                    ahaVar.c();
                    break;
                }
                break;
            case 18:
                TLObject tLObject10 = (TLObject) obj4;
                TLRPC.Document document2 = (TLRPC.Document) obj5;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                nce nceVar = (nce) obj;
                ((ze) obj6).dismiss();
                if (tLObject10 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject10;
                    zz6.e0(i3).N1(tL_messages_stickerSet, true);
                    if (!zz6.e0(i3).E0(tL_messages_stickerSet.set.id, true)) {
                        zz6.e0(i3).j2(null, tLObject10, 2, null, false, false);
                    }
                    nm.i3(new o1b((Object) tLObject10, (Object) document2, (byte) 24), 250L);
                    break;
                } else if (tL_error6 != null) {
                    if (rh4.r(tL_error6.text)) {
                        rh4.n(i3).u(new Object[]{nceVar}, obj2);
                        break;
                    } else {
                        v41.e0(tL_error6);
                        break;
                    }
                }
                break;
            default:
                long[] jArr = (long[]) obj3;
                try {
                    ((float[][]) obj5)[i3] = uhb.d((rhb) obj4, jArr[i3] - 200, jArr[i3 + 1], ((long[][]) obj2)[i3], (uhb) obj6, (AtomicBoolean) obj);
                    break;
                } catch (Throwable th) {
                    ug4.e("Dictation: captions: can't hear the video", th);
                }
        }
    }

    public /* synthetic */ bv(ze zeVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, nce nceVar) {
        this.a = (byte) 18;
        this.e = zeVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = nceVar;
    }

    public /* synthetic */ bv(hx0 hx0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, dx0 dx0Var, fx0 fx0Var) {
        this.a = (byte) 1;
        this.e = hx0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = dx0Var;
        this.n = fx0Var;
    }

    public /* synthetic */ bv(uo6 uo6Var, String str, fk0 fk0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = uo6Var;
        this.b = str;
        this.f = fk0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ bv(z87 z87Var, int i, ArrayList arrayList, sp6 sp6Var, TLRPC.TL_error tL_error, TLObject tLObject, mk7 mk7Var) {
        this.a = (byte) 14;
        this.e = z87Var;
        this.d = i;
        this.f = arrayList;
        this.b = sp6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = mk7Var;
    }

    public /* synthetic */ bv(ax7 ax7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = ax7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ bv(eqa eqaVar, int i, String str, atc atcVar, Context context, ule uleVar, e eVar) {
        this.a = (byte) 16;
        this.e = eqaVar;
        this.d = i;
        this.b = str;
        this.f = atcVar;
        this.c = context;
        this.h = uleVar;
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

    public /* synthetic */ bv(TLObject tLObject, ze zeVar, Context context, int i, uae uaeVar, ule uleVar, bj5 bj5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = zeVar;
        this.f = context;
        this.d = i;
        this.b = uaeVar;
        this.h = uleVar;
        this.n = bj5Var;
    }

    public /* synthetic */ bv(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, ip1 ip1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = ip1Var;
    }

    public /* synthetic */ bv(c cVar, tof tofVar, sw9 sw9Var, ArrayList arrayList, ArrayList arrayList2, int i, lof lofVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = tofVar;
        this.c = sw9Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = lofVar;
    }

    public /* synthetic */ bv(LaunchActivity launchActivity, TLObject tLObject, int i, an3 an3Var, e eVar, k2d k2dVar, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = an3Var;
        this.h = eVar;
        this.n = k2dVar;
        this.b = str;
    }

    public /* synthetic */ bv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, ze zeVar, m66 m66Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = zeVar;
        this.n = m66Var;
        this.b = str;
    }

    public /* synthetic */ bv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, i7c i7cVar, m66 m66Var, int i, String str) {
        this.a = (byte) 9;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = i7cVar;
        this.n = m66Var;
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
