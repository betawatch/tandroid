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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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

    public /* synthetic */ pv(df dfVar, e31 e31Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = dfVar;
        this.f = e31Var;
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
        ut8 ut8Var;
        String h;
        JSONObject jSONObject;
        TL_wallet.tonConnectSession tonconnectsession;
        JSONObject put;
        p pVar;
        w51 b0;
        int i;
        fc6 fc6Var;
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
                i7d i7dVar = (i7d) obj;
                if (oVar.K0 != 0 && i3 == oVar.M0) {
                    if (svVar != null) {
                        svVar.b();
                    }
                    oVar.K0 = 0;
                    oVar.Z(false);
                    if (oVar.Z) {
                        if (tLObject instanceof lmc) {
                            lmc lmcVar = (lmc) tLObject;
                            wp7.w1(oVar.b0).q4(lmcVar.users, false);
                            wp7.w1(oVar.b0).j4(lmcVar.chats, false);
                            TLRPC.WebPage webPage = lmcVar.webpage;
                            if (webPage == null || !(webPage.cached_page instanceof TL_iv.TL_page)) {
                                if (!((Boolean) nvVar.run()).booleanValue()) {
                                    if (wp7.w1(oVar.b0).X2(i7dVar.url)) {
                                        oVar.d(1, i7dVar.url);
                                        break;
                                    } else {
                                        f31.u(oVar.P, i7dVar.url);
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
                                if (wp7.w1(oVar.b0).X2(i7dVar.url)) {
                                    oVar.d(1, i7dVar.url);
                                    break;
                                } else {
                                    f31.u(oVar.P, i7dVar.url);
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
                    if (tLObject2 instanceof e1c) {
                        jSONObject2.put("result", new JSONTokener(((e1c) tLObject2).data).nextValue());
                    } else if (tL_error != null) {
                        jSONObject2.put("error", tL_error.text);
                    }
                    hy0.t(i3, cy0Var, ey0Var, "custom_method_invoked", jSONObject2);
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    hy0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj4;
                df dfVar = (df) obj6;
                Context context = (Context) obj5;
                ped pedVar = (ped) obj3;
                bqd bqdVar = (bqd) obj2;
                io5 io5Var = (io5) obj;
                if (tLObject3 instanceof xnc) {
                    dfVar.dismiss();
                    fc1.u0(context, this.d, pedVar.call, ((xnc) tLObject3).link, bqdVar, true, true);
                } else {
                    dfVar.dismiss();
                }
                an.h3(io5Var);
                break;
            case 3:
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) obj6;
                qfd qfdVar = new qfd();
                qfdVar.call = inputGroupCall;
                qfdVar.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(qfdVar, new rb1(i4, inputGroupCall, (String[]) obj5, (FrameLayout) obj4, (nj6) obj3, (d01) obj2, (bqd) obj));
                break;
            case 4:
                c cVar2 = (c) obj6;
                yse yseVar = (yse) obj5;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                qse qseVar = (qse) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                ut8 h6 = chatActivityEnterView.H3.h6(yseVar, (jb5) obj4);
                if (h6 == null) {
                    an.F2(yseVar);
                    break;
                } else {
                    int M0 = chatActivityEnterView.M0(fqd.y8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        tse tseVar = i5 < arrayList2.size() ? (tse) arrayList2.get(i5) : null;
                        if (tseVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            c93 c93Var = mt3.M0;
                            h6.e(new m7(context2, charSequence, null, M0, z), 44, new bf((Object) qseVar, i5, (byte) 23));
                            cVar = cVar2;
                            ut8Var = h6;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = tseVar.a;
                            boolean z2 = i5 == i3;
                            c93 c93Var2 = mt3.M0;
                            m7 m7Var = new m7(context3, charSequence2, str3, M0, z2);
                            h6.e(m7Var, 54, null);
                            cVar = cVar2;
                            ut8Var = h6;
                            m7Var.setOnClickListener(new dh((Object) cVar, (Object) tseVar, M0, (Object) ut8Var, (byte) 2));
                        }
                        i5++;
                        h6 = ut8Var;
                        cVar2 = cVar;
                    }
                    ut8 ut8Var2 = h6;
                    ut8Var2.M = new sq1(yseVar, (byte) 18);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    ut8Var2.I = iArr[1];
                    ut8Var2.K = an.M(316.0f);
                    ut8Var2.o();
                    break;
                }
            case 5:
                TLObject tLObject4 = (TLObject) obj4;
                ArrayList arrayList3 = (ArrayList) obj5;
                AtomicInteger atomicInteger = (AtomicInteger) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                cr1 cr1Var = (cr1) obj;
                if (((TLRPC.TL_error) obj6) == null && (tLObject4 instanceof hhc)) {
                    arrayList3.set(i3, (hhc) tLObject4);
                }
                atomicInteger.getAndIncrement();
                if (atomicInteger.get() == arrayList4.size()) {
                    cr1Var.run();
                    break;
                }
                break;
            case 6:
                ug5 ug5Var = (ug5) obj6;
                rg5 rg5Var = (rg5) obj5;
                String str4 = (String) obj3;
                qe5 qe5Var = (qe5) obj2;
                ege egeVar = (ege) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = rg5Var.d;
                    tonconnectsession = rg5Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj4);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(qe5Var, tonconnectsession, rg5Var.h, rg5Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", rg5Var.i).put("disconnect", i3 < 0 && "disconnect".equals(rg5Var.e));
                } catch (Exception e2) {
                    h = ug5.h("encrypt response", e2);
                    jSONObject = null;
                }
                if (!wp7.w1(ug5Var.a).d4.edit().putString(ug5.k(tonconnectsession.id, rg5Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                h = null;
                an.h3(new i75((Object) ug5Var, (Object) jSONObject, (Object) egeVar, (Object) h, (Object) rg5Var, (byte) 4));
                break;
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj6;
                Context context4 = (Context) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                JSONObject jSONObject4 = (JSONObject) obj3;
                bqd bqdVar2 = (bqd) obj2;
                fh5 fh5Var = (fh5) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i6 = this.d;
                    org.telegram.ui.Wallet.c F = org.telegram.ui.Wallet.c.F(i6);
                    String A = F.A();
                    byte[] G = F.G();
                    if (A == null || G == null || F.b == null) {
                        w51.c0(oo6.M0(2131742305, null));
                        fh5Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                ug5.G(A, jSONObject5);
                                ih5.c(context4, i6, user, jSONObject5, A, (byte[]) G.clone(), bqdVar2, fh5Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                ug5.I(jSONObject6, A, currentTime);
                                ih5.d(context4, i6, user, new tg5(jSONObject6), A, (byte[]) G.clone(), bqdVar2, fh5Var);
                            }
                            break;
                        } catch (Exception e3) {
                            w51.c0(ug5.h("widget call", e3));
                            fh5Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                qn5.a((df) obj6, (e31) obj5, (TLObject) obj4, this.d, (Activity) obj3, (TLRPC.TL_inputGroupCallSlug) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj2;
                fc6 fc6Var2 = (fc6) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.I1;
                if (tL_error2 != null) {
                    boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error2.text);
                    ArrayList arrayList5 = launchActivity2.h0;
                    if (equalsIgnoreCase) {
                        b0 = w51.b0((e) w50.g(1, arrayList5));
                        i = 2131746960;
                    } else {
                        b0 = w51.b0((e) w50.g(1, arrayList5));
                        i = 2131746961;
                    }
                    uwb.v(null, i, b0, null);
                } else if (!launchActivity2.isFinishing()) {
                    if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                        wla wlaVar = launchActivity2.b1;
                        launchActivity2.b1 = null;
                        tfb.v(launchActivity2.S, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject5, new rc6(fc6Var2, c == true ? 1 : 0), new fd6(wlaVar, b2));
                        break;
                    } else {
                        if (tLObject5 instanceof TLRPC.PaymentForm) {
                            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject5;
                            wp7.w1(i3).q4(paymentForm.users, false);
                            pVar = new p(paymentForm, null, str6, launchActivity2.O().getLastFragment());
                        } else {
                            pVar = tLObject5 instanceof vmc ? new p((vmc) tLObject5) : null;
                        }
                        if (pVar != null) {
                            wla wlaVar2 = launchActivity2.b1;
                            if (wlaVar2 != null) {
                                launchActivity2.b1 = null;
                                pVar.d1 = new gd6(wlaVar2, b2);
                            }
                            launchActivity2.u0(pVar);
                        }
                    }
                }
                try {
                    fc6Var2.run();
                    break;
                } catch (Exception e4) {
                    lk4.g(e4, true);
                    return;
                }
            case 10:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                TLObject tLObject6 = (TLObject) obj4;
                e31 e31Var = (e31) obj5;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                wp7 wp7Var = (wp7) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.I1;
                if (tLObject6 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject6;
                    wp7Var.p4(user2, false, false);
                    if (nee.D(user2)) {
                        if (e31Var != null) {
                            e31Var.b();
                        }
                        launchActivity3.n0(i3, user2.id, null);
                        break;
                    } else {
                        launchActivity3.Y(i3, user2, str8, e31Var);
                        break;
                    }
                } else {
                    if (e31Var != null) {
                        e31Var.b();
                    }
                    StringBuilder sb = new StringBuilder("cant import contact token, err=");
                    sb.append(tL_error3 == null ? null : tL_error3.text);
                    lk4.d(sb.toString());
                    e R = LaunchActivity.R();
                    if (R != null) {
                        uwb.v(null, 2131747703, w51.b0(R), null);
                        break;
                    }
                }
                break;
            case 11:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                yp3 yp3Var = (yp3) obj5;
                e eVar = (e) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                String str10 = (String) obj3;
                String str11 = LaunchActivity.I1;
                if (((TLObject) obj4) instanceof TLRPC.TL_boolTrue) {
                    c57.e0(i3).I0(false, true, new i75((Object) launchActivity4, (Object) yp3Var, (Object) eVar, (Object) user3, (Object) str10, (byte) 12));
                    break;
                }
                break;
            case 12:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj5;
                TLObject tLObject7 = (TLObject) obj4;
                df dfVar2 = (df) obj2;
                fc6 fc6Var3 = (fc6) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.I1;
                ArrayList arrayList6 = launchActivity5.h0;
                if (!launchActivity5.isFinishing()) {
                    if (tL_error4 != null) {
                        fc6Var = fc6Var3;
                        launchActivity = launchActivity5;
                        if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.T() != null) {
                            rw2.v(null, 2131748794, w51.b0(LaunchActivity.T()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M02 = oo6.M0(R.string.AppName, null);
                        df dfVar3 = alertDialog$Builder.a;
                        dfVar3.V = M02;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                        launchActivity.G0(alertDialog$Builder);
                    } else if (launchActivity5.s0 != null) {
                        TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject7;
                        TLRPC.Chat chat = chatInvite.chat;
                        if (chat != null) {
                            if (xg2.l0(chat)) {
                                TLRPC.Chat chat2 = chatInvite.chat;
                                if (!chat2.kicked) {
                                    if (!xg2.t0(chat2)) {
                                        if (!(chatInvite instanceof TLRPC.TL_chatInvitePeek)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            wp7.w1(i3).h4(chatInvite.chat, false);
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(chatInvite.chat);
                            ms7.b0(i3).r1(null, arrayList7, false, true);
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatInvite.chat.id);
                            if (arrayList6.isEmpty() || wp7.w1(i3).C(bundle, (e) w50.g(1, arrayList6), null, null)) {
                                boolean[] zArr2 = new boolean[1];
                                dfVar2.setOnCancelListener(new vq1(zArr2, c2 == true ? 1 : 0));
                                if (!chatInvite.chat.forum) {
                                    wp7.w1(i3).s0(-chatInvite.chat.id, 0, new qe6(launchActivity5, fc6Var3, zArr2, bundle, chatInvite));
                                    break;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", chatInvite.chat.id);
                                    launchActivity5.u0(h2e.O0(launchActivity5, bundle2));
                                }
                            }
                            fc6Var = fc6Var3;
                        }
                        fc6Var = fc6Var3;
                        a8c a8cVar = chatInvite.subscription_pricing;
                        if (a8cVar == null || chatInvite.can_refulfill_subscription) {
                            e eVar2 = (e) w50.g(1, arrayList6);
                            eVar2.showDialog(new b96(launchActivity5, chatInvite, str12, eVar2, eVar2 instanceof qx1 ? ((qx1) eVar2).Na : null));
                        } else {
                            long j = a8cVar.amount;
                            wp7.w1(i3).h4(chatInvite.chat, false);
                            tfb.v(launchActivity5.S, false).i0(str12, chatInvite, new y00((Object) launchActivity5, j, (byte) 3));
                        }
                    } else {
                        fc6Var = fc6Var3;
                        launchActivity = launchActivity5;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity);
                        String M022 = oo6.M0(R.string.AppName, null);
                        df dfVar32 = alertDialog$Builder2.a;
                        dfVar32.V = M022;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                            dfVar32.X = oo6.M0(2131750605, null);
                        } else if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED")) {
                            dfVar32.V = oo6.M0(2131750798, null);
                            dfVar32.X = oo6.M0(2131748794, null);
                        } else {
                            dfVar32.X = oo6.M0(2131748717, null);
                        }
                        alertDialog$Builder2.j(oo6.M0(2131747396, null), null);
                        launchActivity.G0(alertDialog$Builder2);
                    }
                    try {
                        fc6Var.run();
                        break;
                    } catch (Exception e5) {
                        lk4.g(e5, true);
                        return;
                    }
                }
                break;
            case 13:
                fu6 fu6Var = (fu6) obj6;
                String str14 = (String) obj3;
                yk0 yk0Var = (yk0) obj5;
                List list = (List) obj4;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                vu6 vu6Var = fu6Var.w;
                StringBuilder p = g09.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(vk0.i(yk0Var.a));
                lk4.b(p.toString());
                int i7 = yk0Var.a;
                if (i7 != 0) {
                    fu6Var.e = "BILLING_".concat(vk0.i(i7));
                    new w51(vu6Var.d0, null).H(R.raw.error, oo6.a0(null, null, 2131743327, vk0.i(yk0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    x49 x49Var = (x49) list.get(0);
                    u49 a = x49Var.a();
                    TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = new TLRPC.TL_inputStorePaymentAuthCode();
                    tL_inputStorePaymentAuthCode.currency = a.c;
                    tL_inputStorePaymentAuthCode.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_inputStorePaymentAuthCode.currency)) * (a.b / 1000000.0d));
                    tL_inputStorePaymentAuthCode.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    tL_inputStorePaymentAuthCode.phone_number = str16;
                    int i8 = this.d;
                    tL_inputStorePaymentAuthCode.premium_days = i8;
                    StringBuilder p2 = g09.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(tL_inputStorePaymentAuthCode.currency);
                    p2.append(" amount=");
                    p2.append(tL_inputStorePaymentAuthCode.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    lk4.b(p2.toString());
                    jbd jbdVar = new jbd();
                    jbdVar.purpose = tL_inputStorePaymentAuthCode;
                    i2 = ((e) vu6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(jbdVar, new rb1(fu6Var, a, i8, x49Var, tL_inputStorePaymentAuthCode, str14, jbdVar, (byte) 3), 10);
                    break;
                } else {
                    fu6Var.e = "PRODUCT_NOT_FOUND";
                    new w51(vu6Var.d0, null).H(R.raw.error, oo6.a0(null, null, 2131743327, "PRODUCT_NOT_FOUND"));
                    break;
                }
                break;
            case 14:
                ArrayList arrayList8 = (ArrayList) obj5;
                dv6 dv6Var = (dv6) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject8 = (TLObject) obj4;
                wp7 wp7Var2 = (wp7) obj;
                ge7 ge7Var = ((ce7) obj6).h;
                if (ge7Var.n0 != 0 && i3 == ge7Var.m0 && ge7Var.H != null && ge7Var.y != null) {
                    ge7Var.W(dv6Var, arrayList8, false);
                    if (tL_error5 == null) {
                        hhc hhcVar = (hhc) tLObject8;
                        wp7Var2.q4(hhcVar.users, false);
                        wp7Var2.j4(hhcVar.chats, false);
                        ge7Var.y.isEmpty();
                        if (!hhcVar.participants.isEmpty()) {
                            long e6 = aee.h(ge7Var.f).e();
                            for (int i9 = 0; i9 < hhcVar.participants.size(); i9++) {
                                long F1 = hh7.F1(hhcVar.participants.get(i9).peer);
                                if (ge7Var.H.h(F1) < 0 && ((F1 != 0 || ge7Var.H.h(e6) < 0) && (ge7Var.o0 || (F1 != e6 && F1 != 0)))) {
                                    if (F1 < 0) {
                                        TLRPC.Chat O0 = wp7Var2.O0(Long.valueOf(-F1));
                                        if (O0 == null) {
                                            break;
                                        } else {
                                            ge7Var.y.add(O0);
                                        }
                                    } else {
                                        TLRPC.User b22 = wp7Var2.b2(Long.valueOf(F1));
                                        if (b22 == null) {
                                            break;
                                        } else {
                                            ge7Var.y.add(b22);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ge7Var.f();
                    ge7Var.Z.a(!ge7Var.y.isEmpty());
                }
                ge7Var.n0 = 0;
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
                    w66 K = w66.K(profileActivity, view);
                    K.Z(profileActivity.a.c1(view, false));
                    K.w = false;
                    K.b(R.drawable.msg_copy, oo6.M0(2131751690, null), new nf5((Object) profileActivity, (Object) str17, i3, (byte) 29), false);
                    K.l(R.drawable.msg_translate, oo6.M0(2131743405, null), new m59((Object) profileActivity, (Object) strArr, (Object) str18, (Object) str17, (byte) 0), zArr3[0]);
                    K.c0();
                    break;
                }
                break;
            case 16:
                StringBuilder sb2 = new StringBuilder();
                cz6.w(sb2, wp7.w1(i3).S2, "/", (String) obj3, "/c/");
                sb2.append(((TL_stars.TL_starGiftCollection) obj5).collection_id);
                String sb3 = sb2.toString();
                new aa9((vxa) obj6, (Context) obj4, sb3, sb3, (bqd) obj2, (e) obj).show();
                break;
            case 17:
                xoa xoaVar = (xoa) obj6;
                TLObject tLObject9 = (TLObject) obj4;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj5;
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) obj2;
                joa joaVar = (joa) obj;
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
                    q9d q9dVar = (q9d) joaVar.c;
                    if (i3 >= 0 && i3 < q9dVar.multi_media.size()) {
                        q9dVar.multi_media.get(i3).media = tL_inputMediaUploadedPhoto;
                    }
                    ArrayList arrayList9 = joaVar.A;
                    if (arrayList9 != null && i3 >= 0 && i3 < arrayList9.size()) {
                        joaVar.A.set(i3, tL_inputMediaUploadedPhoto);
                    }
                    joaVar.j = null;
                    joaVar.i = null;
                    HashMap hashMap = joaVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    xoaVar.z0(joaVar, tL_inputMediaUploadedPhoto, null, str19);
                    break;
                } else {
                    joaVar.c();
                    break;
                }
                break;
            case 18:
                TLObject tLObject10 = (TLObject) obj4;
                TLRPC.Document document2 = (TLRPC.Document) obj5;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                igd igdVar = (igd) obj;
                ((df) obj6).dismiss();
                if (tLObject10 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject10;
                    c57.e0(i3).N1(tL_messages_stickerSet, true);
                    if (!c57.e0(i3).E0(tL_messages_stickerSet.set.id, true)) {
                        c57.e0(i3).j2(null, tLObject10, 2, null, false, false);
                    }
                    an.i3(new uab((Object) tLObject10, (Object) document2, (byte) 19), 250L);
                    break;
                } else if (tL_error6 != null) {
                    if (il4.r(tL_error6.text)) {
                        il4.n(i3).u(new Object[]{igdVar}, obj2);
                        break;
                    } else {
                        w51.e0(tL_error6);
                        break;
                    }
                }
                break;
            default:
                long[] jArr = (long[]) obj3;
                try {
                    ((float[][]) obj5)[i3] = kqb.c((iqb) obj4, jArr[i3] - 200, jArr[i3 + 1], ((long[][]) obj2)[i3], (kqb) obj6, (AtomicBoolean) obj);
                    break;
                } catch (Throwable th) {
                    lk4.e("Dictation: captions: can't hear the video", th);
                }
        }
    }

    public /* synthetic */ pv(df dfVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, igd igdVar) {
        this.a = (byte) 18;
        this.e = dfVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = igdVar;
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

    public /* synthetic */ pv(fu6 fu6Var, String str, yk0 yk0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = fu6Var;
        this.b = str;
        this.f = yk0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ pv(ce7 ce7Var, int i, ArrayList arrayList, dv6 dv6Var, TLRPC.TL_error tL_error, TLObject tLObject, wp7 wp7Var) {
        this.a = (byte) 14;
        this.e = ce7Var;
        this.d = i;
        this.f = arrayList;
        this.b = dv6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = wp7Var;
    }

    public /* synthetic */ pv(m28 m28Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = m28Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ pv(vxa vxaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, bqd bqdVar, e eVar) {
        this.a = (byte) 16;
        this.e = vxaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = bqdVar;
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

    public /* synthetic */ pv(TLObject tLObject, df dfVar, Context context, int i, ped pedVar, bqd bqdVar, io5 io5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = dfVar;
        this.f = context;
        this.d = i;
        this.b = pedVar;
        this.h = bqdVar;
        this.n = io5Var;
    }

    public /* synthetic */ pv(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, cr1 cr1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = cr1Var;
    }

    public /* synthetic */ pv(c cVar, yse yseVar, jb5 jb5Var, ArrayList arrayList, ArrayList arrayList2, int i, qse qseVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = yseVar;
        this.c = jb5Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = qseVar;
    }

    public /* synthetic */ pv(LaunchActivity launchActivity, TLObject tLObject, int i, yp3 yp3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = yp3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public /* synthetic */ pv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, df dfVar, fc6 fc6Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = dfVar;
        this.n = fc6Var;
        this.b = str;
    }

    public /* synthetic */ pv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, fc6 fc6Var, int i, String str) {
        this.a = (byte) 9;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = fc6Var;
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
