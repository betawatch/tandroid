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
import org.telegram.tgnet.tl.TL_phone;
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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ pu(de deVar, u11 u11Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = deVar;
        this.f = u11Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    /* JADX WARN: Code restructure failed: missing block: B:169:0x0465, code lost:
    
        if (r11.chat.has_geo != false) goto L147;
     */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x056b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        c cVar;
        wm8 wm8Var;
        String h;
        JSONObject jSONObject;
        TL_wallet.tonConnectSession tonconnectsession;
        JSONObject put;
        d86 d86Var;
        LaunchActivity launchActivity;
        p pVar;
        m41 b0;
        int i;
        int i2;
        byte b = this.a;
        int i3 = this.d;
        char c = 1;
        char c2 = 1;
        byte b2 = 0;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.b;
        Object obj4 = this.c;
        Object obj5 = this.f;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                o oVar = (o) obj6;
                su suVar = (su) obj5;
                TLObject tLObject = (TLObject) obj4;
                String str = (String) obj3;
                nu nuVar = (nu) obj2;
                TLRPC.TL_messages_getWebPage tL_messages_getWebPage = (TLRPC.TL_messages_getWebPage) obj;
                if (oVar.H0 != 0 && i3 == oVar.J0) {
                    if (suVar != null) {
                        suVar.b();
                    }
                    oVar.H0 = 0;
                    oVar.Z(false);
                    if (oVar.W) {
                        if (tLObject instanceof TLRPC.TL_messages_webPage) {
                            TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                            oj7.s1(oVar.Y).k4(tL_messages_webPage.users, false);
                            oj7.s1(oVar.Y).d4(tL_messages_webPage.chats, false);
                            TLRPC.WebPage webPage = tL_messages_webPage.webpage;
                            if (webPage == null || !(webPage.cached_page instanceof TL_iv.TL_page)) {
                                if (!((Boolean) nuVar.run()).booleanValue()) {
                                    if (oj7.s1(oVar.Y).T2(tL_messages_getWebPage.url)) {
                                        oVar.d(1, tL_messages_getWebPage.url);
                                        break;
                                    } else {
                                        v11.u(oVar.M, tL_messages_getWebPage.url);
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
                            if (!((Boolean) nuVar.run()).booleanValue()) {
                                if (oj7.s1(oVar.Y).T2(tL_messages_getWebPage.url)) {
                                    oVar.d(1, tL_messages_getWebPage.url);
                                    break;
                                } else {
                                    v11.u(oVar.M, tL_messages_getWebPage.url);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                zw0 zw0Var = (zw0) obj6;
                String str2 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                uw0 uw0Var = (uw0) obj2;
                ww0 ww0Var = (ww0) obj;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("req_id", str2);
                    if (tLObject2 instanceof TLRPC.TL_dataJSON) {
                        jSONObject2.put("result", new JSONTokener(((TLRPC.TL_dataJSON) tLObject2).data).nextValue());
                    } else if (tL_error != null) {
                        jSONObject2.put("error", tL_error.text);
                    }
                    zw0.t(i3, uw0Var, ww0Var, "custom_method_invoked", jSONObject2);
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    zw0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj4;
                de deVar = (de) obj6;
                Context context = (Context) obj5;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) obj3;
                cyb cybVar = (cyb) obj2;
                ti5 ti5Var = (ti5) obj;
                if (tLObject3 instanceof TL_phone.exportedGroupCallInvite) {
                    deVar.dismiss();
                    wa1.n0(context, this.d, exportgroupcallinvite.call, ((TL_phone.exportedGroupCallInvite) tLObject3).link, cybVar, true, true);
                } else {
                    deVar.dismiss();
                }
                bm.f3(ti5Var);
                break;
            case 3:
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) obj6;
                TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                togglegroupcallsettings.call = inputGroupCall;
                togglegroupcallsettings.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(togglegroupcallsettings, new ia1(i4, inputGroupCall, (String[]) obj5, (FrameLayout) obj4, (id6) obj3, (vy0) obj2, (cyb) obj));
                break;
            case 4:
                c cVar2 = (c) obj6;
                kyc kycVar = (kyc) obj5;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                dyc dycVar = (dyc) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                wm8 Z5 = chatActivityEnterView.E3.Z5(kycVar, (pv2) obj4);
                if (Z5 == null) {
                    bm.E2(kycVar);
                    break;
                } else {
                    int I0 = chatActivityEnterView.I0(gyb.y8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        fyc fycVar = i5 < arrayList2.size() ? (fyc) arrayList2.get(i5) : null;
                        if (fycVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            f73 f73Var = zp3.J0;
                            Z5.d(new m7(context2, charSequence, null, I0, z), 44, new be((Object) dycVar, i5, (byte) 23));
                            cVar = cVar2;
                            wm8Var = Z5;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = fycVar.a;
                            boolean z2 = i5 == i3;
                            f73 f73Var2 = zp3.J0;
                            m7 m7Var = new m7(context3, charSequence2, str3, I0, z2);
                            Z5.d(m7Var, 54, null);
                            cVar = cVar2;
                            wm8Var = Z5;
                            m7Var.setOnClickListener(new dg((Object) cVar, (Object) fycVar, I0, (Object) wm8Var, (byte) 2));
                        }
                        i5++;
                        Z5 = wm8Var;
                        cVar2 = cVar;
                    }
                    wm8 wm8Var2 = Z5;
                    wm8Var2.J = new hp1(kycVar, (byte) 17);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    wm8Var2.F = iArr[1];
                    wm8Var2.H = bm.M(316.0f);
                    wm8Var2.m();
                    break;
                }
            case 5:
                TLObject tLObject4 = (TLObject) obj4;
                ArrayList arrayList3 = (ArrayList) obj5;
                AtomicInteger atomicInteger = (AtomicInteger) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                ip1 ip1Var = (ip1) obj;
                if (((TLRPC.TL_error) obj6) == null && (tLObject4 instanceof TLRPC.TL_channels_channelParticipants)) {
                    arrayList3.set(i3, (TLRPC.TL_channels_channelParticipants) tLObject4);
                }
                atomicInteger.getAndIncrement();
                if (atomicInteger.get() == arrayList4.size()) {
                    ip1Var.run();
                    break;
                }
                break;
            case 6:
                ib5 ib5Var = (ib5) obj6;
                eb5 eb5Var = (eb5) obj5;
                String str4 = (String) obj3;
                b95 b95Var = (b95) obj2;
                cnc cncVar = (cnc) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = eb5Var.d;
                    tonconnectsession = eb5Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj4);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(b95Var, tonconnectsession, eb5Var.h, eb5Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", eb5Var.i).put("disconnect", i3 < 0 && "disconnect".equals(eb5Var.e));
                } catch (Exception e2) {
                    h = ib5.h("encrypt response", e2);
                    jSONObject = null;
                }
                if (!oj7.s1(ib5Var.a).a4.edit().putString(ib5.k(tonconnectsession.id, eb5Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                h = null;
                bm.f3(new o25((Object) ib5Var, (Object) jSONObject, (Object) cncVar, (Object) h, (Object) eb5Var, (byte) 4));
                break;
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj6;
                Context context4 = (Context) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                JSONObject jSONObject4 = (JSONObject) obj3;
                cyb cybVar2 = (cyb) obj2;
                ub5 ub5Var = (ub5) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i6 = this.d;
                    org.telegram.ui.Wallet.c D = org.telegram.ui.Wallet.c.D(i6);
                    String y = D.y();
                    byte[] E = D.E();
                    if (y == null || E == null || D.b == null) {
                        m41.c0(ki6.M0(2131742416, null));
                        ub5Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                ib5.G(y, jSONObject5);
                                xb5.c(context4, i6, user, jSONObject5, y, (byte[]) E.clone(), cybVar2, ub5Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                ib5.I(jSONObject6, y, currentTime);
                                xb5.d(context4, i6, user, new hb5(jSONObject6), y, (byte[]) E.clone(), cybVar2, ub5Var);
                            }
                            break;
                        } catch (Exception e3) {
                            m41.c0(ib5.h("widget call", e3));
                            ub5Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                bi5.a((de) obj6, (u11) obj5, (TLObject) obj4, this.d, (Activity) obj3, (TLRPC.TL_inputGroupCallSlug) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLObject tLObject5 = (TLObject) obj4;
                u11 u11Var = (u11) obj5;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                oj7 oj7Var = (oj7) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.D1;
                if (tLObject5 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject5;
                    oj7Var.j4(user2, false, false);
                    if (wlc.D(user2)) {
                        if (u11Var != null) {
                            u11Var.b();
                        }
                        launchActivity2.m0(i3, user2.id, null);
                        break;
                    } else {
                        launchActivity2.X(i3, user2, str6, u11Var);
                        break;
                    }
                } else {
                    if (u11Var != null) {
                        u11Var.b();
                    }
                    StringBuilder sb = new StringBuilder("cant import contact token, err=");
                    sb.append(tL_error2 == null ? null : tL_error2.text);
                    cg4.d(sb.toString());
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        n4c.x(null, 2131747780, m41.b0(Q), null);
                        break;
                    }
                }
                break;
            case 10:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                om3 om3Var = (om3) obj5;
                e eVar = (e) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.D1;
                if (((TLObject) obj4) instanceof TLRPC.TL_boolTrue) {
                    sy6.d0(i3).H0(false, true, new o25((Object) launchActivity3, (Object) om3Var, (Object) eVar, (Object) user3, (Object) str8, (byte) 12));
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj5;
                TLObject tLObject6 = (TLObject) obj4;
                de deVar2 = (de) obj2;
                d86 d86Var2 = (d86) obj;
                String str10 = (String) obj3;
                String str11 = LaunchActivity.D1;
                ArrayList arrayList5 = launchActivity4.e0;
                if (!launchActivity4.isFinishing()) {
                    if (tL_error3 != null) {
                        d86Var = d86Var2;
                        launchActivity = launchActivity4;
                        if (tL_error3.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.S() != null) {
                            zu2.u(null, 2131748873, m41.b0(LaunchActivity.S()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M0 = ki6.M0(R.string.AppName, null);
                        de deVar3 = alertDialog$Builder.a;
                        deVar3.S = M0;
                        if (!tL_error3.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder.j(ki6.M0(2131747473, null), null);
                        launchActivity.F0(alertDialog$Builder);
                    } else if (launchActivity4.p0 != null) {
                        TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                        TLRPC.Chat chat = chatInvite.chat;
                        if (chat != null) {
                            if (bf2.l0(chat)) {
                                TLRPC.Chat chat2 = chatInvite.chat;
                                if (!chat2.kicked) {
                                    if (!bf2.t0(chat2)) {
                                        if (!(chatInvite instanceof TLRPC.TL_chatInvitePeek)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            oj7.s1(i3).b4(chatInvite.chat, false);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(chatInvite.chat);
                            cm7.a0(i3).q1(null, arrayList6, false, true);
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatInvite.chat.id);
                            if (arrayList5.isEmpty() || oj7.s1(i3).C(bundle, (e) o40.h(1, arrayList5), null, null)) {
                                boolean[] zArr2 = new boolean[1];
                                deVar2.setOnCancelListener(new jp1(zArr2, c == true ? 1 : 0));
                                if (!chatInvite.chat.forum) {
                                    oj7.s1(i3).r0(-chatInvite.chat.id, 0, new n86(launchActivity4, d86Var2, zArr2, bundle, chatInvite));
                                    break;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", chatInvite.chat.id);
                                    launchActivity4.t0(dac.H0(launchActivity4, bundle2));
                                }
                            }
                            d86Var = d86Var2;
                        }
                        d86Var = d86Var2;
                        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                        if (tL_starsSubscriptionPricing == null || chatInvite.can_refulfill_subscription) {
                            e eVar2 = (e) o40.h(1, arrayList5);
                            eVar2.showDialog(new y26(launchActivity4, chatInvite, str10, eVar2, eVar2 instanceof gw1 ? ((gw1) eVar2).Ga : null));
                        } else {
                            long j = tL_starsSubscriptionPricing.amount;
                            oj7.s1(i3).b4(chatInvite.chat, false);
                            g7b.v(launchActivity4.P, false).i0(str10, chatInvite, new tz((Object) launchActivity4, j, (byte) 3));
                        }
                    } else {
                        d86Var = d86Var2;
                        launchActivity = launchActivity4;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity);
                        String M02 = ki6.M0(R.string.AppName, null);
                        de deVar32 = alertDialog$Builder2.a;
                        deVar32.S = M02;
                        if (!tL_error3.text.startsWith("FLOOD_WAIT")) {
                            deVar32.U = ki6.M0(2131750641, null);
                        } else if (tL_error3.text.startsWith("INVITE_HASH_EXPIRED")) {
                            deVar32.S = ki6.M0(2131750834, null);
                            deVar32.U = ki6.M0(2131748873, null);
                        } else {
                            deVar32.U = ki6.M0(2131748796, null);
                        }
                        alertDialog$Builder2.j(ki6.M0(2131747473, null), null);
                        launchActivity.F0(alertDialog$Builder2);
                    }
                    try {
                        d86Var.run();
                        break;
                    } catch (Exception e4) {
                        cg4.g(e4, true);
                        return;
                    }
                }
                break;
            case 12:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj5;
                TLObject tLObject7 = (TLObject) obj4;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj2;
                d86 d86Var3 = (d86) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.D1;
                if (tL_error4 != null) {
                    boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error4.text);
                    ArrayList arrayList7 = launchActivity5.e0;
                    if (equalsIgnoreCase) {
                        b0 = m41.b0((e) o40.h(1, arrayList7));
                        i = 2131747037;
                    } else {
                        b0 = m41.b0((e) o40.h(1, arrayList7));
                        i = 2131747038;
                    }
                    n4c.x(null, i, b0, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject7 instanceof TLRPC.TL_payments_paymentFormStars) {
                        sda sdaVar = launchActivity5.Y0;
                        launchActivity5.Y0 = null;
                        g7b.v(launchActivity5.P, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject7, new m66(d86Var3, c2 == true ? 1 : 0), new u66(sdaVar, b2));
                        break;
                    } else {
                        if (tLObject7 instanceof TLRPC.PaymentForm) {
                            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject7;
                            oj7.s1(i3).k4(paymentForm.users, false);
                            pVar = new p(paymentForm, null, str12, launchActivity5.N().getLastFragment());
                        } else {
                            pVar = tLObject7 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject7) : null;
                        }
                        if (pVar != null) {
                            sda sdaVar2 = launchActivity5.Y0;
                            if (sdaVar2 != null) {
                                launchActivity5.Y0 = null;
                                pVar.a1 = new v66(sdaVar2, b2);
                            }
                            launchActivity5.t0(pVar);
                        }
                    }
                }
                try {
                    d86Var3.run();
                    break;
                } catch (Exception e5) {
                    cg4.g(e5, true);
                    return;
                }
            case 13:
                xn6 xn6Var = (xn6) obj6;
                String str14 = (String) obj3;
                qj0 qj0Var = (qj0) obj5;
                List list = (List) obj4;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                no6 no6Var = xn6Var.w;
                StringBuilder p = ft8.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(mj0.i(qj0Var.a));
                cg4.b(p.toString());
                int i7 = qj0Var.a;
                if (i7 != 0) {
                    xn6Var.e = "BILLING_".concat(mj0.i(i7));
                    new m41(no6Var.a0, null).H(R.raw.error, ki6.a0(null, null, 2131743436, mj0.i(qj0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    ux8 ux8Var = (ux8) list.get(0);
                    rx8 a = ux8Var.a();
                    TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = new TLRPC.TL_inputStorePaymentAuthCode();
                    tL_inputStorePaymentAuthCode.currency = a.c;
                    tL_inputStorePaymentAuthCode.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_inputStorePaymentAuthCode.currency)) * (a.b / 1000000.0d));
                    tL_inputStorePaymentAuthCode.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    tL_inputStorePaymentAuthCode.phone_number = str16;
                    int i8 = this.d;
                    tL_inputStorePaymentAuthCode.premium_days = i8;
                    StringBuilder p2 = ft8.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(tL_inputStorePaymentAuthCode.currency);
                    p2.append(" amount=");
                    p2.append(tL_inputStorePaymentAuthCode.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    cg4.b(p2.toString());
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentAuthCode;
                    i2 = ((e) no6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_payments_canPurchaseStore, new ia1(xn6Var, a, i8, ux8Var, tL_inputStorePaymentAuthCode, str14, tL_payments_canPurchaseStore, (byte) 3), 10);
                    break;
                } else {
                    xn6Var.e = "PRODUCT_NOT_FOUND";
                    new m41(no6Var.a0, null).H(R.raw.error, ki6.a0(null, null, 2131743436, "PRODUCT_NOT_FOUND"));
                    break;
                }
                break;
            case 14:
                ArrayList arrayList8 = (ArrayList) obj5;
                wo6 wo6Var = (wo6) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject8 = (TLObject) obj4;
                oj7 oj7Var2 = (oj7) obj;
                z77 z77Var = ((v77) obj6).h;
                if (z77Var.k0 != 0 && i3 == z77Var.j0 && z77Var.E != null && z77Var.y != null) {
                    z77Var.W(wo6Var, arrayList8, false);
                    if (tL_error5 == null) {
                        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject8;
                        oj7Var2.k4(tL_channels_channelParticipants.users, false);
                        oj7Var2.d4(tL_channels_channelParticipants.chats, false);
                        z77Var.y.isEmpty();
                        if (!tL_channels_channelParticipants.participants.isEmpty()) {
                            long e6 = ilc.h(z77Var.f).e();
                            for (int i9 = 0; i9 < tL_channels_channelParticipants.participants.size(); i9++) {
                                long C1 = db7.C1(tL_channels_channelParticipants.participants.get(i9).peer);
                                if (z77Var.E.h(C1) < 0 && ((C1 != 0 || z77Var.E.h(e6) < 0) && (z77Var.l0 || (C1 != e6 && C1 != 0)))) {
                                    if (C1 < 0) {
                                        TLRPC.Chat M03 = oj7Var2.M0(Long.valueOf(-C1));
                                        if (M03 == null) {
                                            break;
                                        } else {
                                            z77Var.y.add(M03);
                                        }
                                    } else {
                                        TLRPC.User X1 = oj7Var2.X1(Long.valueOf(C1));
                                        if (X1 == null) {
                                            break;
                                        } else {
                                            z77Var.y.add(X1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    z77Var.f();
                    z77Var.W.a(!z77Var.y.isEmpty());
                }
                z77Var.k0 = 0;
                break;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) obj6;
                View view = (View) obj5;
                String str17 = (String) obj3;
                boolean[] zArr3 = (boolean[]) obj4;
                String[] strArr = (String[]) obj2;
                String str18 = (String) obj;
                RectF rectF = ProfileActivity.s7;
                if (profileActivity.getParentActivity() != null) {
                    v06 K = v06.K(profileActivity, view);
                    K.Z(profileActivity.a.b1(view, false));
                    K.w = false;
                    K.b(R.drawable.msg_copy, ki6.M0(2131751726, null), new ly8(profileActivity, str17, i3, b2), false);
                    K.l(R.drawable.msg_translate, ki6.M0(2131743514, null), new iy8((Object) profileActivity, (Object) strArr, (Object) str18, (Object) str17, (byte) 1), zArr3[0]);
                    K.c0();
                    break;
                }
                break;
            case 16:
                StringBuilder sb2 = new StringBuilder();
                g37.u(sb2, oj7.s1(i3).P2, "/", (String) obj3, "/c/");
                sb2.append(((TL_stars.TL_starGiftCollection) obj5).collection_id);
                String sb3 = sb2.toString();
                new x29((opa) obj6, (Context) obj4, sb3, sb3, (cyb) obj2, (e) obj).show();
                break;
            case 17:
                tga tgaVar = (tga) obj6;
                TLObject tLObject9 = (TLObject) obj4;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj5;
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) obj2;
                fga fgaVar = (fga) obj;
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
                    TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) fgaVar.c;
                    if (i3 >= 0 && i3 < tL_messages_sendMultiMedia.multi_media.size()) {
                        tL_messages_sendMultiMedia.multi_media.get(i3).media = tL_inputMediaUploadedPhoto;
                    }
                    ArrayList arrayList9 = fgaVar.A;
                    if (arrayList9 != null && i3 >= 0 && i3 < arrayList9.size()) {
                        fgaVar.A.set(i3, tL_inputMediaUploadedPhoto);
                    }
                    fgaVar.j = null;
                    fgaVar.i = null;
                    HashMap hashMap = fgaVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    tgaVar.z0(fgaVar, tL_inputMediaUploadedPhoto, null, str19);
                    break;
                } else {
                    fgaVar.c();
                    break;
                }
                break;
            case 18:
                TLObject tLObject10 = (TLObject) obj4;
                TLRPC.Document document2 = (TLRPC.Document) obj5;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = (TLRPC.TL_stickers_addStickerToSet) obj;
                ((de) obj6).dismiss();
                if (tLObject10 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject10;
                    sy6.d0(i3).M1(tL_messages_stickerSet, true);
                    if (!sy6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                        sy6.d0(i3).i2(null, tLObject10, 2, null, false, false);
                    }
                    bm.g3(new veb((Object) tLObject10, (Object) document2, b2), 250L);
                    break;
                } else if (tL_error6 != null) {
                    if (yg4.r(tL_error6.text)) {
                        yg4.n(i3).u(new Object[]{tL_stickers_addStickerToSet}, obj2);
                        break;
                    } else {
                        m41.e0(tL_error6);
                        break;
                    }
                }
                break;
            default:
                long[] jArr = (long[]) obj3;
                try {
                    ((float[][]) obj5)[i3] = xhb.c((vhb) obj4, jArr[i3] - 200, jArr[i3 + 1], ((long[][]) obj2)[i3], (xhb) obj6, (AtomicBoolean) obj);
                    break;
                } catch (Throwable th) {
                    cg4.e("Dictation: captions: can't hear the video", th);
                }
        }
    }

    public /* synthetic */ pu(de deVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = deVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tL_stickers_addStickerToSet;
    }

    public /* synthetic */ pu(zw0 zw0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, uw0 uw0Var, ww0 ww0Var) {
        this.a = (byte) 1;
        this.e = zw0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = uw0Var;
        this.n = ww0Var;
    }

    public /* synthetic */ pu(xn6 xn6Var, String str, qj0 qj0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = xn6Var;
        this.b = str;
        this.f = qj0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ pu(v77 v77Var, int i, ArrayList arrayList, wo6 wo6Var, TLRPC.TL_error tL_error, TLObject tLObject, oj7 oj7Var) {
        this.a = (byte) 14;
        this.e = v77Var;
        this.d = i;
        this.f = arrayList;
        this.b = wo6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = oj7Var;
    }

    public /* synthetic */ pu(qv7 qv7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = qv7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ pu(opa opaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, cyb cybVar, e eVar) {
        this.a = (byte) 16;
        this.e = opaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = cybVar;
        this.n = eVar;
    }

    public /* synthetic */ pu(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ pu(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ pu(TLObject tLObject, de deVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, cyb cybVar, ti5 ti5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = deVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = cybVar;
        this.n = ti5Var;
    }

    public /* synthetic */ pu(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, ip1 ip1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = ip1Var;
    }

    public /* synthetic */ pu(c cVar, kyc kycVar, pv2 pv2Var, ArrayList arrayList, ArrayList arrayList2, int i, dyc dycVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = kycVar;
        this.c = pv2Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = dycVar;
    }

    public /* synthetic */ pu(LaunchActivity launchActivity, TLObject tLObject, int i, om3 om3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = om3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public /* synthetic */ pu(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, de deVar, d86 d86Var, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = deVar;
        this.n = d86Var;
        this.b = str;
    }

    public /* synthetic */ pu(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, d86 d86Var, int i, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = d86Var;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ pu(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
