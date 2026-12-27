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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.o;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ pv(df dfVar, f31 f31Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = dfVar;
        this.f = f31Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x03ba, code lost:
    
        if (r12.chat.has_geo != false) goto L118;
     */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x04c0  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        c cVar;
        uu8 uu8Var;
        String h;
        JSONObject jSONObject;
        TL_wallet.tonConnectSession tonconnectsession;
        JSONObject put;
        p pVar;
        x51 b0;
        int i;
        hc6 hc6Var;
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
                o oVar = (o) obj6;
                sv svVar = (sv) obj5;
                TLObject tLObject = (TLObject) obj4;
                String str = (String) obj3;
                nv nvVar = (nv) obj2;
                s8d s8dVar = (s8d) obj;
                if (oVar.K0 != 0 && i3 == oVar.M0) {
                    if (svVar != null) {
                        svVar.b();
                    }
                    oVar.K0 = 0;
                    oVar.Z(false);
                    if (oVar.Z) {
                        if (tLObject instanceof tnc) {
                            tnc tncVar = (tnc) tLObject;
                            kq7.w1(oVar.b0).q4(tncVar.users, false);
                            kq7.w1(oVar.b0).j4(tncVar.chats, false);
                            TLRPC.WebPage webPage = tncVar.webpage;
                            if (webPage == null || !(webPage.cached_page instanceof TL_iv.TL_page)) {
                                if (!((Boolean) nvVar.run()).booleanValue()) {
                                    if (kq7.w1(oVar.b0).X2(s8dVar.url)) {
                                        oVar.d(1, s8dVar.url);
                                        break;
                                    } else {
                                        g31.u(oVar.P, s8dVar.url);
                                        break;
                                    }
                                }
                            } else {
                                oVar.e(webPage, str, 1);
                                break;
                            }
                        } else {
                            if (tLObject instanceof TLRPC.TL_webPage) {
                                TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) tLObject;
                                if (tL_webPage.cached_page instanceof TL_iv.TL_page) {
                                    oVar.e(tL_webPage, str, 1);
                                    break;
                                }
                            }
                            if (!((Boolean) nvVar.run()).booleanValue()) {
                                if (kq7.w1(oVar.b0).X2(s8dVar.url)) {
                                    oVar.d(1, s8dVar.url);
                                    break;
                                } else {
                                    g31.u(oVar.P, s8dVar.url);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                hy0 hy0Var = (hy0) obj6;
                String str2 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                cy0 cy0Var = (cy0) obj2;
                ey0 ey0Var = (ey0) obj;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("req_id", str2);
                    if (tLObject2 instanceof l2c) {
                        jSONObject2.put("result", new JSONTokener(((l2c) tLObject2).data).nextValue());
                    } else if (tL_error != null) {
                        jSONObject2.put("error", tL_error.text);
                    }
                    hy0.t(i3, cy0Var, ey0Var, "custom_method_invoked", jSONObject2);
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                    hy0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj4;
                df dfVar = (df) obj6;
                Context context = (Context) obj5;
                zfd zfdVar = (zfd) obj3;
                krd krdVar = (krd) obj2;
                ko5 ko5Var = (ko5) obj;
                if (tLObject3 instanceof fpc) {
                    dfVar.dismiss();
                    gc1.u0(context, this.d, zfdVar.call, ((fpc) tLObject3).link, krdVar, true, true);
                } else {
                    dfVar.dismiss();
                }
                an.h3(ko5Var);
                break;
            case 3:
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) obj6;
                ahd ahdVar = new ahd();
                ahdVar.call = inputGroupCall;
                ahdVar.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(ahdVar, new sb1(i4, inputGroupCall, (String[]) obj5, (FrameLayout) obj4, (pj6) obj3, (d01) obj2, (krd) obj));
                break;
            case 4:
                c cVar2 = (c) obj6;
                mue mueVar = (mue) obj5;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                eue eueVar = (eue) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                uu8 h6 = chatActivityEnterView.H3.h6(mueVar, (kb5) obj4);
                if (h6 == null) {
                    an.F2(mueVar);
                    break;
                } else {
                    int M0 = chatActivityEnterView.M0(ord.y8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        hue hueVar = i5 < arrayList2.size() ? (hue) arrayList2.get(i5) : null;
                        if (hueVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            d93 d93Var = nt3.M0;
                            h6.e(new m7(context2, charSequence, null, M0, z), 44, new bf((Object) eueVar, i5, (byte) 23));
                            cVar = cVar2;
                            uu8Var = h6;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = hueVar.a;
                            boolean z2 = i5 == i3;
                            d93 d93Var2 = nt3.M0;
                            m7 m7Var = new m7(context3, charSequence2, str3, M0, z2);
                            h6.e(m7Var, 54, null);
                            cVar = cVar2;
                            uu8Var = h6;
                            m7Var.setOnClickListener(new dh((Object) cVar, (Object) hueVar, M0, (Object) uu8Var, (byte) 2));
                        }
                        i5++;
                        h6 = uu8Var;
                        cVar2 = cVar;
                    }
                    uu8 uu8Var2 = h6;
                    uu8Var2.M = new tq1(mueVar, (byte) 18);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    uu8Var2.I = iArr[1];
                    uu8Var2.K = an.M(316.0f);
                    uu8Var2.o();
                    break;
                }
            case 5:
                TLObject tLObject4 = (TLObject) obj4;
                ArrayList arrayList3 = (ArrayList) obj5;
                AtomicInteger atomicInteger = (AtomicInteger) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                dr1 dr1Var = (dr1) obj;
                if (((TLRPC.TL_error) obj6) == null && (tLObject4 instanceof pic)) {
                    arrayList3.set(i3, (pic) tLObject4);
                }
                atomicInteger.getAndIncrement();
                if (atomicInteger.get() == arrayList4.size()) {
                    dr1Var.run();
                    break;
                }
                break;
            case 6:
                wg5 wg5Var = (wg5) obj6;
                tg5 tg5Var = (tg5) obj5;
                String str4 = (String) obj3;
                re5 re5Var = (re5) obj2;
                qhe qheVar = (qhe) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = tg5Var.d;
                    tonconnectsession = tg5Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj4);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(re5Var, tonconnectsession, tg5Var.h, tg5Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", tg5Var.i).put("disconnect", i3 < 0 && "disconnect".equals(tg5Var.e));
                } catch (Exception e2) {
                    h = wg5.h("encrypt response", e2);
                    jSONObject = null;
                }
                if (!kq7.w1(wg5Var.a).d4.edit().putString(wg5.k(tonconnectsession.id, tg5Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                h = null;
                an.h3(new j75((Object) wg5Var, (Object) jSONObject, (Object) qheVar, (Object) h, (Object) tg5Var, (byte) 4));
                break;
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj6;
                Context context4 = (Context) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                JSONObject jSONObject4 = (JSONObject) obj3;
                krd krdVar2 = (krd) obj2;
                hh5 hh5Var = (hh5) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i6 = this.d;
                    org.telegram.ui.Wallet.c F = org.telegram.ui.Wallet.c.F(i6);
                    String A = F.A();
                    byte[] G = F.G();
                    if (A == null || G == null || F.b == null) {
                        x51.c0(qo6.M0(2131742305, null));
                        hh5Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                wg5.G(A, jSONObject5);
                                kh5.c(context4, i6, user, jSONObject5, A, (byte[]) G.clone(), krdVar2, hh5Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                wg5.I(jSONObject6, A, currentTime);
                                kh5.d(context4, i6, user, new vg5(jSONObject6), A, (byte[]) G.clone(), krdVar2, hh5Var);
                            }
                            break;
                        } catch (Exception e3) {
                            x51.c0(wg5.h("widget call", e3));
                            hh5Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                sn5.a((df) obj6, (f31) obj5, (TLObject) obj4, this.d, (Activity) obj3, (TLRPC.TL_inputGroupCallSlug) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj2;
                hc6 hc6Var2 = (hc6) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.I1;
                if (tL_error2 != null) {
                    boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error2.text);
                    ArrayList arrayList5 = launchActivity2.h0;
                    if (equalsIgnoreCase) {
                        b0 = x51.b0((e) w50.g(1, arrayList5));
                        i = 2131746960;
                    } else {
                        b0 = x51.b0((e) w50.g(1, arrayList5));
                        i = 2131746961;
                    }
                    ayb.v(null, i, b0, null);
                } else if (!launchActivity2.isFinishing()) {
                    if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                        wma wmaVar = launchActivity2.b1;
                        launchActivity2.b1 = null;
                        sgb.v(launchActivity2.S, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject5, new tc6(hc6Var2, c == true ? 1 : 0), new hd6(wmaVar, b2));
                        break;
                    } else {
                        if (tLObject5 instanceof TLRPC.PaymentForm) {
                            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject5;
                            kq7.w1(i3).q4(paymentForm.users, false);
                            pVar = new p(paymentForm, null, str6, launchActivity2.O().getLastFragment());
                        } else {
                            pVar = tLObject5 instanceof doc ? new p((doc) tLObject5) : null;
                        }
                        if (pVar != null) {
                            wma wmaVar2 = launchActivity2.b1;
                            if (wmaVar2 != null) {
                                launchActivity2.b1 = null;
                                pVar.d1 = new id6(wmaVar2, b2);
                            }
                            launchActivity2.u0(pVar);
                        }
                    }
                }
                try {
                    hc6Var2.run();
                    break;
                } catch (Exception e4) {
                    mk4.g(e4, true);
                    return;
                }
            case 10:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                TLObject tLObject6 = (TLObject) obj4;
                f31 f31Var = (f31) obj5;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                kq7 kq7Var = (kq7) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.I1;
                if (tLObject6 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject6;
                    kq7Var.p4(user2, false, false);
                    if (zfe.D(user2)) {
                        if (f31Var != null) {
                            f31Var.b();
                        }
                        launchActivity3.n0(i3, user2.id, null);
                        break;
                    } else {
                        launchActivity3.Y(i3, user2, str8, f31Var);
                        break;
                    }
                } else {
                    if (f31Var != null) {
                        f31Var.b();
                    }
                    StringBuilder sb = new StringBuilder("cant import contact token, err=");
                    sb.append(tL_error3 == null ? null : tL_error3.text);
                    mk4.d(sb.toString());
                    e R = LaunchActivity.R();
                    if (R != null) {
                        ayb.v(null, 2131747703, x51.b0(R), null);
                        break;
                    }
                }
                break;
            case 11:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                zp3 zp3Var = (zp3) obj5;
                e eVar = (e) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                String str10 = (String) obj3;
                String str11 = LaunchActivity.I1;
                if (((TLObject) obj4) instanceof TLRPC.TL_boolTrue) {
                    q57.e0(i3).I0(false, true, new j75((Object) launchActivity4, (Object) zp3Var, (Object) eVar, (Object) user3, (Object) str10, (byte) 12));
                    break;
                }
                break;
            case 12:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj5;
                TLObject tLObject7 = (TLObject) obj4;
                df dfVar2 = (df) obj2;
                hc6 hc6Var3 = (hc6) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.I1;
                ArrayList arrayList6 = launchActivity5.h0;
                if (!launchActivity5.isFinishing()) {
                    if (tL_error4 != null) {
                        hc6Var = hc6Var3;
                        launchActivity = launchActivity5;
                        if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.T() != null) {
                            sw2.v(null, 2131748794, x51.b0(LaunchActivity.T()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M02 = qo6.M0(R.string.AppName, null);
                        df dfVar3 = alertDialog$Builder.a;
                        dfVar3.V = M02;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                        launchActivity.G0(alertDialog$Builder);
                    } else if (launchActivity5.s0 != null) {
                        TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject7;
                        TLRPC.Chat chat = chatInvite.chat;
                        if (chat != null) {
                            if (yg2.l0(chat)) {
                                TLRPC.Chat chat2 = chatInvite.chat;
                                if (!chat2.kicked) {
                                    if (!yg2.t0(chat2)) {
                                        if (!(chatInvite instanceof TLRPC.TL_chatInvitePeek)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            kq7.w1(i3).h4(chatInvite.chat, false);
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(chatInvite.chat);
                            at7.b0(i3).r1(null, arrayList7, false, true);
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatInvite.chat.id);
                            if (arrayList6.isEmpty() || kq7.w1(i3).C(bundle, (e) w50.g(1, arrayList6), null, null)) {
                                boolean[] zArr2 = new boolean[1];
                                dfVar2.setOnCancelListener(new wq1(zArr2, c2 == true ? 1 : 0));
                                if (!chatInvite.chat.forum) {
                                    kq7.w1(i3).s0(-chatInvite.chat.id, 0, new se6(launchActivity5, hc6Var3, zArr2, bundle, chatInvite));
                                    break;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", chatInvite.chat.id);
                                    launchActivity5.u0(u3e.O0(launchActivity5, bundle2));
                                }
                            }
                            hc6Var = hc6Var3;
                        }
                        hc6Var = hc6Var3;
                        i9c i9cVar = chatInvite.subscription_pricing;
                        if (i9cVar == null || chatInvite.can_refulfill_subscription) {
                            e eVar2 = (e) w50.g(1, arrayList6);
                            eVar2.showDialog(new d96(launchActivity5, chatInvite, str12, eVar2, eVar2 instanceof rx1 ? ((rx1) eVar2).Na : null));
                        } else {
                            long j = i9cVar.amount;
                            kq7.w1(i3).h4(chatInvite.chat, false);
                            sgb.v(launchActivity5.S, false).i0(str12, chatInvite, new y00((Object) launchActivity5, j, (byte) 3));
                        }
                    } else {
                        hc6Var = hc6Var3;
                        launchActivity = launchActivity5;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity);
                        String M022 = qo6.M0(R.string.AppName, null);
                        df dfVar32 = alertDialog$Builder2.a;
                        dfVar32.V = M022;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                            dfVar32.X = qo6.M0(2131750605, null);
                        } else if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED")) {
                            dfVar32.V = qo6.M0(2131750798, null);
                            dfVar32.X = qo6.M0(2131748794, null);
                        } else {
                            dfVar32.X = qo6.M0(2131748717, null);
                        }
                        alertDialog$Builder2.j(qo6.M0(2131747396, null), null);
                        launchActivity.G0(alertDialog$Builder2);
                    }
                    try {
                        hc6Var.run();
                        break;
                    } catch (Exception e5) {
                        mk4.g(e5, true);
                        return;
                    }
                }
                break;
            case 13:
                hu6 hu6Var = (hu6) obj6;
                String str14 = (String) obj3;
                yk0 yk0Var = (yk0) obj5;
                List list = (List) obj4;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                xu6 xu6Var = hu6Var.w;
                StringBuilder p = g19.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(vk0.i(yk0Var.a));
                mk4.b(p.toString());
                int i7 = yk0Var.a;
                if (i7 != 0) {
                    hu6Var.e = "BILLING_".concat(vk0.i(i7));
                    new x51(xu6Var.d0, null).H(R.raw.error, qo6.a0(null, null, 2131743327, vk0.i(yk0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    w59 w59Var = (w59) list.get(0);
                    t59 a = w59Var.a();
                    TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = new TLRPC.TL_inputStorePaymentAuthCode();
                    tL_inputStorePaymentAuthCode.currency = a.c;
                    tL_inputStorePaymentAuthCode.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_inputStorePaymentAuthCode.currency)) * (a.b / 1000000.0d));
                    tL_inputStorePaymentAuthCode.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    tL_inputStorePaymentAuthCode.phone_number = str16;
                    int i8 = this.d;
                    tL_inputStorePaymentAuthCode.premium_days = i8;
                    StringBuilder p2 = g19.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(tL_inputStorePaymentAuthCode.currency);
                    p2.append(" amount=");
                    p2.append(tL_inputStorePaymentAuthCode.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    mk4.b(p2.toString());
                    tcd tcdVar = new tcd();
                    tcdVar.purpose = tL_inputStorePaymentAuthCode;
                    i2 = ((e) xu6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tcdVar, new sb1(hu6Var, a, i8, w59Var, tL_inputStorePaymentAuthCode, str14, tcdVar, (byte) 3), 10);
                    break;
                } else {
                    hu6Var.e = "PRODUCT_NOT_FOUND";
                    new x51(xu6Var.d0, null).H(R.raw.error, qo6.a0(null, null, 2131743327, "PRODUCT_NOT_FOUND"));
                    break;
                }
                break;
            case 14:
                ArrayList arrayList8 = (ArrayList) obj5;
                fv6 fv6Var = (fv6) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject8 = (TLObject) obj4;
                kq7 kq7Var2 = (kq7) obj;
                ue7 ue7Var = ((qe7) obj6).h;
                if (ue7Var.n0 != 0 && i3 == ue7Var.m0 && ue7Var.H != null && ue7Var.y != null) {
                    ue7Var.W(fv6Var, arrayList8, false);
                    if (tL_error5 == null) {
                        pic picVar = (pic) tLObject8;
                        kq7Var2.q4(picVar.users, false);
                        kq7Var2.j4(picVar.chats, false);
                        ue7Var.y.isEmpty();
                        if (!picVar.participants.isEmpty()) {
                            long e6 = mfe.h(ue7Var.f).e();
                            for (int i9 = 0; i9 < picVar.participants.size(); i9++) {
                                long F1 = vh7.F1(picVar.participants.get(i9).peer);
                                if (ue7Var.H.h(F1) < 0 && ((F1 != 0 || ue7Var.H.h(e6) < 0) && (ue7Var.o0 || (F1 != e6 && F1 != 0)))) {
                                    if (F1 < 0) {
                                        TLRPC.Chat O0 = kq7Var2.O0(Long.valueOf(-F1));
                                        if (O0 == null) {
                                            break;
                                        } else {
                                            ue7Var.y.add(O0);
                                        }
                                    } else {
                                        TLRPC.User b22 = kq7Var2.b2(Long.valueOf(F1));
                                        if (b22 == null) {
                                            break;
                                        } else {
                                            ue7Var.y.add(b22);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ue7Var.f();
                    ue7Var.Z.a(!ue7Var.y.isEmpty());
                }
                ue7Var.n0 = 0;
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
                    y66 K = y66.K(profileActivity, view);
                    K.Z(profileActivity.a.c1(view, false));
                    K.w = false;
                    K.b(R.drawable.msg_copy, qo6.M0(2131751690, null), new pf5((Object) profileActivity, (Object) str17, i3, (byte) 29), false);
                    K.l(R.drawable.msg_translate, qo6.M0(2131743405, null), new l69((Object) profileActivity, (Object) strArr, (Object) str18, (Object) str17, (byte) 0), zArr3[0]);
                    K.c0();
                    break;
                }
                break;
            case 16:
                StringBuilder sb2 = new StringBuilder();
                qz6.w(sb2, kq7.w1(i3).S2, "/", (String) obj3, "/c/");
                sb2.append(((TL_stars.TL_starGiftCollection) obj5).collection_id);
                String sb3 = sb2.toString();
                new za9((uya) obj6, (Context) obj4, sb3, sb3, (krd) obj2, (e) obj).show();
                break;
            case 17:
                wpa wpaVar = (wpa) obj6;
                TLObject tLObject9 = (TLObject) obj4;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj5;
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) obj2;
                ipa ipaVar = (ipa) obj;
                String str19 = (String) obj3;
                if (tLObject9 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                    tL_inputMediaUploadedPhoto.live_photo = true;
                    tL_inputMediaUploadedPhoto.file = inputFile;
                    tL_inputMediaUploadedPhoto.spoiler = tL_inputMediaUploadedDocument.spoiler;
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_inputMediaUploadedPhoto.video = tL_inputDocument;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject9).document;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    byte[] bArr = document.file_reference;
                    tL_inputDocument.file_reference = bArr;
                    if (bArr == null) {
                        tL_inputDocument.file_reference = new byte[0];
                    }
                    abd abdVar = (abd) ipaVar.c;
                    if (i3 >= 0 && i3 < abdVar.multi_media.size()) {
                        abdVar.multi_media.get(i3).media = tL_inputMediaUploadedPhoto;
                    }
                    ArrayList arrayList9 = ipaVar.A;
                    if (arrayList9 != null && i3 >= 0 && i3 < arrayList9.size()) {
                        ipaVar.A.set(i3, tL_inputMediaUploadedPhoto);
                    }
                    ipaVar.j = null;
                    ipaVar.i = null;
                    HashMap hashMap = ipaVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    wpaVar.z0(ipaVar, tL_inputMediaUploadedPhoto, null, str19);
                    break;
                } else {
                    ipaVar.c();
                    break;
                }
                break;
            case 18:
                TLObject tLObject10 = (TLObject) obj4;
                TLRPC.Document document2 = (TLRPC.Document) obj5;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                shd shdVar = (shd) obj;
                ((df) obj6).dismiss();
                if (tLObject10 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject10;
                    q57.e0(i3).N1(tL_messages_stickerSet, true);
                    if (!q57.e0(i3).E0(tL_messages_stickerSet.set.id, true)) {
                        q57.e0(i3).j2(null, tLObject10, 2, null, false, false);
                    }
                    an.i3(new jbb((Object) tLObject10, (Object) document2, (byte) 22), 250L);
                    break;
                } else if (tL_error6 != null) {
                    if (jl4.r(tL_error6.text)) {
                        jl4.n(i3).u(new Object[]{shdVar}, obj2);
                        break;
                    } else {
                        x51.e0(tL_error6);
                        break;
                    }
                }
                break;
            default:
                long[] jArr = (long[]) obj3;
                try {
                    ((float[][]) obj5)[i3] = jrb.c((hrb) obj4, jArr[i3] - 200, jArr[i3 + 1], ((long[][]) obj2)[i3], (jrb) obj6, (AtomicBoolean) obj);
                    break;
                } catch (Throwable th) {
                    mk4.e("Dictation: captions: can't hear the video", th);
                }
        }
    }

    public /* synthetic */ pv(df dfVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, shd shdVar) {
        this.a = (byte) 18;
        this.e = dfVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = shdVar;
    }

    public /* synthetic */ pv(hy0 hy0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, cy0 cy0Var, ey0 ey0Var) {
        this.a = (byte) 1;
        this.e = hy0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = cy0Var;
        this.n = ey0Var;
    }

    public /* synthetic */ pv(hu6 hu6Var, String str, yk0 yk0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = hu6Var;
        this.b = str;
        this.f = yk0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ pv(qe7 qe7Var, int i, ArrayList arrayList, fv6 fv6Var, TLRPC.TL_error tL_error, TLObject tLObject, kq7 kq7Var) {
        this.a = (byte) 14;
        this.e = qe7Var;
        this.d = i;
        this.f = arrayList;
        this.b = fv6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = kq7Var;
    }

    public /* synthetic */ pv(a38 a38Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = a38Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ pv(uya uyaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, krd krdVar, e eVar) {
        this.a = (byte) 16;
        this.e = uyaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = krdVar;
        this.n = eVar;
    }

    public /* synthetic */ pv(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ pv(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ pv(TLObject tLObject, df dfVar, Context context, int i, zfd zfdVar, krd krdVar, ko5 ko5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = dfVar;
        this.f = context;
        this.d = i;
        this.b = zfdVar;
        this.h = krdVar;
        this.n = ko5Var;
    }

    public /* synthetic */ pv(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, dr1 dr1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = dr1Var;
    }

    public /* synthetic */ pv(c cVar, mue mueVar, kb5 kb5Var, ArrayList arrayList, ArrayList arrayList2, int i, eue eueVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = mueVar;
        this.c = kb5Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = eueVar;
    }

    public /* synthetic */ pv(LaunchActivity launchActivity, TLObject tLObject, int i, zp3 zp3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = zp3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public /* synthetic */ pv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, df dfVar, hc6 hc6Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = dfVar;
        this.n = hc6Var;
        this.b = str;
    }

    public /* synthetic */ pv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, hc6 hc6Var, int i, String str) {
        this.a = (byte) 9;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = hc6Var;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ pv(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
