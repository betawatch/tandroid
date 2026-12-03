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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class du implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ du(pd pdVar, j11 j11Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = pdVar;
        this.f = j11Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x038f, code lost:
    
        if (r12.chat.has_geo != false) goto L112;
     */
    /* JADX WARN: Removed duplicated region for block: B:159:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0495  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        c cVar;
        dj8 dj8Var;
        String h;
        JSONObject jSONObject;
        TL_wallet.tonConnectSession tonconnectsession;
        JSONObject put;
        p pVar;
        b41 b0;
        int i;
        nk5 nk5Var;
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
        Object obj4 = this.f;
        Object obj5 = this.c;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                o oVar = (o) obj6;
                hu huVar = (hu) obj4;
                TLObject tLObject = (TLObject) obj5;
                String str = (String) obj3;
                bu buVar = (bu) obj2;
                TLRPC.TL_messages_getWebPage tL_messages_getWebPage = (TLRPC.TL_messages_getWebPage) obj;
                if (oVar.H0 != 0 && i3 == oVar.J0) {
                    if (huVar != null) {
                        huVar.b();
                    }
                    oVar.H0 = 0;
                    oVar.Z(false);
                    if (oVar.W) {
                        if (tLObject instanceof TLRPC.TL_messages_webPage) {
                            TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                            yg7.s1(oVar.Y).i4(tL_messages_webPage.users, false);
                            yg7.s1(oVar.Y).b4(tL_messages_webPage.chats, false);
                            TLRPC.WebPage webPage = tL_messages_webPage.webpage;
                            if (webPage == null || !(webPage.cached_page instanceof TL_iv.TL_page)) {
                                if (!((Boolean) buVar.run()).booleanValue()) {
                                    if (yg7.s1(oVar.Y).S2(tL_messages_getWebPage.url)) {
                                        oVar.d(1, tL_messages_getWebPage.url);
                                        break;
                                    } else {
                                        k11.u(oVar.M, tL_messages_getWebPage.url);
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
                            if (!((Boolean) buVar.run()).booleanValue()) {
                                if (yg7.s1(oVar.Y).S2(tL_messages_getWebPage.url)) {
                                    oVar.d(1, tL_messages_getWebPage.url);
                                    break;
                                } else {
                                    k11.u(oVar.M, tL_messages_getWebPage.url);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                ow0 ow0Var = (ow0) obj6;
                String str2 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                kw0 kw0Var = (kw0) obj2;
                mw0 mw0Var = (mw0) obj;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("req_id", str2);
                    if (tLObject2 instanceof TLRPC.TL_dataJSON) {
                        jSONObject2.put("result", new JSONTokener(((TLRPC.TL_dataJSON) tLObject2).data).nextValue());
                    } else if (tL_error != null) {
                        jSONObject2.put("error", tL_error.text);
                    }
                    ow0.t(i3, kw0Var, mw0Var, "custom_method_invoked", jSONObject2);
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                    ow0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj5;
                pd pdVar = (pd) obj6;
                Context context = (Context) obj4;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) obj3;
                rtb rtbVar = (rtb) obj2;
                ag5 ag5Var = (ag5) obj;
                if (tLObject3 instanceof TL_phone.exportedGroupCallInvite) {
                    pdVar.dismiss();
                    ia1.m0(context, this.d, exportgroupcallinvite.call, ((TL_phone.exportedGroupCallInvite) tLObject3).link, rtbVar, true, true);
                } else {
                    pdVar.dismiss();
                }
                ol.d3(ag5Var);
                break;
            case 3:
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) obj6;
                TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                togglegroupcallsettings.call = inputGroupCall;
                togglegroupcallsettings.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(togglegroupcallsettings, new u91(i4, inputGroupCall, (String[]) obj4, (FrameLayout) obj5, (ma6) obj3, (ky0) obj2, (rtb) obj));
                break;
            case 4:
                c cVar2 = (c) obj6;
                wtc wtcVar = (wtc) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                qtc qtcVar = (qtc) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                dj8 a6 = chatActivityEnterView.E3.a6(wtcVar, (uu2) obj5);
                if (a6 == null) {
                    ol.C2(wtcVar);
                    break;
                } else {
                    int J0 = chatActivityEnterView.J0(wtb.E8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        stc stcVar = i5 < arrayList2.size() ? (stc) arrayList2.get(i5) : null;
                        if (stcVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            j63 j63Var = cp3.J0;
                            a6.f(new k7(context2, charSequence, null, J0, z), 44, new ge((Object) qtcVar, i5, (byte) 22));
                            cVar = cVar2;
                            dj8Var = a6;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = stcVar.a;
                            boolean z2 = i5 == i3;
                            j63 j63Var2 = cp3.J0;
                            k7 k7Var = new k7(context3, charSequence2, str3, J0, z2);
                            a6.f(k7Var, 54, null);
                            cVar = cVar2;
                            dj8Var = a6;
                            k7Var.setOnClickListener(new qf((Object) cVar, (Object) stcVar, J0, (Object) dj8Var, (byte) 2));
                        }
                        i5++;
                        a6 = dj8Var;
                        cVar2 = cVar;
                    }
                    dj8 dj8Var2 = a6;
                    dj8Var2.J = new ap1(wtcVar, (byte) 17);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    dj8Var2.F = iArr[1];
                    dj8Var2.H = ol.M(316.0f);
                    dj8Var2.m();
                    break;
                }
            case 5:
                TLObject tLObject4 = (TLObject) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                AtomicInteger atomicInteger = (AtomicInteger) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                po1 po1Var = (po1) obj;
                if (((TLRPC.TL_error) obj6) == null && (tLObject4 instanceof TLRPC.TL_channels_channelParticipants)) {
                    arrayList3.set(i3, (TLRPC.TL_channels_channelParticipants) tLObject4);
                }
                atomicInteger.getAndIncrement();
                if (atomicInteger.get() == arrayList4.size()) {
                    po1Var.run();
                    break;
                }
                break;
            case 6:
                r85 r85Var = (r85) obj6;
                n85 n85Var = (n85) obj4;
                String str4 = (String) obj3;
                l65 l65Var = (l65) obj2;
                pic picVar = (pic) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = n85Var.d;
                    tonconnectsession = n85Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj5);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(l65Var, tonconnectsession, n85Var.h, n85Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", n85Var.i).put("disconnect", i3 < 0 && "disconnect".equals(n85Var.e));
                } catch (Exception e2) {
                    h = r85.h("encrypt response", e2);
                    jSONObject = null;
                }
                if (!yg7.s1(r85Var.a).Y3.edit().putString(r85.k(tonconnectsession.id, n85Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                h = null;
                ol.d3(new b05((Object) r85Var, (Object) jSONObject, (Object) picVar, (Object) h, (Object) n85Var, (byte) 4));
                break;
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj6;
                Context context4 = (Context) obj4;
                TLRPC.User user = (TLRPC.User) obj5;
                JSONObject jSONObject4 = (JSONObject) obj3;
                rtb rtbVar2 = (rtb) obj2;
                c95 c95Var = (c95) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i6 = this.d;
                    org.telegram.ui.Wallet.c D = org.telegram.ui.Wallet.c.D(i6);
                    String y = D.y();
                    byte[] E = D.E();
                    if (y == null || E == null || D.b == null) {
                        b41.c0(of6.M0(2131742503, null));
                        c95Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                r85.G(y, jSONObject5);
                                f95.c(context4, i6, user, jSONObject5, y, (byte[]) E.clone(), rtbVar2, c95Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                r85.I(jSONObject6, y, currentTime);
                                f95.d(context4, i6, user, new q85(jSONObject6), y, (byte[]) E.clone(), rtbVar2, c95Var);
                            }
                            break;
                        } catch (Exception e3) {
                            b41.c0(r85.h("widget call", e3));
                            c95Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                if5.a((pd) obj6, (j11) obj4, (TLObject) obj5, this.d, (Activity) obj3, (TLRPC.TL_inputGroupCallSlug) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLObject tLObject5 = (TLObject) obj5;
                j11 j11Var = (j11) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                yg7 yg7Var = (yg7) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.C1;
                if (tLObject5 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject5;
                    yg7Var.h4(user2, false, false);
                    if (lhc.D(user2)) {
                        if (j11Var != null) {
                            j11Var.b();
                        }
                        launchActivity2.m0(i3, user2.id, null);
                        break;
                    } else {
                        launchActivity2.X(i3, user2, str6, j11Var);
                        break;
                    }
                } else {
                    if (j11Var != null) {
                        j11Var.b();
                    }
                    StringBuilder sb = new StringBuilder("cant import contact token, err=");
                    sb.append(tL_error2 == null ? null : tL_error2.text);
                    ue4.d(sb.toString());
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        ttb.x(null, 2131747852, b41.b0(Q), null);
                        break;
                    }
                }
                break;
            case 10:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                rl3 rl3Var = (rl3) obj4;
                e eVar = (e) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.C1;
                if (((TLObject) obj5) instanceof TLRPC.TL_boolTrue) {
                    gw6.d0(i3).H0(false, true, new b05((Object) launchActivity3, (Object) rl3Var, (Object) eVar, (Object) user3, (Object) str8, (byte) 11));
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                TLObject tLObject6 = (TLObject) obj5;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj2;
                nk5 nk5Var2 = (nk5) obj;
                String str10 = (String) obj3;
                String str11 = LaunchActivity.C1;
                if (tL_error3 != null) {
                    boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error3.text);
                    ArrayList arrayList5 = launchActivity4.e0;
                    if (equalsIgnoreCase) {
                        b0 = b41.b0((e) z00.g(1, arrayList5));
                        i = 2131747109;
                    } else {
                        b0 = b41.b0((e) z00.g(1, arrayList5));
                        i = 2131747110;
                    }
                    ttb.x(null, i, b0, null);
                } else if (!launchActivity4.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        baa baaVar = launchActivity4.Y0;
                        launchActivity4.Y0 = null;
                        b3b.v(launchActivity4.P, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new x36(nk5Var2, c == true ? 1 : 0), new i46(baaVar, b2));
                        break;
                    } else {
                        if (tLObject6 instanceof TLRPC.PaymentForm) {
                            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                            yg7.s1(i3).i4(paymentForm.users, false);
                            pVar = new p(paymentForm, null, str10, launchActivity4.N().getLastFragment());
                        } else {
                            pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                        }
                        if (pVar != null) {
                            baa baaVar2 = launchActivity4.Y0;
                            if (baaVar2 != null) {
                                launchActivity4.Y0 = null;
                                pVar.a1 = new j46(baaVar2, b2);
                            }
                            launchActivity4.t0(pVar);
                        }
                    }
                }
                try {
                    nk5Var2.run();
                    break;
                } catch (Exception e4) {
                    ue4.g(e4, true);
                    return;
                }
            case 12:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                TLObject tLObject7 = (TLObject) obj5;
                pd pdVar2 = (pd) obj2;
                nk5 nk5Var3 = (nk5) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.C1;
                ArrayList arrayList6 = launchActivity5.e0;
                if (!launchActivity5.isFinishing()) {
                    if (tL_error4 != null) {
                        nk5Var = nk5Var3;
                        launchActivity = launchActivity5;
                        if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.S() != null) {
                            wt2.v(null, 2131748898, b41.b0(LaunchActivity.S()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M0 = of6.M0(R.string.AppName, null);
                        pd pdVar3 = alertDialog$Builder.a;
                        pdVar3.S = M0;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder.j(of6.M0(2131747545, null), null);
                        launchActivity.F0(alertDialog$Builder);
                    } else if (launchActivity5.p0 != null) {
                        TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject7;
                        TLRPC.Chat chat = chatInvite.chat;
                        if (chat != null) {
                            if (ne2.l0(chat)) {
                                TLRPC.Chat chat2 = chatInvite.chat;
                                if (!chat2.kicked) {
                                    if (!ne2.t0(chat2)) {
                                        if (!(chatInvite instanceof TLRPC.TL_chatInvitePeek)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            yg7.s1(i3).Z3(chatInvite.chat, false);
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(chatInvite.chat);
                            oj7.a0(i3).n1(null, arrayList7, false, true);
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatInvite.chat.id);
                            if (arrayList6.isEmpty() || yg7.s1(i3).C(bundle, (e) z00.g(1, arrayList6), null, null)) {
                                boolean[] zArr2 = new boolean[1];
                                pdVar2.setOnCancelListener(new bp1(zArr2, c2 == true ? 1 : 0));
                                if (!chatInvite.chat.forum) {
                                    yg7.s1(i3).r0(-chatInvite.chat.id, 0, new r56(launchActivity5, nk5Var3, zArr2, bundle, chatInvite));
                                    break;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", chatInvite.chat.id);
                                    launchActivity5.t0(q5c.G0(launchActivity5, bundle2));
                                }
                            }
                            nk5Var = nk5Var3;
                        }
                        nk5Var = nk5Var3;
                        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                        if (tL_starsSubscriptionPricing == null || chatInvite.can_refulfill_subscription) {
                            e eVar2 = (e) z00.g(1, arrayList6);
                            eVar2.showDialog(new f06(launchActivity5, chatInvite, str12, eVar2, eVar2 instanceof bw1 ? ((bw1) eVar2).Da : null));
                        } else {
                            long j = tL_starsSubscriptionPricing.amount;
                            yg7.s1(i3).Z3(chatInvite.chat, false);
                            b3b.v(launchActivity5.P, false).i0(str12, chatInvite, new iz((Object) launchActivity5, j, (byte) 3));
                        }
                    } else {
                        nk5Var = nk5Var3;
                        launchActivity = launchActivity5;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity);
                        String M02 = of6.M0(R.string.AppName, null);
                        pd pdVar32 = alertDialog$Builder2.a;
                        pdVar32.S = M02;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                            pdVar32.U = of6.M0(2131750639, null);
                        } else if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED")) {
                            pdVar32.S = of6.M0(2131750832, null);
                            pdVar32.U = of6.M0(2131748898, null);
                        } else {
                            pdVar32.U = of6.M0(2131748821, null);
                        }
                        alertDialog$Builder2.j(of6.M0(2131747545, null), null);
                        launchActivity.F0(alertDialog$Builder2);
                    }
                    try {
                        nk5Var.run();
                        break;
                    } catch (Exception e5) {
                        ue4.g(e5, true);
                        return;
                    }
                }
                break;
            case 13:
                zk6 zk6Var = (zk6) obj6;
                String str14 = (String) obj3;
                ej0 ej0Var = (ej0) obj4;
                List list = (List) obj5;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                rl6 rl6Var = zk6Var.w;
                StringBuilder p = np8.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(aj0.i(ej0Var.a));
                ue4.b(p.toString());
                int i7 = ej0Var.a;
                if (i7 != 0) {
                    zk6Var.e = "BILLING_".concat(aj0.i(i7));
                    new b41(rl6Var.a0, null).H(R.raw.error, of6.a0(null, null, 2131743519, aj0.i(ej0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    fu8 fu8Var = (fu8) list.get(0);
                    bu8 a = fu8Var.a();
                    TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = new TLRPC.TL_inputStorePaymentAuthCode();
                    tL_inputStorePaymentAuthCode.currency = a.c;
                    tL_inputStorePaymentAuthCode.amount = (long) (Math.pow(10.0d, aj0.h().g(tL_inputStorePaymentAuthCode.currency)) * (a.b / 1000000.0d));
                    tL_inputStorePaymentAuthCode.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    tL_inputStorePaymentAuthCode.phone_number = str16;
                    int i8 = this.d;
                    tL_inputStorePaymentAuthCode.premium_days = i8;
                    StringBuilder p2 = np8.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(tL_inputStorePaymentAuthCode.currency);
                    p2.append(" amount=");
                    p2.append(tL_inputStorePaymentAuthCode.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    ue4.b(p2.toString());
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentAuthCode;
                    i2 = ((e) rl6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_payments_canPurchaseStore, new u91(zk6Var, a, i8, fu8Var, tL_inputStorePaymentAuthCode, str14, tL_payments_canPurchaseStore, (byte) 3), 10);
                    break;
                } else {
                    zk6Var.e = "PRODUCT_NOT_FOUND";
                    new b41(rl6Var.a0, null).H(R.raw.error, of6.a0(null, null, 2131743519, "PRODUCT_NOT_FOUND"));
                    break;
                }
            case 14:
                ArrayList arrayList8 = (ArrayList) obj4;
                zl6 zl6Var = (zl6) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject8 = (TLObject) obj5;
                yg7 yg7Var2 = (yg7) obj;
                o57 o57Var = ((k57) obj6).h;
                if (o57Var.k0 != 0 && i3 == o57Var.j0 && o57Var.E != null && o57Var.y != null) {
                    o57Var.W(zl6Var, arrayList8, false);
                    if (tL_error5 == null) {
                        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject8;
                        yg7Var2.i4(tL_channels_channelParticipants.users, false);
                        yg7Var2.b4(tL_channels_channelParticipants.chats, false);
                        o57Var.y.isEmpty();
                        if (!tL_channels_channelParticipants.participants.isEmpty()) {
                            long e6 = xgc.h(o57Var.f).e();
                            for (int i9 = 0; i9 < tL_channels_channelParticipants.participants.size(); i9++) {
                                long B1 = s87.B1(tL_channels_channelParticipants.participants.get(i9).peer);
                                if (o57Var.E.h(B1) < 0 && ((B1 != 0 || o57Var.E.h(e6) < 0) && (o57Var.l0 || (B1 != e6 && B1 != 0)))) {
                                    if (B1 < 0) {
                                        TLRPC.Chat M03 = yg7Var2.M0(Long.valueOf(-B1));
                                        if (M03 == null) {
                                            break;
                                        } else {
                                            o57Var.y.add(M03);
                                        }
                                    } else {
                                        TLRPC.User X1 = yg7Var2.X1(Long.valueOf(B1));
                                        if (X1 == null) {
                                            break;
                                        } else {
                                            o57Var.y.add(X1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    o57Var.f();
                    o57Var.W.a(!o57Var.y.isEmpty());
                }
                o57Var.k0 = 0;
                break;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) obj6;
                View view = (View) obj4;
                String str17 = (String) obj3;
                boolean[] zArr3 = (boolean[]) obj5;
                String[] strArr = (String[]) obj2;
                String str18 = (String) obj;
                RectF rectF = ProfileActivity.Z6;
                if (profileActivity.getParentActivity() != null) {
                    by5 K = by5.K(profileActivity, view);
                    K.Z(profileActivity.a.Z0(view, false));
                    K.w = false;
                    K.b(R.drawable.msg_copy, of6.M0(2131751724, null), new da5((Object) profileActivity, (Object) str17, i3, (byte) 27), false);
                    K.l(R.drawable.msg_translate, of6.M0(2131743597, null), new k27(profileActivity, strArr, str18, str17, (byte) 28), zArr3[0]);
                    K.c0();
                    break;
                }
                break;
            case 16:
                StringBuilder sb2 = new StringBuilder();
                my6.u(sb2, yg7.s1(i3).N2, "/", (String) obj3, "/c/");
                sb2.append(((TL_stars.TL_starGiftCollection) obj4).collection_id);
                String sb3 = sb2.toString();
                new xy8((qla) obj6, (Context) obj5, sb3, sb3, (rtb) obj2, (e) obj).show();
                break;
            case 17:
                cda cdaVar = (cda) obj6;
                TLObject tLObject9 = (TLObject) obj5;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj4;
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) obj2;
                oca ocaVar = (oca) obj;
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
                    TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) ocaVar.c;
                    if (i3 >= 0 && i3 < tL_messages_sendMultiMedia.multi_media.size()) {
                        tL_messages_sendMultiMedia.multi_media.get(i3).media = tL_inputMediaUploadedPhoto;
                    }
                    ArrayList arrayList9 = ocaVar.A;
                    if (arrayList9 != null && i3 >= 0 && i3 < arrayList9.size()) {
                        ocaVar.A.set(i3, tL_inputMediaUploadedPhoto);
                    }
                    ocaVar.j = null;
                    ocaVar.i = null;
                    HashMap hashMap = ocaVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    cdaVar.z0(ocaVar, tL_inputMediaUploadedPhoto, null, str19);
                    break;
                } else {
                    ocaVar.c();
                    break;
                }
                break;
            default:
                TLObject tLObject10 = (TLObject) obj5;
                TLRPC.Document document2 = (TLRPC.Document) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = (TLRPC.TL_stickers_addStickerToSet) obj;
                ((pd) obj6).dismiss();
                if (tLObject10 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject10;
                    gw6.d0(i3).M1(tL_messages_stickerSet, true);
                    if (!gw6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                        gw6.d0(i3).i2(null, tLObject10, 2, null, false, false);
                    }
                    ol.e3(new o2b((Object) tLObject10, (Object) document2, (byte) 8), 250L);
                    break;
                } else if (tL_error6 != null) {
                    if (pf4.r(tL_error6.text)) {
                        pf4.n(i3).u(new Object[]{tL_stickers_addStickerToSet}, obj2);
                        break;
                    } else {
                        b41.e0(tL_error6);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ du(pd pdVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = pdVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tL_stickers_addStickerToSet;
    }

    public /* synthetic */ du(ow0 ow0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, kw0 kw0Var, mw0 mw0Var) {
        this.a = (byte) 1;
        this.e = ow0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = kw0Var;
        this.n = mw0Var;
    }

    public /* synthetic */ du(zk6 zk6Var, String str, ej0 ej0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = zk6Var;
        this.b = str;
        this.f = ej0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ du(k57 k57Var, int i, ArrayList arrayList, zl6 zl6Var, TLRPC.TL_error tL_error, TLObject tLObject, yg7 yg7Var) {
        this.a = (byte) 14;
        this.e = k57Var;
        this.d = i;
        this.f = arrayList;
        this.b = zl6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = yg7Var;
    }

    public /* synthetic */ du(zr7 zr7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = zr7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ du(qla qlaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, rtb rtbVar, e eVar) {
        this.a = (byte) 16;
        this.e = qlaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = rtbVar;
        this.n = eVar;
    }

    public /* synthetic */ du(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ du(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ du(TLObject tLObject, pd pdVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, rtb rtbVar, ag5 ag5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = pdVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = rtbVar;
        this.n = ag5Var;
    }

    public /* synthetic */ du(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, po1 po1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = po1Var;
    }

    public /* synthetic */ du(c cVar, wtc wtcVar, uu2 uu2Var, ArrayList arrayList, ArrayList arrayList2, int i, qtc qtcVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = wtcVar;
        this.c = uu2Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = qtcVar;
    }

    public /* synthetic */ du(LaunchActivity launchActivity, TLObject tLObject, int i, rl3 rl3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = rl3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public /* synthetic */ du(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, pd pdVar, nk5 nk5Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = pdVar;
        this.n = nk5Var;
        this.b = str;
    }

    public /* synthetic */ du(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, nk5 nk5Var, int i, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = nk5Var;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ du(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
