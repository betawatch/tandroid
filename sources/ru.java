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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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

    public /* synthetic */ ru(ie ieVar, l11 l11Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = ieVar;
        this.f = l11Var;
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
        kg8 kg8Var;
        String h;
        JSONObject jSONObject;
        TL_wallet.tonConnectSession tonconnectsession;
        JSONObject put;
        p pVar;
        d41 b0;
        int i;
        hi5 hi5Var;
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
                vu vuVar = (vu) obj4;
                TLObject tLObject = (TLObject) obj5;
                String str = (String) obj3;
                pu puVar = (pu) obj2;
                TLRPC.TL_messages_getWebPage tL_messages_getWebPage = (TLRPC.TL_messages_getWebPage) obj;
                if (oVar.H0 != 0 && i3 == oVar.J0) {
                    if (vuVar != null) {
                        vuVar.b();
                    }
                    oVar.H0 = 0;
                    oVar.Z(false);
                    if (oVar.W) {
                        if (tLObject instanceof TLRPC.TL_messages_webPage) {
                            TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                            ye7.t1(oVar.Y).k4(tL_messages_webPage.users, false);
                            ye7.t1(oVar.Y).d4(tL_messages_webPage.chats, false);
                            TLRPC.WebPage webPage = tL_messages_webPage.webpage;
                            if (webPage == null || !(webPage.cached_page instanceof TL_iv.TL_page)) {
                                if (!((Boolean) puVar.run()).booleanValue()) {
                                    if (ye7.t1(oVar.Y).U2(tL_messages_getWebPage.url)) {
                                        oVar.d(1, tL_messages_getWebPage.url);
                                        break;
                                    } else {
                                        m11.u(oVar.M, tL_messages_getWebPage.url);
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
                                if (ye7.t1(oVar.Y).U2(tL_messages_getWebPage.url)) {
                                    oVar.d(1, tL_messages_getWebPage.url);
                                    break;
                                } else {
                                    m11.u(oVar.M, tL_messages_getWebPage.url);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                qw0 qw0Var = (qw0) obj6;
                String str2 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                mw0 mw0Var = (mw0) obj2;
                ow0 ow0Var = (ow0) obj;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("req_id", str2);
                    if (tLObject2 instanceof TLRPC.TL_dataJSON) {
                        jSONObject2.put("result", new JSONTokener(((TLRPC.TL_dataJSON) tLObject2).data).nextValue());
                    } else if (tL_error != null) {
                        jSONObject2.put("error", tL_error.text);
                    }
                    qw0.t(i3, mw0Var, ow0Var, "custom_method_invoked", jSONObject2);
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    qw0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj5;
                ie ieVar = (ie) obj6;
                Context context = (Context) obj4;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) obj3;
                wqb wqbVar = (wqb) obj2;
                ae5 ae5Var = (ae5) obj;
                if (tLObject3 instanceof TL_phone.exportedGroupCallInvite) {
                    ieVar.dismiss();
                    ka1.m0(context, this.d, exportgroupcallinvite.call, ((TL_phone.exportedGroupCallInvite) tLObject3).link, wqbVar, true, true);
                } else {
                    ieVar.dismiss();
                }
                hm.c3(ae5Var);
                break;
            case 3:
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) obj6;
                TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                togglegroupcallsettings.call = inputGroupCall;
                togglegroupcallsettings.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(togglegroupcallsettings, new w91(i4, inputGroupCall, (String[]) obj4, (FrameLayout) obj5, (n86) obj3, (my0) obj2, (wqb) obj));
                break;
            case 4:
                c cVar2 = (c) obj6;
                xqc xqcVar = (xqc) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                rqc rqcVar = (rqc) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                kg8 a6 = chatActivityEnterView.E3.a6(xqcVar, (p15) obj5);
                if (a6 == null) {
                    hm.B2(xqcVar);
                    break;
                } else {
                    int J0 = chatActivityEnterView.J0(brb.E8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        tqc tqcVar = i5 < arrayList2.size() ? (tqc) arrayList2.get(i5) : null;
                        if (tqcVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            r53 r53Var = io3.J0;
                            a6.f(new k7(context2, charSequence, null, J0, z), 44, new ze((Object) rqcVar, i5, (byte) 22));
                            cVar = cVar2;
                            kg8Var = a6;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = tqcVar.a;
                            boolean z2 = i5 == i3;
                            r53 r53Var2 = io3.J0;
                            k7 k7Var = new k7(context3, charSequence2, str3, J0, z2);
                            a6.f(k7Var, 54, null);
                            cVar = cVar2;
                            kg8Var = a6;
                            k7Var.setOnClickListener(new jg((Object) cVar, (Object) tqcVar, J0, (Object) kg8Var, (byte) 2));
                        }
                        i5++;
                        a6 = kg8Var;
                        cVar2 = cVar;
                    }
                    kg8 kg8Var2 = a6;
                    kg8Var2.J = new zo1(xqcVar, (byte) 17);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    kg8Var2.F = iArr[1];
                    kg8Var2.H = hm.L(316.0f);
                    kg8Var2.k();
                    break;
                }
            case 5:
                TLObject tLObject4 = (TLObject) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                AtomicInteger atomicInteger = (AtomicInteger) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                oo1 oo1Var = (oo1) obj;
                if (((TLRPC.TL_error) obj6) == null && (tLObject4 instanceof TLRPC.TL_channels_channelParticipants)) {
                    arrayList3.set(i3, (TLRPC.TL_channels_channelParticipants) tLObject4);
                }
                atomicInteger.getAndIncrement();
                if (atomicInteger.get() == arrayList4.size()) {
                    oo1Var.run();
                    break;
                }
                break;
            case 6:
                s65 s65Var = (s65) obj6;
                o65 o65Var = (o65) obj4;
                String str4 = (String) obj3;
                v45 v45Var = (v45) obj2;
                rfc rfcVar = (rfc) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = o65Var.d;
                    tonconnectsession = o65Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj5);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(v45Var, tonconnectsession, o65Var.h, o65Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", o65Var.i).put("disconnect", i3 < 0 && "disconnect".equals(o65Var.e));
                } catch (Exception e2) {
                    h = s65.h("encrypt response", e2);
                    jSONObject = null;
                }
                if (!ye7.t1(s65Var.a).Y3.edit().putString(s65.k(tonconnectsession.id, o65Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                h = null;
                hm.c3(new my4((Object) s65Var, (Object) jSONObject, (Object) rfcVar, (Object) h, (Object) o65Var, (byte) 4));
                break;
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj6;
                Context context4 = (Context) obj4;
                TLRPC.User user = (TLRPC.User) obj5;
                JSONObject jSONObject4 = (JSONObject) obj3;
                wqb wqbVar2 = (wqb) obj2;
                d75 d75Var = (d75) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i6 = this.d;
                    org.telegram.ui.Wallet.c C = org.telegram.ui.Wallet.c.C(i6);
                    String x = C.x();
                    byte[] D = C.D();
                    if (x == null || D == null || C.b == null) {
                        d41.c0(nd6.M0(2131742558, null));
                        d75Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                s65.G(x, jSONObject5);
                                g75.c(context4, i6, user, jSONObject5, x, (byte[]) D.clone(), wqbVar2, d75Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                s65.I(jSONObject6, x, currentTime);
                                g75.d(context4, i6, user, new r65(jSONObject6), x, (byte[]) D.clone(), wqbVar2, d75Var);
                            }
                            break;
                        } catch (Exception e3) {
                            d41.c0(s65.h("widget call", e3));
                            d75Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                id5.a((ie) obj6, (l11) obj4, (TLObject) obj5, this.d, (Activity) obj3, (TLRPC.TL_inputGroupCallSlug) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLObject tLObject5 = (TLObject) obj5;
                l11 l11Var = (l11) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ye7 ye7Var = (ye7) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.C1;
                if (tLObject5 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject5;
                    ye7Var.j4(user2, false, false);
                    if (nec.D(user2)) {
                        if (l11Var != null) {
                            l11Var.b();
                        }
                        launchActivity2.m0(i3, user2.id, null);
                        break;
                    } else {
                        launchActivity2.X(i3, user2, str6, l11Var);
                        break;
                    }
                } else {
                    if (l11Var != null) {
                        l11Var.b();
                    }
                    StringBuilder sb = new StringBuilder("cant import contact token, err=");
                    sb.append(tL_error2 == null ? null : tL_error2.text);
                    fd4.d(sb.toString());
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        yqb.x(null, 2131747833, d41.b0(Q), null);
                        break;
                    }
                }
                break;
            case 10:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                bl3 bl3Var = (bl3) obj4;
                e eVar = (e) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.C1;
                if (((TLObject) obj5) instanceof TLRPC.TL_boolTrue) {
                    iu6.d0(i3).H0(false, true, new my4((Object) launchActivity3, (Object) bl3Var, (Object) eVar, (Object) user3, (Object) str8, (byte) 11));
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                TLObject tLObject6 = (TLObject) obj5;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj2;
                hi5 hi5Var2 = (hi5) obj;
                String str10 = (String) obj3;
                String str11 = LaunchActivity.C1;
                if (tL_error3 != null) {
                    boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error3.text);
                    ArrayList arrayList5 = launchActivity4.e0;
                    if (equalsIgnoreCase) {
                        b0 = d41.b0((e) b10.g(1, arrayList5));
                        i = 2131747090;
                    } else {
                        b0 = d41.b0((e) b10.g(1, arrayList5));
                        i = 2131747091;
                    }
                    yqb.x(null, i, b0, null);
                } else if (!launchActivity4.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        j7a j7aVar = launchActivity4.Y0;
                        launchActivity4.Y0 = null;
                        e0b.v(launchActivity4.P, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new y16(hi5Var2, c == true ? 1 : 0), new j26(j7aVar, b2));
                        break;
                    } else {
                        if (tLObject6 instanceof TLRPC.PaymentForm) {
                            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                            ye7.t1(i3).k4(paymentForm.users, false);
                            pVar = new p(paymentForm, null, str10, launchActivity4.N().getLastFragment());
                        } else {
                            pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                        }
                        if (pVar != null) {
                            j7a j7aVar2 = launchActivity4.Y0;
                            if (j7aVar2 != null) {
                                launchActivity4.Y0 = null;
                                pVar.a1 = new k26(j7aVar2, b2);
                            }
                            launchActivity4.t0(pVar);
                        }
                    }
                }
                try {
                    hi5Var2.run();
                    break;
                } catch (Exception e4) {
                    fd4.g(e4, true);
                    return;
                }
            case 12:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                TLObject tLObject7 = (TLObject) obj5;
                ie ieVar2 = (ie) obj2;
                hi5 hi5Var3 = (hi5) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.C1;
                ArrayList arrayList6 = launchActivity5.e0;
                if (!launchActivity5.isFinishing()) {
                    if (tL_error4 != null) {
                        hi5Var = hi5Var3;
                        launchActivity = launchActivity5;
                        if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.S() != null) {
                            ht2.v(null, 2131748874, d41.b0(LaunchActivity.S()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M0 = nd6.M0(R.string.AppName, null);
                        ie ieVar3 = alertDialog$Builder.a;
                        ieVar3.S = M0;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                        launchActivity.F0(alertDialog$Builder);
                    } else if (launchActivity5.p0 != null) {
                        TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject7;
                        TLRPC.Chat chat = chatInvite.chat;
                        if (chat != null) {
                            if (de2.l0(chat)) {
                                TLRPC.Chat chat2 = chatInvite.chat;
                                if (!chat2.kicked) {
                                    if (!de2.t0(chat2)) {
                                        if (!(chatInvite instanceof TLRPC.TL_chatInvitePeek)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            ye7.t1(i3).b4(chatInvite.chat, false);
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(chatInvite.chat);
                            nh7.a0(i3).n1(null, arrayList7, false, true);
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatInvite.chat.id);
                            if (arrayList6.isEmpty() || ye7.t1(i3).C(bundle, (e) b10.g(1, arrayList6), null, null)) {
                                boolean[] zArr2 = new boolean[1];
                                ieVar2.setOnCancelListener(new ap1(zArr2, c2 == true ? 1 : 0));
                                if (!chatInvite.chat.forum) {
                                    ye7.t1(i3).r0(-chatInvite.chat.id, 0, new s36(launchActivity5, hi5Var3, zArr2, bundle, chatInvite));
                                    break;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", chatInvite.chat.id);
                                    launchActivity5.t0(u2c.G0(launchActivity5, bundle2));
                                }
                            }
                            hi5Var = hi5Var3;
                        }
                        hi5Var = hi5Var3;
                        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                        if (tL_starsSubscriptionPricing == null || chatInvite.can_refulfill_subscription) {
                            e eVar2 = (e) b10.g(1, arrayList6);
                            eVar2.showDialog(new fy5(launchActivity5, chatInvite, str12, eVar2, eVar2 instanceof zv1 ? ((zv1) eVar2).Ca : null));
                        } else {
                            long j = tL_starsSubscriptionPricing.amount;
                            ye7.t1(i3).b4(chatInvite.chat, false);
                            e0b.v(launchActivity5.P, false).i0(str12, chatInvite, new jz((Object) launchActivity5, j, (byte) 3));
                        }
                    } else {
                        hi5Var = hi5Var3;
                        launchActivity = launchActivity5;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity);
                        String M02 = nd6.M0(R.string.AppName, null);
                        ie ieVar32 = alertDialog$Builder2.a;
                        ieVar32.S = M02;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                            ieVar32.U = nd6.M0(2131750615, null);
                        } else if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED")) {
                            ieVar32.S = nd6.M0(2131750808, null);
                            ieVar32.U = nd6.M0(2131748874, null);
                        } else {
                            ieVar32.U = nd6.M0(2131748797, null);
                        }
                        alertDialog$Builder2.j(nd6.M0(2131747526, null), null);
                        launchActivity.F0(alertDialog$Builder2);
                    }
                    try {
                        hi5Var.run();
                        break;
                    } catch (Exception e5) {
                        fd4.g(e5, true);
                        return;
                    }
                }
                break;
            case 13:
                bj6 bj6Var = (bj6) obj6;
                String str14 = (String) obj3;
                gj0 gj0Var = (gj0) obj4;
                List list = (List) obj5;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                rj6 rj6Var = bj6Var.w;
                StringBuilder p = um8.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(dj0.i(gj0Var.a));
                fd4.b(p.toString());
                int i7 = gj0Var.a;
                if (i7 != 0) {
                    bj6Var.e = "BILLING_".concat(dj0.i(i7));
                    new d41(rj6Var.a0, null).H(R.raw.error, nd6.a0(null, null, 2131743501, dj0.i(gj0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    kr8 kr8Var = (kr8) list.get(0);
                    hr8 a = kr8Var.a();
                    TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = new TLRPC.TL_inputStorePaymentAuthCode();
                    tL_inputStorePaymentAuthCode.currency = a.c;
                    tL_inputStorePaymentAuthCode.amount = (long) (Math.pow(10.0d, dj0.h().g(tL_inputStorePaymentAuthCode.currency)) * (a.b / 1000000.0d));
                    tL_inputStorePaymentAuthCode.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    tL_inputStorePaymentAuthCode.phone_number = str16;
                    int i8 = this.d;
                    tL_inputStorePaymentAuthCode.premium_days = i8;
                    StringBuilder p2 = um8.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(tL_inputStorePaymentAuthCode.currency);
                    p2.append(" amount=");
                    p2.append(tL_inputStorePaymentAuthCode.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    fd4.b(p2.toString());
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentAuthCode;
                    i2 = ((e) rj6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_payments_canPurchaseStore, new w91(bj6Var, a, i8, kr8Var, tL_inputStorePaymentAuthCode, str14, tL_payments_canPurchaseStore, (byte) 3), 10);
                    break;
                } else {
                    bj6Var.e = "PRODUCT_NOT_FOUND";
                    new d41(rj6Var.a0, null).H(R.raw.error, nd6.a0(null, null, 2131743501, "PRODUCT_NOT_FOUND"));
                    break;
                }
            case 14:
                ArrayList arrayList8 = (ArrayList) obj4;
                zj6 zj6Var = (zj6) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject8 = (TLObject) obj5;
                ye7 ye7Var2 = (ye7) obj;
                p37 p37Var = ((l37) obj6).h;
                if (p37Var.k0 != 0 && i3 == p37Var.j0 && p37Var.E != null && p37Var.y != null) {
                    p37Var.W(zj6Var, arrayList8, false);
                    if (tL_error5 == null) {
                        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject8;
                        ye7Var2.k4(tL_channels_channelParticipants.users, false);
                        ye7Var2.d4(tL_channels_channelParticipants.chats, false);
                        p37Var.y.isEmpty();
                        if (!tL_channels_channelParticipants.participants.isEmpty()) {
                            long e6 = aec.h(p37Var.f).e();
                            for (int i9 = 0; i9 < tL_channels_channelParticipants.participants.size(); i9++) {
                                long B1 = s67.B1(tL_channels_channelParticipants.participants.get(i9).peer);
                                if (p37Var.E.h(B1) < 0 && ((B1 != 0 || p37Var.E.h(e6) < 0) && (p37Var.l0 || (B1 != e6 && B1 != 0)))) {
                                    if (B1 < 0) {
                                        TLRPC.Chat N0 = ye7Var2.N0(Long.valueOf(-B1));
                                        if (N0 == null) {
                                            break;
                                        } else {
                                            p37Var.y.add(N0);
                                        }
                                    } else {
                                        TLRPC.User Y1 = ye7Var2.Y1(Long.valueOf(B1));
                                        if (Y1 == null) {
                                            break;
                                        } else {
                                            p37Var.y.add(Y1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    p37Var.f();
                    p37Var.W.a(!p37Var.y.isEmpty());
                }
                p37Var.k0 = 0;
                break;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) obj6;
                View view = (View) obj4;
                String str17 = (String) obj3;
                boolean[] zArr3 = (boolean[]) obj5;
                String[] strArr = (String[]) obj2;
                String str18 = (String) obj;
                RectF rectF = ProfileActivity.e7;
                if (profileActivity.getParentActivity() != null) {
                    bw5 I = bw5.I(profileActivity, view);
                    I.X(profileActivity.a.X0(view, false));
                    I.w = false;
                    I.b(R.drawable.msg_copy, nd6.M0(2131751700, null), new d85((Object) profileActivity, (Object) str17, i3, (byte) 26), false);
                    I.k(R.drawable.msg_translate, nd6.M0(2131743579, null), new l07(profileActivity, strArr, str18, str17, (byte) 29), zArr3[0]);
                    I.a0();
                    break;
                }
                break;
            case 16:
                StringBuilder sb2 = new StringBuilder();
                ow6.u(sb2, ye7.t1(i3).N2, "/", (String) obj3, "/c/");
                sb2.append(((TL_stars.TL_starGiftCollection) obj4).collection_id);
                String sb3 = sb2.toString();
                new dw8((xia) obj6, (Context) obj5, sb3, sb3, (wqb) obj2, (e) obj).show();
                break;
            case 17:
                jaa jaaVar = (jaa) obj6;
                TLObject tLObject9 = (TLObject) obj5;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj4;
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) obj2;
                v9a v9aVar = (v9a) obj;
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
                    TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) v9aVar.c;
                    if (i3 >= 0 && i3 < tL_messages_sendMultiMedia.multi_media.size()) {
                        tL_messages_sendMultiMedia.multi_media.get(i3).media = tL_inputMediaUploadedPhoto;
                    }
                    ArrayList arrayList9 = v9aVar.A;
                    if (arrayList9 != null && i3 >= 0 && i3 < arrayList9.size()) {
                        v9aVar.A.set(i3, tL_inputMediaUploadedPhoto);
                    }
                    v9aVar.j = null;
                    v9aVar.i = null;
                    HashMap hashMap = v9aVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    jaaVar.z0(v9aVar, tL_inputMediaUploadedPhoto, null, str19);
                    break;
                } else {
                    v9aVar.c();
                    break;
                }
                break;
            default:
                TLObject tLObject10 = (TLObject) obj5;
                TLRPC.Document document2 = (TLRPC.Document) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = (TLRPC.TL_stickers_addStickerToSet) obj;
                ((ie) obj6).dismiss();
                if (tLObject10 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject10;
                    iu6.d0(i3).M1(tL_messages_stickerSet, true);
                    if (!iu6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                        iu6.d0(i3).i2(null, tLObject10, 2, null, false, false);
                    }
                    hm.d3(new e5b(tLObject10, document2, (byte) 4), 250L);
                    break;
                } else if (tL_error6 != null) {
                    if (ae4.r(tL_error6.text)) {
                        ae4.n(i3).u(new Object[]{tL_stickers_addStickerToSet}, obj2);
                        break;
                    } else {
                        d41.e0(tL_error6);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ru(ie ieVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = ieVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tL_stickers_addStickerToSet;
    }

    public /* synthetic */ ru(qw0 qw0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, mw0 mw0Var, ow0 ow0Var) {
        this.a = (byte) 1;
        this.e = qw0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = mw0Var;
        this.n = ow0Var;
    }

    public /* synthetic */ ru(bj6 bj6Var, String str, gj0 gj0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = bj6Var;
        this.b = str;
        this.f = gj0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ ru(l37 l37Var, int i, ArrayList arrayList, zj6 zj6Var, TLRPC.TL_error tL_error, TLObject tLObject, ye7 ye7Var) {
        this.a = (byte) 14;
        this.e = l37Var;
        this.d = i;
        this.f = arrayList;
        this.b = zj6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = ye7Var;
    }

    public /* synthetic */ ru(kp7 kp7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = kp7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ ru(xia xiaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, wqb wqbVar, e eVar) {
        this.a = (byte) 16;
        this.e = xiaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = wqbVar;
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

    public /* synthetic */ ru(TLObject tLObject, ie ieVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, wqb wqbVar, ae5 ae5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = ieVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = wqbVar;
        this.n = ae5Var;
    }

    public /* synthetic */ ru(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, oo1 oo1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = oo1Var;
    }

    public /* synthetic */ ru(c cVar, xqc xqcVar, p15 p15Var, ArrayList arrayList, ArrayList arrayList2, int i, rqc rqcVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = xqcVar;
        this.c = p15Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = rqcVar;
    }

    public /* synthetic */ ru(LaunchActivity launchActivity, TLObject tLObject, int i, bl3 bl3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = bl3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public /* synthetic */ ru(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, ie ieVar, hi5 hi5Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = ieVar;
        this.n = hi5Var;
        this.b = str;
    }

    public /* synthetic */ ru(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, hi5 hi5Var, int i, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = hi5Var;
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
