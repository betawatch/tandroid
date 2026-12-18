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
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_fragment;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ru implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ru(ee eeVar, k21 k21Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = eeVar;
        this.f = k21Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x04b4, code lost:
    
        if (r13.chat.has_geo != false) goto L156;
     */
    /* JADX WARN: Removed duplicated region for block: B:213:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x05b9  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        c cVar;
        String h;
        JSONObject jSONObject;
        TL_wallet.tonConnectSession tonconnectsession;
        JSONObject put;
        xb6 xb6Var;
        LaunchActivity launchActivity;
        p pVar;
        d51 b0;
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
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                o oVar = (o) obj5;
                uu uuVar = (uu) obj4;
                TLObject tLObject = (TLObject) obj6;
                String str = (String) obj3;
                pu puVar = (pu) obj2;
                TLRPC.TL_messages_getWebPage tL_messages_getWebPage = (TLRPC.TL_messages_getWebPage) obj;
                if (oVar.K0 != 0 && i3 == oVar.M0) {
                    if (uuVar != null) {
                        uuVar.b();
                    }
                    oVar.K0 = 0;
                    oVar.Z(false);
                    if (oVar.Z) {
                        if (tLObject instanceof TLRPC.TL_messages_webPage) {
                            TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                            ep7.s1(oVar.b0).k4(tL_messages_webPage.users, false);
                            ep7.s1(oVar.b0).d4(tL_messages_webPage.chats, false);
                            TLRPC.WebPage webPage = tL_messages_webPage.webpage;
                            if (webPage == null || !(webPage.cached_page instanceof TL_iv.TL_page)) {
                                if (!((Boolean) puVar.run()).booleanValue()) {
                                    if (ep7.s1(oVar.b0).T2(tL_messages_getWebPage.url)) {
                                        oVar.d(1, tL_messages_getWebPage.url);
                                        break;
                                    } else {
                                        l21.u(oVar.P, tL_messages_getWebPage.url);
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
                            if (!((Boolean) puVar.run()).booleanValue()) {
                                if (ep7.s1(oVar.b0).T2(tL_messages_getWebPage.url)) {
                                    oVar.d(1, tL_messages_getWebPage.url);
                                    break;
                                } else {
                                    l21.u(oVar.P, tL_messages_getWebPage.url);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                nx0 nx0Var = (nx0) obj5;
                String str2 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj6;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                ix0 ix0Var = (ix0) obj2;
                kx0 kx0Var = (kx0) obj;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("req_id", str2);
                    if (tLObject2 instanceof TLRPC.TL_dataJSON) {
                        jSONObject2.put("result", new JSONTokener(((TLRPC.TL_dataJSON) tLObject2).data).nextValue());
                    } else if (tL_error != null) {
                        jSONObject2.put("error", tL_error.text);
                    }
                    nx0.t(i3, ix0Var, kx0Var, "custom_method_invoked", jSONObject2);
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    nx0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj6;
                ee eeVar = (ee) obj5;
                Context context = (Context) obj4;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) obj3;
                f6c f6cVar = (f6c) obj2;
                mn5 mn5Var = (mn5) obj;
                if (tLObject3 instanceof TL_phone.exportedGroupCallInvite) {
                    eeVar.dismiss();
                    nb1.t0(context, this.d, exportgroupcallinvite.call, ((TL_phone.exportedGroupCallInvite) tLObject3).link, f6cVar, true, true);
                } else {
                    eeVar.dismiss();
                }
                cm.f3(mn5Var);
                break;
            case 3:
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) obj5;
                TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                togglegroupcallsettings.call = inputGroupCall;
                togglegroupcallsettings.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(togglegroupcallsettings, new za1(i4, inputGroupCall, (String[]) obj4, (FrameLayout) obj6, (mi6) obj3, (jz0) obj2, (f6c) obj));
                break;
            case 4:
                c cVar2 = (c) obj5;
                t8d t8dVar = (t8d) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                m8d m8dVar = (m8d) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                mt8 g6 = chatActivityEnterView.H3.g6(t8dVar, (ha5) obj6);
                if (g6 == null) {
                    cm.E2(t8dVar);
                    break;
                } else {
                    int L0 = chatActivityEnterView.L0(j6c.y8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        o8d o8dVar = i5 < arrayList2.size() ? (o8d) arrayList2.get(i5) : null;
                        if (o8dVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            i83 i83Var = ns3.M0;
                            g6.d(new m7(context2, charSequence, null, L0, z), 44, new ce((Object) m8dVar, i5, (byte) 23));
                            cVar = cVar2;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = o8dVar.a;
                            boolean z2 = i5 == i3;
                            i83 i83Var2 = ns3.M0;
                            m7 m7Var = new m7(context3, charSequence2, str3, L0, z2);
                            g6.d(m7Var, 54, null);
                            cVar = cVar2;
                            m7Var.setOnClickListener(new eg((Object) cVar, (Object) o8dVar, L0, (Object) g6, (byte) 2));
                        }
                        i5++;
                        cVar2 = cVar;
                    }
                    g6.M = new fq1(t8dVar, (byte) 16);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    g6.I = iArr[1];
                    g6.K = cm.M(316.0f);
                    g6.m();
                    break;
                }
            case 5:
                TLObject tLObject4 = (TLObject) obj6;
                ArrayList arrayList3 = (ArrayList) obj4;
                AtomicInteger atomicInteger = (AtomicInteger) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                hq1 hq1Var = (hq1) obj;
                if (((TLRPC.TL_error) obj5) == null && (tLObject4 instanceof TLRPC.TL_channels_channelParticipants)) {
                    arrayList3.set(i3, (TLRPC.TL_channels_channelParticipants) tLObject4);
                }
                atomicInteger.getAndIncrement();
                if (atomicInteger.get() == arrayList4.size()) {
                    hq1Var.run();
                    break;
                }
                break;
            case 6:
                wf5 wf5Var = (wf5) obj5;
                sf5 sf5Var = (sf5) obj4;
                String str4 = (String) obj3;
                pd5 pd5Var = (pd5) obj2;
                yvc yvcVar = (yvc) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = sf5Var.d;
                    tonconnectsession = sf5Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj6);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(pd5Var, tonconnectsession, sf5Var.h, sf5Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", sf5Var.i).put("disconnect", i3 < 0 && "disconnect".equals(sf5Var.e));
                } catch (Exception e2) {
                    h = wf5.h("encrypt response", e2);
                    jSONObject = null;
                }
                if (!ep7.s1(wf5Var.a).d4.edit().putString(wf5.k(tonconnectsession.id, sf5Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                h = null;
                cm.f3(new q65((Object) wf5Var, (Object) jSONObject, (Object) yvcVar, (Object) h, (Object) sf5Var, (byte) 4));
                break;
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj5;
                Context context4 = (Context) obj4;
                TLRPC.User user = (TLRPC.User) obj6;
                JSONObject jSONObject4 = (JSONObject) obj3;
                f6c f6cVar2 = (f6c) obj2;
                jg5 jg5Var = (jg5) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i6 = this.d;
                    org.telegram.ui.Wallet.c D = org.telegram.ui.Wallet.c.D(i6);
                    String y = D.y();
                    byte[] E = D.E();
                    if (y == null || E == null || D.b == null) {
                        d51.c0(on6.M0(2131742378, null));
                        jg5Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                wf5.G(y, jSONObject5);
                                mg5.c(context4, i6, user, jSONObject5, y, (byte[]) E.clone(), f6cVar2, jg5Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                wf5.I(jSONObject6, y, currentTime);
                                mg5.d(context4, i6, user, new vf5(jSONObject6), y, (byte[]) E.clone(), f6cVar2, jg5Var);
                            }
                            break;
                        } catch (Exception e3) {
                            d51.c0(wf5.h("widget call", e3));
                            jg5Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                um5.a((ee) obj5, (k21) obj4, (TLObject) obj6, this.d, (Activity) obj3, (TLRPC.TL_inputGroupCallSlug) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                LaunchActivity launchActivity2 = (LaunchActivity) obj5;
                TLObject tLObject5 = (TLObject) obj6;
                k21 k21Var = (k21) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ep7 ep7Var = (ep7) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.G1;
                if (tLObject5 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject5;
                    ep7Var.j4(user2, false, false);
                    if (muc.D(user2)) {
                        if (k21Var != null) {
                            k21Var.b();
                        }
                        launchActivity2.m0(i3, user2.id, null);
                        break;
                    } else {
                        launchActivity2.X(i3, user2, str6, k21Var);
                        break;
                    }
                } else {
                    if (k21Var != null) {
                        k21Var.b();
                    }
                    StringBuilder sb = new StringBuilder("cant import contact token, err=");
                    sb.append(tL_error2 == null ? null : tL_error2.text);
                    pj4.d(sb.toString());
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        cyb.v(null, 2131747744, d51.b0(Q), null);
                        break;
                    }
                }
                break;
            case 10:
                LaunchActivity launchActivity3 = (LaunchActivity) obj5;
                bp3 bp3Var = (bp3) obj4;
                e eVar = (e) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.G1;
                if (((TLObject) obj6) instanceof TLRPC.TL_boolTrue) {
                    l47.d0(i3).H0(false, true, new q65((Object) launchActivity3, (Object) bp3Var, (Object) eVar, (Object) user3, (Object) str8, (byte) 12));
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity4 = (LaunchActivity) obj5;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                TLObject tLObject6 = (TLObject) obj6;
                ee eeVar2 = (ee) obj2;
                xb6 xb6Var2 = (xb6) obj;
                String str10 = (String) obj3;
                String str11 = LaunchActivity.G1;
                ArrayList arrayList5 = launchActivity4.h0;
                if (!launchActivity4.isFinishing()) {
                    if (tL_error3 != null) {
                        xb6Var = xb6Var2;
                        launchActivity = launchActivity4;
                        if (tL_error3.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.S() != null) {
                            xv2.v(null, 2131748837, d51.b0(LaunchActivity.S()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M0 = on6.M0(R.string.AppName, null);
                        ee eeVar3 = alertDialog$Builder.a;
                        eeVar3.V = M0;
                        if (!tL_error3.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder.j(on6.M0(2131747437, null), null);
                        launchActivity.F0(alertDialog$Builder);
                    } else if (launchActivity4.s0 != null) {
                        TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                        TLRPC.Chat chat = chatInvite.chat;
                        if (chat != null) {
                            if (dg2.l0(chat)) {
                                TLRPC.Chat chat2 = chatInvite.chat;
                                if (!chat2.kicked) {
                                    if (!dg2.t0(chat2)) {
                                        if (!(chatInvite instanceof TLRPC.TL_chatInvitePeek)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            ep7.s1(i3).b4(chatInvite.chat, false);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(chatInvite.chat);
                            sr7.a0(i3).q1(null, arrayList6, false, true);
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatInvite.chat.id);
                            if (arrayList5.isEmpty() || ep7.s1(i3).C(bundle, (e) y40.g(1, arrayList5), null, null)) {
                                boolean[] zArr2 = new boolean[1];
                                eeVar2.setOnCancelListener(new dq1(zArr2, c == true ? 1 : 0));
                                if (!chatInvite.chat.forum) {
                                    ep7.s1(i3).r0(-chatInvite.chat.id, 0, new sd6(launchActivity4, xb6Var2, zArr2, bundle, chatInvite));
                                    break;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", chatInvite.chat.id);
                                    launchActivity4.t0(lic.O0(launchActivity4, bundle2));
                                }
                            }
                            xb6Var = xb6Var2;
                        }
                        xb6Var = xb6Var2;
                        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                        if (tL_starsSubscriptionPricing == null || chatInvite.can_refulfill_subscription) {
                            e eVar2 = (e) y40.g(1, arrayList5);
                            eVar2.showDialog(new d86(launchActivity4, chatInvite, str10, eVar2, eVar2 instanceof zw1 ? ((zw1) eVar2).Ka : null));
                        } else {
                            long j = tL_starsSubscriptionPricing.amount;
                            ep7.s1(i3).b4(chatInvite.chat, false);
                            afb.v(launchActivity4.S, false).i0(str10, chatInvite, new zz((Object) launchActivity4, j, (byte) 3));
                        }
                    } else {
                        xb6Var = xb6Var2;
                        launchActivity = launchActivity4;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity);
                        String M02 = on6.M0(R.string.AppName, null);
                        ee eeVar32 = alertDialog$Builder2.a;
                        eeVar32.V = M02;
                        if (!tL_error3.text.startsWith("FLOOD_WAIT")) {
                            eeVar32.X = on6.M0(2131750641, null);
                        } else if (tL_error3.text.startsWith("INVITE_HASH_EXPIRED")) {
                            eeVar32.V = on6.M0(2131750834, null);
                            eeVar32.X = on6.M0(2131748837, null);
                        } else {
                            eeVar32.X = on6.M0(2131748760, null);
                        }
                        alertDialog$Builder2.j(on6.M0(2131747437, null), null);
                        launchActivity.F0(alertDialog$Builder2);
                    }
                    try {
                        xb6Var.run();
                        break;
                    } catch (Exception e4) {
                        pj4.g(e4, true);
                        return;
                    }
                }
                break;
            case 12:
                LaunchActivity launchActivity5 = (LaunchActivity) obj5;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                TLObject tLObject7 = (TLObject) obj6;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj2;
                xb6 xb6Var3 = (xb6) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.G1;
                if (tL_error4 != null) {
                    boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error4.text);
                    ArrayList arrayList7 = launchActivity5.h0;
                    if (equalsIgnoreCase) {
                        b0 = d51.b0((e) y40.g(1, arrayList7));
                        i = 2131747001;
                    } else {
                        b0 = d51.b0((e) y40.g(1, arrayList7));
                        i = 2131747002;
                    }
                    cyb.v(null, i, b0, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject7 instanceof TLRPC.TL_payments_paymentFormStars) {
                        nla nlaVar = launchActivity5.b1;
                        launchActivity5.b1 = null;
                        afb.v(launchActivity5.S, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject7, new rb6(xb6Var3, c2 == true ? 1 : 0), new ac6(nlaVar, b2));
                        break;
                    } else {
                        if (tLObject7 instanceof TLRPC.PaymentForm) {
                            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject7;
                            ep7.s1(i3).k4(paymentForm.users, false);
                            pVar = new p(paymentForm, null, str12, launchActivity5.N().getLastFragment());
                        } else {
                            pVar = tLObject7 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject7) : null;
                        }
                        if (pVar != null) {
                            nla nlaVar2 = launchActivity5.b1;
                            if (nlaVar2 != null) {
                                launchActivity5.b1 = null;
                                pVar.d1 = new bc6(nlaVar2, b2);
                            }
                            launchActivity5.t0(pVar);
                        }
                    }
                }
                try {
                    xb6Var3.run();
                    break;
                } catch (Exception e5) {
                    pj4.g(e5, true);
                    return;
                }
            case 13:
                dt6 dt6Var = (dt6) obj5;
                String str14 = (String) obj3;
                bk0 bk0Var = (bk0) obj4;
                List list = (List) obj6;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                ut6 ut6Var = dt6Var.w;
                StringBuilder p = wz8.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(yj0.i(bk0Var.a));
                pj4.b(p.toString());
                int i7 = bk0Var.a;
                if (i7 != 0) {
                    dt6Var.e = "BILLING_".concat(yj0.i(i7));
                    new d51(ut6Var.d0, null).H(R.raw.error, on6.a0(null, null, 2131743400, yj0.i(bk0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    n49 n49Var = (n49) list.get(0);
                    j49 a = n49Var.a();
                    TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = new TLRPC.TL_inputStorePaymentAuthCode();
                    tL_inputStorePaymentAuthCode.currency = a.c;
                    tL_inputStorePaymentAuthCode.amount = (long) (Math.pow(10.0d, yj0.h().g(tL_inputStorePaymentAuthCode.currency)) * (a.b / 1000000.0d));
                    tL_inputStorePaymentAuthCode.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    tL_inputStorePaymentAuthCode.phone_number = str16;
                    int i8 = this.d;
                    tL_inputStorePaymentAuthCode.premium_days = i8;
                    StringBuilder p2 = wz8.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(tL_inputStorePaymentAuthCode.currency);
                    p2.append(" amount=");
                    p2.append(tL_inputStorePaymentAuthCode.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    pj4.b(p2.toString());
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentAuthCode;
                    i2 = ((e) ut6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_payments_canPurchaseStore, new za1(dt6Var, a, i8, n49Var, tL_inputStorePaymentAuthCode, str14, tL_payments_canPurchaseStore, (byte) 3), 10);
                    break;
                } else {
                    dt6Var.e = "PRODUCT_NOT_FOUND";
                    new d51(ut6Var.d0, null).H(R.raw.error, on6.a0(null, null, 2131743400, "PRODUCT_NOT_FOUND"));
                    break;
                }
                break;
            case 14:
                ArrayList arrayList8 = (ArrayList) obj4;
                cu6 cu6Var = (cu6) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject8 = (TLObject) obj6;
                ep7 ep7Var2 = (ep7) obj;
                pd7 pd7Var = ((ld7) obj5).h;
                if (pd7Var.n0 != 0 && i3 == pd7Var.m0 && pd7Var.H != null && pd7Var.y != null) {
                    pd7Var.W(cu6Var, arrayList8, false);
                    if (tL_error5 == null) {
                        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject8;
                        ep7Var2.k4(tL_channels_channelParticipants.users, false);
                        ep7Var2.d4(tL_channels_channelParticipants.chats, false);
                        pd7Var.y.isEmpty();
                        if (!tL_channels_channelParticipants.participants.isEmpty()) {
                            long e6 = ztc.h(pd7Var.f).e();
                            for (int i9 = 0; i9 < tL_channels_channelParticipants.participants.size(); i9++) {
                                long C1 = ug7.C1(tL_channels_channelParticipants.participants.get(i9).peer);
                                if (pd7Var.H.h(C1) < 0 && ((C1 != 0 || pd7Var.H.h(e6) < 0) && (pd7Var.o0 || (C1 != e6 && C1 != 0)))) {
                                    if (C1 < 0) {
                                        TLRPC.Chat M03 = ep7Var2.M0(Long.valueOf(-C1));
                                        if (M03 == null) {
                                            break;
                                        } else {
                                            pd7Var.y.add(M03);
                                        }
                                    } else {
                                        TLRPC.User X1 = ep7Var2.X1(Long.valueOf(C1));
                                        if (X1 == null) {
                                            break;
                                        } else {
                                            pd7Var.y.add(X1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    pd7Var.f();
                    pd7Var.Z.a(!pd7Var.y.isEmpty());
                }
                pd7Var.n0 = 0;
                break;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) obj5;
                View view = (View) obj4;
                String str17 = (String) obj3;
                boolean[] zArr3 = (boolean[]) obj6;
                String[] strArr = (String[]) obj2;
                String str18 = (String) obj;
                RectF rectF = ProfileActivity.v7;
                if (profileActivity.getParentActivity() != null) {
                    y56 K = y56.K(profileActivity, view);
                    K.Z(profileActivity.a.b1(view, false));
                    K.w = false;
                    K.b(R.drawable.msg_copy, on6.M0(2131751726, null), new e59(profileActivity, str17, i3, b2), false);
                    K.l(R.drawable.msg_translate, on6.M0(2131743478, null), new y49((Object) profileActivity, (Object) strArr, (Object) str18, (Object) str17, false, (byte) 2), zArr3[0]);
                    K.c0();
                    break;
                }
                break;
            case 16:
                StringBuilder sb2 = new StringBuilder();
                ny6.v(sb2, ep7.s1(i3).S2, "/", (String) obj3, "/c/");
                sb2.append(((TL_stars.TL_starGiftCollection) obj4).collection_id);
                String sb3 = sb2.toString();
                new p99((mxa) obj5, (Context) obj6, sb3, sb3, (f6c) obj2, (e) obj).show();
                break;
            case 17:
                noa noaVar = (noa) obj5;
                TLObject tLObject9 = (TLObject) obj6;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj4;
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) obj2;
                zna znaVar = (zna) obj;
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
                    TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) znaVar.c;
                    if (i3 >= 0 && i3 < tL_messages_sendMultiMedia.multi_media.size()) {
                        tL_messages_sendMultiMedia.multi_media.get(i3).media = tL_inputMediaUploadedPhoto;
                    }
                    ArrayList arrayList9 = znaVar.A;
                    if (arrayList9 != null && i3 >= 0 && i3 < arrayList9.size()) {
                        znaVar.A.set(i3, tL_inputMediaUploadedPhoto);
                    }
                    znaVar.j = null;
                    znaVar.i = null;
                    HashMap hashMap = znaVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    noaVar.z0(znaVar, tL_inputMediaUploadedPhoto, null, str19);
                    break;
                } else {
                    znaVar.c();
                    break;
                }
                break;
            case 18:
                TLObject tLObject10 = (TLObject) obj6;
                TLRPC.Document document2 = (TLRPC.Document) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = (TLRPC.TL_stickers_addStickerToSet) obj;
                ((ee) obj5).dismiss();
                if (tLObject10 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject10;
                    l47.d0(i3).M1(tL_messages_stickerSet, true);
                    if (!l47.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                        l47.d0(i3).i2(null, tLObject10, 2, null, false, false);
                    }
                    cm.g3(new gab((Object) tLObject10, (Object) document2, (byte) 15), 250L);
                    break;
                } else if (tL_error6 != null) {
                    if (mk4.r(tL_error6.text)) {
                        mk4.n(i3).u(new Object[]{tL_stickers_addStickerToSet}, obj2);
                        break;
                    } else {
                        d51.e0(tL_error6);
                        break;
                    }
                }
                break;
            case 19:
                long[] jArr = (long[]) obj3;
                try {
                    ((float[][]) obj4)[i3] = ppb.c((npb) obj6, jArr[i3] - 200, jArr[i3 + 1], ((long[][]) obj2)[i3], (ppb) obj5, (AtomicBoolean) obj);
                    break;
                } catch (Throwable th) {
                    pj4.e("Dictation: captions: can't hear the video", th);
                    return;
                }
            default:
                TLObject tLObject11 = (TLObject) obj6;
                Context context5 = (Context) obj5;
                jz0 jz0Var = (jz0) obj4;
                String str20 = (String) obj3;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) obj2;
                f6c f6cVar3 = (f6c) obj;
                ArrayList arrayList10 = new ArrayList();
                if (tLObject11 instanceof Vector) {
                    ArrayList<T> arrayList11 = ((Vector) tLObject11).objects;
                    int size = arrayList11.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj7 = arrayList11.get(i10);
                        i10++;
                        if (obj7 instanceof TLRPC.User) {
                            arrayList10.add((TLRPC.User) obj7);
                        }
                    }
                }
                int i11 = this.d;
                ep7.s1(i11).k4(arrayList10, false);
                bvc.i(new yuc(context5, i11, jz0Var, str20, tL_collectibleInfo, arrayList10, f6cVar3));
                break;
        }
    }

    public /* synthetic */ ru(ee eeVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = eeVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tL_stickers_addStickerToSet;
    }

    public /* synthetic */ ru(nx0 nx0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, ix0 ix0Var, kx0 kx0Var) {
        this.a = (byte) 1;
        this.e = nx0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = ix0Var;
        this.n = kx0Var;
    }

    public /* synthetic */ ru(dt6 dt6Var, String str, bk0 bk0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = dt6Var;
        this.b = str;
        this.f = bk0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ ru(ld7 ld7Var, int i, ArrayList arrayList, cu6 cu6Var, TLRPC.TL_error tL_error, TLObject tLObject, ep7 ep7Var) {
        this.a = (byte) 14;
        this.e = ld7Var;
        this.d = i;
        this.f = arrayList;
        this.b = cu6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = ep7Var;
    }

    public /* synthetic */ ru(r18 r18Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = r18Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ ru(mxa mxaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, f6c f6cVar, e eVar) {
        this.a = (byte) 16;
        this.e = mxaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = f6cVar;
        this.n = eVar;
    }

    public /* synthetic */ ru(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ ru(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ ru(TLObject tLObject, int i, Context context, jz0 jz0Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, f6c f6cVar) {
        this.a = (byte) 20;
        this.c = tLObject;
        this.d = i;
        this.e = context;
        this.f = jz0Var;
        this.b = str;
        this.h = tL_collectibleInfo;
        this.n = f6cVar;
    }

    public /* synthetic */ ru(TLObject tLObject, ee eeVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, f6c f6cVar, mn5 mn5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = eeVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = f6cVar;
        this.n = mn5Var;
    }

    public /* synthetic */ ru(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, hq1 hq1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = hq1Var;
    }

    public /* synthetic */ ru(c cVar, t8d t8dVar, ha5 ha5Var, ArrayList arrayList, ArrayList arrayList2, int i, m8d m8dVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = t8dVar;
        this.c = ha5Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = m8dVar;
    }

    public /* synthetic */ ru(LaunchActivity launchActivity, TLObject tLObject, int i, bp3 bp3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = bp3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public /* synthetic */ ru(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, ee eeVar, xb6 xb6Var, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = eeVar;
        this.n = xb6Var;
        this.b = str;
    }

    public /* synthetic */ ru(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, xb6 xb6Var, int i, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = xb6Var;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ ru(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
