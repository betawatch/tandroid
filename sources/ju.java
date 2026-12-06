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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ju implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ju(wd wdVar, p11 p11Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = wdVar;
        this.f = p11Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x038e, code lost:
    
        if (r12.chat.has_geo != false) goto L112;
     */
    /* JADX WARN: Removed duplicated region for block: B:159:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0494  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        c cVar;
        tk8 tk8Var;
        String h;
        JSONObject jSONObject;
        TL_wallet.tonConnectSession tonconnectsession;
        JSONObject put;
        p pVar;
        h41 b0;
        int i;
        uh5 uh5Var;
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
                nu nuVar = (nu) obj4;
                TLObject tLObject = (TLObject) obj5;
                String str = (String) obj3;
                hu huVar = (hu) obj2;
                TLRPC.TL_messages_getWebPage tL_messages_getWebPage = (TLRPC.TL_messages_getWebPage) obj;
                if (oVar.H0 != 0 && i3 == oVar.J0) {
                    if (nuVar != null) {
                        nuVar.b();
                    }
                    oVar.H0 = 0;
                    oVar.Z(false);
                    if (oVar.W) {
                        if (tLObject instanceof TLRPC.TL_messages_webPage) {
                            TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                            qh7.s1(oVar.Y).k4(tL_messages_webPage.users, false);
                            qh7.s1(oVar.Y).d4(tL_messages_webPage.chats, false);
                            TLRPC.WebPage webPage = tL_messages_webPage.webpage;
                            if (webPage == null || !(webPage.cached_page instanceof TL_iv.TL_page)) {
                                if (!((Boolean) huVar.run()).booleanValue()) {
                                    if (qh7.s1(oVar.Y).T2(tL_messages_getWebPage.url)) {
                                        oVar.d(1, tL_messages_getWebPage.url);
                                        break;
                                    } else {
                                        q11.u(oVar.M, tL_messages_getWebPage.url);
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
                            if (!((Boolean) huVar.run()).booleanValue()) {
                                if (qh7.s1(oVar.Y).T2(tL_messages_getWebPage.url)) {
                                    oVar.d(1, tL_messages_getWebPage.url);
                                    break;
                                } else {
                                    q11.u(oVar.M, tL_messages_getWebPage.url);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                uw0 uw0Var = (uw0) obj6;
                String str2 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                qw0 qw0Var = (qw0) obj2;
                sw0 sw0Var = (sw0) obj;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("req_id", str2);
                    if (tLObject2 instanceof TLRPC.TL_dataJSON) {
                        jSONObject2.put("result", new JSONTokener(((TLRPC.TL_dataJSON) tLObject2).data).nextValue());
                    } else if (tL_error != null) {
                        jSONObject2.put("error", tL_error.text);
                    }
                    uw0.t(i3, qw0Var, sw0Var, "custom_method_invoked", jSONObject2);
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    uw0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj5;
                wd wdVar = (wd) obj6;
                Context context = (Context) obj4;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) obj3;
                nvb nvbVar = (nvb) obj2;
                pg5 pg5Var = (pg5) obj;
                if (tLObject3 instanceof TL_phone.exportedGroupCallInvite) {
                    wdVar.dismiss();
                    oa1.m0(context, this.d, exportgroupcallinvite.call, ((TL_phone.exportedGroupCallInvite) tLObject3).link, nvbVar, true, true);
                } else {
                    wdVar.dismiss();
                }
                ul.e3(pg5Var);
                break;
            case 3:
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) obj6;
                TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                togglegroupcallsettings.call = inputGroupCall;
                togglegroupcallsettings.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(togglegroupcallsettings, new aa1(i4, inputGroupCall, (String[]) obj4, (FrameLayout) obj5, (db6) obj3, (qy0) obj2, (nvb) obj));
                break;
            case 4:
                c cVar2 = (c) obj6;
                tvc tvcVar = (tvc) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                nvc nvcVar = (nvc) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                tk8 a6 = chatActivityEnterView.E3.a6(tvcVar, (bu9) obj5);
                if (a6 == null) {
                    ul.D2(tvcVar);
                    break;
                } else {
                    int I0 = chatActivityEnterView.I0(svb.E8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        pvc pvcVar = i5 < arrayList2.size() ? (pvc) arrayList2.get(i5) : null;
                        if (pvcVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            n63 n63Var = ip3.J0;
                            a6.f(new m7(context2, charSequence, null, I0, z), 44, new ne((Object) nvcVar, i5, (byte) 22));
                            cVar = cVar2;
                            tk8Var = a6;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = pvcVar.a;
                            boolean z2 = i5 == i3;
                            n63 n63Var2 = ip3.J0;
                            m7 m7Var = new m7(context3, charSequence2, str3, I0, z2);
                            a6.f(m7Var, 54, null);
                            cVar = cVar2;
                            tk8Var = a6;
                            m7Var.setOnClickListener(new xf((Object) cVar, (Object) pvcVar, I0, (Object) tk8Var, (byte) 2));
                        }
                        i5++;
                        a6 = tk8Var;
                        cVar2 = cVar;
                    }
                    tk8 tk8Var2 = a6;
                    tk8Var2.J = new hp1(tvcVar, (byte) 17);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    tk8Var2.F = iArr[1];
                    tk8Var2.H = ul.M(316.0f);
                    tk8Var2.m();
                    break;
                }
            case 5:
                TLObject tLObject4 = (TLObject) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                AtomicInteger atomicInteger = (AtomicInteger) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                to1 to1Var = (to1) obj;
                if (((TLRPC.TL_error) obj6) == null && (tLObject4 instanceof TLRPC.TL_channels_channelParticipants)) {
                    arrayList3.set(i3, (TLRPC.TL_channels_channelParticipants) tLObject4);
                }
                atomicInteger.getAndIncrement();
                if (atomicInteger.get() == arrayList4.size()) {
                    to1Var.run();
                    break;
                }
                break;
            case 6:
                h95 h95Var = (h95) obj6;
                d95 d95Var = (d95) obj4;
                String str4 = (String) obj3;
                b75 b75Var = (b75) obj2;
                mkc mkcVar = (mkc) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = d95Var.d;
                    tonconnectsession = d95Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj5);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(b75Var, tonconnectsession, d95Var.h, d95Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", d95Var.i).put("disconnect", i3 < 0 && "disconnect".equals(d95Var.e));
                } catch (Exception e2) {
                    h = h95.h("encrypt response", e2);
                    jSONObject = null;
                }
                if (!qh7.s1(h95Var.a).a4.edit().putString(h95.k(tonconnectsession.id, d95Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                h = null;
                ul.e3(new r05((Object) h95Var, (Object) jSONObject, (Object) mkcVar, (Object) h, (Object) d95Var, (byte) 4));
                break;
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj6;
                Context context4 = (Context) obj4;
                TLRPC.User user = (TLRPC.User) obj5;
                JSONObject jSONObject4 = (JSONObject) obj3;
                nvb nvbVar2 = (nvb) obj2;
                s95 s95Var = (s95) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i6 = this.d;
                    org.telegram.ui.Wallet.c D = org.telegram.ui.Wallet.c.D(i6);
                    String y = D.y();
                    byte[] E = D.E();
                    if (y == null || E == null || D.b == null) {
                        h41.c0(fg6.M0(2131742459, null));
                        s95Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                h95.G(y, jSONObject5);
                                v95.c(context4, i6, user, jSONObject5, y, (byte[]) E.clone(), nvbVar2, s95Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                h95.I(jSONObject6, y, currentTime);
                                v95.d(context4, i6, user, new g95(jSONObject6), y, (byte[]) E.clone(), nvbVar2, s95Var);
                            }
                            break;
                        } catch (Exception e3) {
                            h41.c0(h95.h("widget call", e3));
                            s95Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                xf5.a((wd) obj6, (p11) obj4, (TLObject) obj5, this.d, (Activity) obj3, (TLRPC.TL_inputGroupCallSlug) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLObject tLObject5 = (TLObject) obj5;
                p11 p11Var = (p11) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                qh7 qh7Var = (qh7) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.C1;
                if (tLObject5 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject5;
                    qh7Var.j4(user2, false, false);
                    if (ijc.D(user2)) {
                        if (p11Var != null) {
                            p11Var.b();
                        }
                        launchActivity2.m0(i3, user2.id, null);
                        break;
                    } else {
                        launchActivity2.X(i3, user2, str6, p11Var);
                        break;
                    }
                } else {
                    if (p11Var != null) {
                        p11Var.b();
                    }
                    StringBuilder sb = new StringBuilder("cant import contact token, err=");
                    sb.append(tL_error2 == null ? null : tL_error2.text);
                    if4.d(sb.toString());
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        pvb.x(null, 2131747813, h41.b0(Q), null);
                        break;
                    }
                }
                break;
            case 10:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                xl3 xl3Var = (xl3) obj4;
                e eVar = (e) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.C1;
                if (((TLObject) obj5) instanceof TLRPC.TL_boolTrue) {
                    yw6.d0(i3).H0(false, true, new r05((Object) launchActivity3, (Object) xl3Var, (Object) eVar, (Object) user3, (Object) str8, (byte) 11));
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                TLObject tLObject6 = (TLObject) obj5;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj2;
                uh5 uh5Var2 = (uh5) obj;
                String str10 = (String) obj3;
                String str11 = LaunchActivity.C1;
                if (tL_error3 != null) {
                    boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error3.text);
                    ArrayList arrayList5 = launchActivity4.e0;
                    if (equalsIgnoreCase) {
                        b0 = h41.b0((e) f10.g(1, arrayList5));
                        i = 2131747070;
                    } else {
                        b0 = h41.b0((e) f10.g(1, arrayList5));
                        i = 2131747071;
                    }
                    pvb.x(null, i, b0, null);
                } else if (!launchActivity4.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        vba vbaVar = launchActivity4.Y0;
                        launchActivity4.Y0 = null;
                        x4b.v(launchActivity4.P, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new n46(uh5Var2, c == true ? 1 : 0), new y46(vbaVar, b2));
                        break;
                    } else {
                        if (tLObject6 instanceof TLRPC.PaymentForm) {
                            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                            qh7.s1(i3).k4(paymentForm.users, false);
                            pVar = new p(paymentForm, null, str10, launchActivity4.N().getLastFragment());
                        } else {
                            pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                        }
                        if (pVar != null) {
                            vba vbaVar2 = launchActivity4.Y0;
                            if (vbaVar2 != null) {
                                launchActivity4.Y0 = null;
                                pVar.a1 = new z46(vbaVar2, b2);
                            }
                            launchActivity4.t0(pVar);
                        }
                    }
                }
                try {
                    uh5Var2.run();
                    break;
                } catch (Exception e4) {
                    if4.g(e4, true);
                    return;
                }
            case 12:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                TLObject tLObject7 = (TLObject) obj5;
                wd wdVar2 = (wd) obj2;
                uh5 uh5Var3 = (uh5) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.C1;
                ArrayList arrayList6 = launchActivity5.e0;
                if (!launchActivity5.isFinishing()) {
                    if (tL_error4 != null) {
                        uh5Var = uh5Var3;
                        launchActivity = launchActivity5;
                        if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.S() != null) {
                            gu2.u(null, 2131748899, h41.b0(LaunchActivity.S()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M0 = fg6.M0(R.string.AppName, null);
                        wd wdVar3 = alertDialog$Builder.a;
                        wdVar3.S = M0;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                        launchActivity.F0(alertDialog$Builder);
                    } else if (launchActivity5.p0 != null) {
                        TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject7;
                        TLRPC.Chat chat = chatInvite.chat;
                        if (chat != null) {
                            if (se2.l0(chat)) {
                                TLRPC.Chat chat2 = chatInvite.chat;
                                if (!chat2.kicked) {
                                    if (!se2.t0(chat2)) {
                                        if (!(chatInvite instanceof TLRPC.TL_chatInvitePeek)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            qh7.s1(i3).b4(chatInvite.chat, false);
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(chatInvite.chat);
                            gk7.a0(i3).o1(null, arrayList7, false, true);
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatInvite.chat.id);
                            if (arrayList6.isEmpty() || qh7.s1(i3).C(bundle, (e) f10.g(1, arrayList6), null, null)) {
                                boolean[] zArr2 = new boolean[1];
                                wdVar2.setOnCancelListener(new ip1(zArr2, c2 == true ? 1 : 0));
                                if (!chatInvite.chat.forum) {
                                    qh7.s1(i3).r0(-chatInvite.chat.id, 0, new h66(launchActivity5, uh5Var3, zArr2, bundle, chatInvite));
                                    break;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", chatInvite.chat.id);
                                    launchActivity5.t0(l7c.G0(launchActivity5, bundle2));
                                }
                            }
                            uh5Var = uh5Var3;
                        }
                        uh5Var = uh5Var3;
                        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                        if (tL_starsSubscriptionPricing == null || chatInvite.can_refulfill_subscription) {
                            e eVar2 = (e) f10.g(1, arrayList6);
                            eVar2.showDialog(new v06(launchActivity5, chatInvite, str12, eVar2, eVar2 instanceof gw1 ? ((gw1) eVar2).Da : null));
                        } else {
                            long j = tL_starsSubscriptionPricing.amount;
                            qh7.s1(i3).b4(chatInvite.chat, false);
                            x4b.v(launchActivity5.P, false).i0(str12, chatInvite, new oz((Object) launchActivity5, j, (byte) 3));
                        }
                    } else {
                        uh5Var = uh5Var3;
                        launchActivity = launchActivity5;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity);
                        String M02 = fg6.M0(R.string.AppName, null);
                        wd wdVar32 = alertDialog$Builder2.a;
                        wdVar32.S = M02;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                            wdVar32.U = fg6.M0(2131750640, null);
                        } else if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED")) {
                            wdVar32.S = fg6.M0(2131750833, null);
                            wdVar32.U = fg6.M0(2131748899, null);
                        } else {
                            wdVar32.U = fg6.M0(2131748822, null);
                        }
                        alertDialog$Builder2.j(fg6.M0(2131747506, null), null);
                        launchActivity.F0(alertDialog$Builder2);
                    }
                    try {
                        uh5Var.run();
                        break;
                    } catch (Exception e5) {
                        if4.g(e5, true);
                        return;
                    }
                }
                break;
            case 13:
                rl6 rl6Var = (rl6) obj6;
                String str14 = (String) obj3;
                kj0 kj0Var = (kj0) obj4;
                List list = (List) obj5;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                im6 im6Var = rl6Var.w;
                StringBuilder p = er8.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(gj0.i(kj0Var.a));
                if4.b(p.toString());
                int i7 = kj0Var.a;
                if (i7 != 0) {
                    rl6Var.e = "BILLING_".concat(gj0.i(i7));
                    new h41(im6Var.a0, null).H(R.raw.error, fg6.a0(null, null, 2131743475, gj0.i(kj0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    sv8 sv8Var = (sv8) list.get(0);
                    pv8 a = sv8Var.a();
                    TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = new TLRPC.TL_inputStorePaymentAuthCode();
                    tL_inputStorePaymentAuthCode.currency = a.c;
                    tL_inputStorePaymentAuthCode.amount = (long) (Math.pow(10.0d, gj0.h().g(tL_inputStorePaymentAuthCode.currency)) * (a.b / 1000000.0d));
                    tL_inputStorePaymentAuthCode.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    tL_inputStorePaymentAuthCode.phone_number = str16;
                    int i8 = this.d;
                    tL_inputStorePaymentAuthCode.premium_days = i8;
                    StringBuilder p2 = er8.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(tL_inputStorePaymentAuthCode.currency);
                    p2.append(" amount=");
                    p2.append(tL_inputStorePaymentAuthCode.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    if4.b(p2.toString());
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentAuthCode;
                    i2 = ((e) im6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_payments_canPurchaseStore, new aa1(rl6Var, a, i8, sv8Var, tL_inputStorePaymentAuthCode, str14, tL_payments_canPurchaseStore, (byte) 3), 10);
                    break;
                } else {
                    rl6Var.e = "PRODUCT_NOT_FOUND";
                    new h41(im6Var.a0, null).H(R.raw.error, fg6.a0(null, null, 2131743475, "PRODUCT_NOT_FOUND"));
                    break;
                }
            case 14:
                ArrayList arrayList8 = (ArrayList) obj4;
                qm6 qm6Var = (qm6) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject8 = (TLObject) obj5;
                qh7 qh7Var2 = (qh7) obj;
                g67 g67Var = ((c67) obj6).h;
                if (g67Var.k0 != 0 && i3 == g67Var.j0 && g67Var.E != null && g67Var.y != null) {
                    g67Var.W(qm6Var, arrayList8, false);
                    if (tL_error5 == null) {
                        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject8;
                        qh7Var2.k4(tL_channels_channelParticipants.users, false);
                        qh7Var2.d4(tL_channels_channelParticipants.chats, false);
                        g67Var.y.isEmpty();
                        if (!tL_channels_channelParticipants.participants.isEmpty()) {
                            long e6 = uic.h(g67Var.f).e();
                            for (int i9 = 0; i9 < tL_channels_channelParticipants.participants.size(); i9++) {
                                long C1 = k97.C1(tL_channels_channelParticipants.participants.get(i9).peer);
                                if (g67Var.E.h(C1) < 0 && ((C1 != 0 || g67Var.E.h(e6) < 0) && (g67Var.l0 || (C1 != e6 && C1 != 0)))) {
                                    if (C1 < 0) {
                                        TLRPC.Chat M03 = qh7Var2.M0(Long.valueOf(-C1));
                                        if (M03 == null) {
                                            break;
                                        } else {
                                            g67Var.y.add(M03);
                                        }
                                    } else {
                                        TLRPC.User X1 = qh7Var2.X1(Long.valueOf(C1));
                                        if (X1 == null) {
                                            break;
                                        } else {
                                            g67Var.y.add(X1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    g67Var.f();
                    g67Var.W.a(!g67Var.y.isEmpty());
                }
                g67Var.k0 = 0;
                break;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) obj6;
                View view = (View) obj4;
                String str17 = (String) obj3;
                boolean[] zArr3 = (boolean[]) obj5;
                String[] strArr = (String[]) obj2;
                String str18 = (String) obj;
                RectF rectF = ProfileActivity.s7;
                if (profileActivity.getParentActivity() != null) {
                    sy5 K = sy5.K(profileActivity, view);
                    K.Z(profileActivity.a.a1(view, false));
                    K.w = false;
                    K.b(R.drawable.msg_copy, fg6.M0(2131751725, null), new ta5((Object) profileActivity, (Object) str17, i3, (byte) 27), false);
                    K.l(R.drawable.msg_translate, fg6.M0(2131743553, null), new iw8((Object) profileActivity, (Object) strArr, (Object) str18, (Object) str17, (byte) 0), zArr3[0]);
                    K.c0();
                    break;
                }
                break;
            case 16:
                StringBuilder sb2 = new StringBuilder();
                ez6.u(sb2, qh7.s1(i3).P2, "/", (String) obj3, "/c/");
                sb2.append(((TL_stars.TL_starGiftCollection) obj4).collection_id);
                String sb3 = sb2.toString();
                new q09((mna) obj6, (Context) obj5, sb3, sb3, (nvb) obj2, (e) obj).show();
                break;
            case 17:
                vea veaVar = (vea) obj6;
                TLObject tLObject9 = (TLObject) obj5;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj4;
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) obj2;
                hea heaVar = (hea) obj;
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
                    TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) heaVar.c;
                    if (i3 >= 0 && i3 < tL_messages_sendMultiMedia.multi_media.size()) {
                        tL_messages_sendMultiMedia.multi_media.get(i3).media = tL_inputMediaUploadedPhoto;
                    }
                    ArrayList arrayList9 = heaVar.A;
                    if (arrayList9 != null && i3 >= 0 && i3 < arrayList9.size()) {
                        heaVar.A.set(i3, tL_inputMediaUploadedPhoto);
                    }
                    heaVar.j = null;
                    heaVar.i = null;
                    HashMap hashMap = heaVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    veaVar.z0(heaVar, tL_inputMediaUploadedPhoto, null, str19);
                    break;
                } else {
                    heaVar.c();
                    break;
                }
                break;
            default:
                TLObject tLObject10 = (TLObject) obj5;
                TLRPC.Document document2 = (TLRPC.Document) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = (TLRPC.TL_stickers_addStickerToSet) obj;
                ((wd) obj6).dismiss();
                if (tLObject10 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject10;
                    yw6.d0(i3).M1(tL_messages_stickerSet, true);
                    if (!yw6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                        yw6.d0(i3).i2(null, tLObject10, 2, null, false, false);
                    }
                    ul.f3(new yza((Object) tLObject10, (Object) document2, (byte) 19), 250L);
                    break;
                } else if (tL_error6 != null) {
                    if (eg4.r(tL_error6.text)) {
                        eg4.n(i3).u(new Object[]{tL_stickers_addStickerToSet}, obj2);
                        break;
                    } else {
                        h41.e0(tL_error6);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ju(wd wdVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = wdVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tL_stickers_addStickerToSet;
    }

    public /* synthetic */ ju(uw0 uw0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, qw0 qw0Var, sw0 sw0Var) {
        this.a = (byte) 1;
        this.e = uw0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = qw0Var;
        this.n = sw0Var;
    }

    public /* synthetic */ ju(rl6 rl6Var, String str, kj0 kj0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = rl6Var;
        this.b = str;
        this.f = kj0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ ju(c67 c67Var, int i, ArrayList arrayList, qm6 qm6Var, TLRPC.TL_error tL_error, TLObject tLObject, qh7 qh7Var) {
        this.a = (byte) 14;
        this.e = c67Var;
        this.d = i;
        this.f = arrayList;
        this.b = qm6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = qh7Var;
    }

    public /* synthetic */ ju(ut7 ut7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = ut7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ ju(mna mnaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, nvb nvbVar, e eVar) {
        this.a = (byte) 16;
        this.e = mnaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = nvbVar;
        this.n = eVar;
    }

    public /* synthetic */ ju(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ ju(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ ju(TLObject tLObject, wd wdVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, nvb nvbVar, pg5 pg5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = wdVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = nvbVar;
        this.n = pg5Var;
    }

    public /* synthetic */ ju(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, to1 to1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = to1Var;
    }

    public /* synthetic */ ju(c cVar, tvc tvcVar, bu9 bu9Var, ArrayList arrayList, ArrayList arrayList2, int i, nvc nvcVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = tvcVar;
        this.c = bu9Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = nvcVar;
    }

    public /* synthetic */ ju(LaunchActivity launchActivity, TLObject tLObject, int i, xl3 xl3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = xl3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public /* synthetic */ ju(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, wd wdVar, uh5 uh5Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = wdVar;
        this.n = uh5Var;
        this.b = str;
    }

    public /* synthetic */ ju(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, uh5 uh5Var, int i, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = uh5Var;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ ju(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
