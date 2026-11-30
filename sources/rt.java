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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ rt(id idVar, m01 m01Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = idVar;
        this.f = m01Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x038d, code lost:
    
        if (r12.chat.has_geo != false) goto L112;
     */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0493  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        c cVar;
        jh8 jh8Var;
        String h;
        JSONObject jSONObject;
        TL_wallet.tonConnectSession tonconnectsession;
        JSONObject put;
        p pVar;
        e31 b0;
        int i;
        qi5 qi5Var;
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
                vt vtVar = (vt) obj4;
                TLObject tLObject = (TLObject) obj5;
                String str = (String) obj3;
                pt ptVar = (pt) obj2;
                TLRPC.TL_messages_getWebPage tL_messages_getWebPage = (TLRPC.TL_messages_getWebPage) obj;
                if (oVar.H0 != 0 && i3 == oVar.J0) {
                    if (vtVar != null) {
                        vtVar.b();
                    }
                    oVar.H0 = 0;
                    oVar.Z(false);
                    if (oVar.W) {
                        if (tLObject instanceof TLRPC.TL_messages_webPage) {
                            TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                            ef7.s1(oVar.Y).j4(tL_messages_webPage.users, false);
                            ef7.s1(oVar.Y).c4(tL_messages_webPage.chats, false);
                            TLRPC.WebPage webPage = tL_messages_webPage.webpage;
                            if (webPage == null || !(webPage.cached_page instanceof TL_iv.TL_page)) {
                                if (!((Boolean) ptVar.run()).booleanValue()) {
                                    if (ef7.s1(oVar.Y).T2(tL_messages_getWebPage.url)) {
                                        oVar.d(1, tL_messages_getWebPage.url);
                                        break;
                                    } else {
                                        n01.u(oVar.M, tL_messages_getWebPage.url);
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
                            if (!((Boolean) ptVar.run()).booleanValue()) {
                                if (ef7.s1(oVar.Y).T2(tL_messages_getWebPage.url)) {
                                    oVar.d(1, tL_messages_getWebPage.url);
                                    break;
                                } else {
                                    n01.u(oVar.M, tL_messages_getWebPage.url);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                rv0 rv0Var = (rv0) obj6;
                String str2 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                nv0 nv0Var = (nv0) obj2;
                pv0 pv0Var = (pv0) obj;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("req_id", str2);
                    if (tLObject2 instanceof TLRPC.TL_dataJSON) {
                        jSONObject2.put("result", new JSONTokener(((TLRPC.TL_dataJSON) tLObject2).data).nextValue());
                    } else if (tL_error != null) {
                        jSONObject2.put("error", tL_error.text);
                    }
                    rv0.t(i3, nv0Var, pv0Var, "custom_method_invoked", jSONObject2);
                    break;
                } catch (Exception e) {
                    ed4.g(e, true);
                    rv0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj5;
                id idVar = (id) obj6;
                Context context = (Context) obj4;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) obj3;
                trb trbVar = (trb) obj2;
                ie5 ie5Var = (ie5) obj;
                if (tLObject3 instanceof TL_phone.exportedGroupCallInvite) {
                    idVar.dismiss();
                    k91.l0(context, this.d, exportgroupcallinvite.call, ((TL_phone.exportedGroupCallInvite) tLObject3).link, trbVar, true, true);
                } else {
                    idVar.dismiss();
                }
                hl.d3(ie5Var);
                break;
            case 3:
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) obj6;
                TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                togglegroupcallsettings.call = inputGroupCall;
                togglegroupcallsettings.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(togglegroupcallsettings, new w81(i4, inputGroupCall, (String[]) obj4, (FrameLayout) obj5, (v86) obj3, (nx0) obj2, (trb) obj));
                break;
            case 4:
                c cVar2 = (c) obj6;
                xrc xrcVar = (xrc) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                rrc rrcVar = (rrc) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                jh8 Z5 = chatActivityEnterView.E3.Z5(xrcVar, (o15) obj5);
                if (Z5 == null) {
                    hl.C2(xrcVar);
                    break;
                } else {
                    int J0 = chatActivityEnterView.J0(xrb.E8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        trc trcVar = i5 < arrayList2.size() ? (trc) arrayList2.get(i5) : null;
                        if (trcVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            v43 v43Var = on3.J0;
                            Z5.e(new k7(context2, charSequence, null, J0, z), 44, new zd((Object) rrcVar, i5, (byte) 22));
                            cVar = cVar2;
                            jh8Var = Z5;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = trcVar.a;
                            boolean z2 = i5 == i3;
                            v43 v43Var2 = on3.J0;
                            k7 k7Var = new k7(context3, charSequence2, str3, J0, z2);
                            Z5.e(k7Var, 54, null);
                            cVar = cVar2;
                            jh8Var = Z5;
                            k7Var.setOnClickListener(new jf((Object) cVar, (Object) trcVar, J0, (Object) jh8Var, (byte) 2));
                        }
                        i5++;
                        Z5 = jh8Var;
                        cVar2 = cVar;
                    }
                    jh8 jh8Var2 = Z5;
                    jh8Var2.J = new io1(xrcVar, (byte) 15);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    jh8Var2.F = iArr[1];
                    jh8Var2.H = hl.M(316.0f);
                    jh8Var2.j();
                    break;
                }
            case 5:
                TLObject tLObject4 = (TLObject) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                AtomicInteger atomicInteger = (AtomicInteger) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                qn1 qn1Var = (qn1) obj;
                if (((TLRPC.TL_error) obj6) == null && (tLObject4 instanceof TLRPC.TL_channels_channelParticipants)) {
                    arrayList3.set(i3, (TLRPC.TL_channels_channelParticipants) tLObject4);
                }
                atomicInteger.getAndIncrement();
                if (atomicInteger.get() == arrayList4.size()) {
                    qn1Var.run();
                    break;
                }
                break;
            case 6:
                a75 a75Var = (a75) obj6;
                w65 w65Var = (w65) obj4;
                String str4 = (String) obj3;
                u45 u45Var = (u45) obj2;
                ngc ngcVar = (ngc) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = w65Var.d;
                    tonconnectsession = w65Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj5);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(u45Var, tonconnectsession, w65Var.h, w65Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", w65Var.i).put("disconnect", i3 < 0 && "disconnect".equals(w65Var.e));
                } catch (Exception e2) {
                    h = a75.h("encrypt response", e2);
                    jSONObject = null;
                }
                if (!ef7.s1(a75Var.a).Y3.edit().putString(a75.k(tonconnectsession.id, w65Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                h = null;
                hl.d3(new ly4((Object) a75Var, (Object) jSONObject, (Object) ngcVar, (Object) h, (Object) w65Var, (byte) 4));
                break;
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj6;
                Context context4 = (Context) obj4;
                TLRPC.User user = (TLRPC.User) obj5;
                JSONObject jSONObject4 = (JSONObject) obj3;
                trb trbVar2 = (trb) obj2;
                l75 l75Var = (l75) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i6 = this.d;
                    org.telegram.ui.Wallet.c D = org.telegram.ui.Wallet.c.D(i6);
                    String y = D.y();
                    byte[] E = D.E();
                    if (y == null || E == null || D.b == null) {
                        e31.c0(xd6.M0(2131742509, null));
                        l75Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                a75.G(y, jSONObject5);
                                o75.c(context4, i6, user, jSONObject5, y, (byte[]) E.clone(), trbVar2, l75Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                a75.I(jSONObject6, y, currentTime);
                                o75.d(context4, i6, user, new z65(jSONObject6), y, (byte[]) E.clone(), trbVar2, l75Var);
                            }
                            break;
                        } catch (Exception e3) {
                            e31.c0(a75.h("widget call", e3));
                            l75Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                qd5.a((id) obj6, (m01) obj4, (TLObject) obj5, this.d, (Activity) obj3, (TLRPC.TL_inputGroupCallSlug) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLObject tLObject5 = (TLObject) obj5;
                m01 m01Var = (m01) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ef7 ef7Var = (ef7) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.C1;
                if (tLObject5 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject5;
                    ef7Var.i4(user2, false, false);
                    if (jfc.D(user2)) {
                        if (m01Var != null) {
                            m01Var.b();
                        }
                        launchActivity2.m0(i3, user2.id, null);
                        break;
                    } else {
                        launchActivity2.X(i3, user2, str6, m01Var);
                        break;
                    }
                } else {
                    if (m01Var != null) {
                        m01Var.b();
                    }
                    StringBuilder sb = new StringBuilder("cant import contact token, err=");
                    sb.append(tL_error2 == null ? null : tL_error2.text);
                    ed4.d(sb.toString());
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        irb.y(null, 2131747857, e31.b0(Q), null);
                        break;
                    }
                }
                break;
            case 10:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                gk3 gk3Var = (gk3) obj4;
                e eVar = (e) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.C1;
                if (((TLObject) obj5) instanceof TLRPC.TL_boolTrue) {
                    qu6.d0(i3).H0(false, true, new ly4((Object) launchActivity3, (Object) gk3Var, (Object) eVar, (Object) user3, (Object) str8, (byte) 11));
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                TLObject tLObject6 = (TLObject) obj5;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj2;
                qi5 qi5Var2 = (qi5) obj;
                String str10 = (String) obj3;
                String str11 = LaunchActivity.C1;
                if (tL_error3 != null) {
                    boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error3.text);
                    ArrayList arrayList5 = launchActivity4.e0;
                    if (equalsIgnoreCase) {
                        b0 = e31.b0((e) b00.g(1, arrayList5));
                        i = 2131747114;
                    } else {
                        b0 = e31.b0((e) b00.g(1, arrayList5));
                        i = 2131747115;
                    }
                    irb.y(null, i, b0, null);
                } else if (!launchActivity4.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        j8a j8aVar = launchActivity4.Y0;
                        launchActivity4.Y0 = null;
                        e1b.v(launchActivity4.P, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new g26(qi5Var2, c == true ? 1 : 0), new r26(j8aVar, b2));
                        break;
                    } else {
                        if (tLObject6 instanceof TLRPC.PaymentForm) {
                            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                            ef7.s1(i3).j4(paymentForm.users, false);
                            pVar = new p(paymentForm, null, str10, launchActivity4.N().getLastFragment());
                        } else {
                            pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                        }
                        if (pVar != null) {
                            j8a j8aVar2 = launchActivity4.Y0;
                            if (j8aVar2 != null) {
                                launchActivity4.Y0 = null;
                                pVar.a1 = new s26(j8aVar2, b2);
                            }
                            launchActivity4.t0(pVar);
                        }
                    }
                }
                try {
                    qi5Var2.run();
                    break;
                } catch (Exception e4) {
                    ed4.g(e4, true);
                    return;
                }
            case 12:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                TLObject tLObject7 = (TLObject) obj5;
                id idVar2 = (id) obj2;
                qi5 qi5Var3 = (qi5) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.C1;
                ArrayList arrayList6 = launchActivity5.e0;
                if (!launchActivity5.isFinishing()) {
                    if (tL_error4 != null) {
                        qi5Var = qi5Var3;
                        launchActivity = launchActivity5;
                        if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.S() != null) {
                            ls2.u(null, 2131748898, e31.b0(LaunchActivity.S()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M0 = xd6.M0(R.string.AppName, null);
                        id idVar3 = alertDialog$Builder.a;
                        idVar3.S = M0;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                        launchActivity.F0(alertDialog$Builder);
                    } else if (launchActivity5.p0 != null) {
                        TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject7;
                        TLRPC.Chat chat = chatInvite.chat;
                        if (chat != null) {
                            if (gd2.l0(chat)) {
                                TLRPC.Chat chat2 = chatInvite.chat;
                                if (!chat2.kicked) {
                                    if (!gd2.t0(chat2)) {
                                        if (!(chatInvite instanceof TLRPC.TL_chatInvitePeek)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            ef7.s1(i3).a4(chatInvite.chat, false);
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(chatInvite.chat);
                            uh7.a0(i3).n1(null, arrayList7, false, true);
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatInvite.chat.id);
                            if (arrayList6.isEmpty() || ef7.s1(i3).C(bundle, (e) b00.g(1, arrayList6), null, null)) {
                                boolean[] zArr2 = new boolean[1];
                                idVar2.setOnCancelListener(new bo1(zArr2, c2 == true ? 1 : 0));
                                if (!chatInvite.chat.forum) {
                                    ef7.s1(i3).r0(-chatInvite.chat.id, 0, new a46(launchActivity5, qi5Var3, zArr2, bundle, chatInvite));
                                    break;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", chatInvite.chat.id);
                                    launchActivity5.t0(r3c.F0(launchActivity5, bundle2));
                                }
                            }
                            qi5Var = qi5Var3;
                        }
                        qi5Var = qi5Var3;
                        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                        if (tL_starsSubscriptionPricing == null || chatInvite.can_refulfill_subscription) {
                            e eVar2 = (e) b00.g(1, arrayList6);
                            eVar2.showDialog(new ny5(launchActivity5, chatInvite, str12, eVar2, eVar2 instanceof cv1 ? ((cv1) eVar2).Da : null));
                        } else {
                            long j = tL_starsSubscriptionPricing.amount;
                            ef7.s1(i3).a4(chatInvite.chat, false);
                            e1b.v(launchActivity5.P, false).i0(str12, chatInvite, new jy((Object) launchActivity5, j, (byte) 3));
                        }
                    } else {
                        qi5Var = qi5Var3;
                        launchActivity = launchActivity5;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity);
                        String M02 = xd6.M0(R.string.AppName, null);
                        id idVar32 = alertDialog$Builder2.a;
                        idVar32.S = M02;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                            idVar32.U = xd6.M0(2131750639, null);
                        } else if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED")) {
                            idVar32.S = xd6.M0(2131750832, null);
                            idVar32.U = xd6.M0(2131748898, null);
                        } else {
                            idVar32.U = xd6.M0(2131748821, null);
                        }
                        alertDialog$Builder2.j(xd6.M0(2131747550, null), null);
                        launchActivity.F0(alertDialog$Builder2);
                    }
                    try {
                        qi5Var.run();
                        break;
                    } catch (Exception e5) {
                        ed4.g(e5, true);
                        return;
                    }
                }
                break;
            case 13:
                jj6 jj6Var = (jj6) obj6;
                String str14 = (String) obj3;
                gi0 gi0Var = (gi0) obj4;
                List list = (List) obj5;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                ak6 ak6Var = jj6Var.w;
                StringBuilder p = tn8.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(di0.i(gi0Var.a));
                ed4.b(p.toString());
                int i7 = gi0Var.a;
                if (i7 != 0) {
                    jj6Var.e = "BILLING_".concat(di0.i(i7));
                    new e31(ak6Var.a0, null).H(R.raw.error, xd6.a0(null, null, 2131743525, di0.i(gi0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    ls8 ls8Var = (ls8) list.get(0);
                    is8 a = ls8Var.a();
                    TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = new TLRPC.TL_inputStorePaymentAuthCode();
                    tL_inputStorePaymentAuthCode.currency = a.c;
                    tL_inputStorePaymentAuthCode.amount = (long) (Math.pow(10.0d, di0.h().g(tL_inputStorePaymentAuthCode.currency)) * (a.b / 1000000.0d));
                    tL_inputStorePaymentAuthCode.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    tL_inputStorePaymentAuthCode.phone_number = str16;
                    int i8 = this.d;
                    tL_inputStorePaymentAuthCode.premium_days = i8;
                    StringBuilder p2 = tn8.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(tL_inputStorePaymentAuthCode.currency);
                    p2.append(" amount=");
                    p2.append(tL_inputStorePaymentAuthCode.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    ed4.b(p2.toString());
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentAuthCode;
                    i2 = ((e) ak6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_payments_canPurchaseStore, new w81(jj6Var, a, i8, ls8Var, tL_inputStorePaymentAuthCode, str14, tL_payments_canPurchaseStore, (byte) 3), 10);
                    break;
                } else {
                    jj6Var.e = "PRODUCT_NOT_FOUND";
                    new e31(ak6Var.a0, null).H(R.raw.error, xd6.a0(null, null, 2131743525, "PRODUCT_NOT_FOUND"));
                    break;
                }
                break;
            case 14:
                ArrayList arrayList8 = (ArrayList) obj4;
                ik6 ik6Var = (ik6) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject8 = (TLObject) obj5;
                ef7 ef7Var2 = (ef7) obj;
                x37 x37Var = ((t37) obj6).h;
                if (x37Var.k0 != 0 && i3 == x37Var.j0 && x37Var.E != null && x37Var.y != null) {
                    x37Var.W(ik6Var, arrayList8, false);
                    if (tL_error5 == null) {
                        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject8;
                        ef7Var2.j4(tL_channels_channelParticipants.users, false);
                        ef7Var2.c4(tL_channels_channelParticipants.chats, false);
                        x37Var.y.isEmpty();
                        if (!tL_channels_channelParticipants.participants.isEmpty()) {
                            long e6 = wec.h(x37Var.f).e();
                            for (int i9 = 0; i9 < tL_channels_channelParticipants.participants.size(); i9++) {
                                long B1 = a77.B1(tL_channels_channelParticipants.participants.get(i9).peer);
                                if (x37Var.E.h(B1) < 0 && ((B1 != 0 || x37Var.E.h(e6) < 0) && (x37Var.l0 || (B1 != e6 && B1 != 0)))) {
                                    if (B1 < 0) {
                                        TLRPC.Chat M03 = ef7Var2.M0(Long.valueOf(-B1));
                                        if (M03 == null) {
                                            break;
                                        } else {
                                            x37Var.y.add(M03);
                                        }
                                    } else {
                                        TLRPC.User X1 = ef7Var2.X1(Long.valueOf(B1));
                                        if (X1 == null) {
                                            break;
                                        } else {
                                            x37Var.y.add(X1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    x37Var.f();
                    x37Var.W.a(!x37Var.y.isEmpty());
                }
                x37Var.k0 = 0;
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
                    jw5 K = jw5.K(profileActivity, view);
                    K.Z(profileActivity.a.Y0(view, false));
                    K.w = false;
                    K.b(R.drawable.msg_copy, xd6.M0(2131751724, null), new m85((Object) profileActivity, (Object) str17, i3, (byte) 26), false);
                    K.l(R.drawable.msg_translate, xd6.M0(2131743603, null), new t07(profileActivity, strArr, str18, str17, (byte) 28), zArr3[0]);
                    K.c0();
                    break;
                }
                break;
            case 16:
                StringBuilder sb2 = new StringBuilder();
                uv6.v(sb2, ef7.s1(i3).N2, "/", (String) obj3, "/c/");
                sb2.append(((TL_stars.TL_starGiftCollection) obj4).collection_id);
                String sb3 = sb2.toString();
                new dx8((wja) obj6, (Context) obj5, sb3, sb3, (trb) obj2, (e) obj).show();
                break;
            case 17:
                kba kbaVar = (kba) obj6;
                TLObject tLObject9 = (TLObject) obj5;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj4;
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) obj2;
                vaa vaaVar = (vaa) obj;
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
                    TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) vaaVar.c;
                    if (i3 >= 0 && i3 < tL_messages_sendMultiMedia.multi_media.size()) {
                        tL_messages_sendMultiMedia.multi_media.get(i3).media = tL_inputMediaUploadedPhoto;
                    }
                    ArrayList arrayList9 = vaaVar.A;
                    if (arrayList9 != null && i3 >= 0 && i3 < arrayList9.size()) {
                        vaaVar.A.set(i3, tL_inputMediaUploadedPhoto);
                    }
                    vaaVar.j = null;
                    vaaVar.i = null;
                    HashMap hashMap = vaaVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    kbaVar.z0(vaaVar, tL_inputMediaUploadedPhoto, null, str19);
                    break;
                } else {
                    vaaVar.c();
                    break;
                }
                break;
            default:
                TLObject tLObject10 = (TLObject) obj5;
                TLRPC.Document document2 = (TLRPC.Document) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = (TLRPC.TL_stickers_addStickerToSet) obj;
                ((id) obj6).dismiss();
                if (tLObject10 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject10;
                    qu6.d0(i3).M1(tL_messages_stickerSet, true);
                    if (!qu6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                        qu6.d0(i3).i2(null, tLObject10, 2, null, false, false);
                    }
                    hl.e3(new u0b(tLObject10, document2), 250L);
                    break;
                } else if (tL_error6 != null) {
                    if (zd4.r(tL_error6.text)) {
                        zd4.n(i3).u(new Object[]{tL_stickers_addStickerToSet}, obj2);
                        break;
                    } else {
                        e31.e0(tL_error6);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rt(id idVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = idVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tL_stickers_addStickerToSet;
    }

    public /* synthetic */ rt(rv0 rv0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, nv0 nv0Var, pv0 pv0Var) {
        this.a = (byte) 1;
        this.e = rv0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = nv0Var;
        this.n = pv0Var;
    }

    public /* synthetic */ rt(jj6 jj6Var, String str, gi0 gi0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = jj6Var;
        this.b = str;
        this.f = gi0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ rt(t37 t37Var, int i, ArrayList arrayList, ik6 ik6Var, TLRPC.TL_error tL_error, TLObject tLObject, ef7 ef7Var) {
        this.a = (byte) 14;
        this.e = t37Var;
        this.d = i;
        this.f = arrayList;
        this.b = ik6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = ef7Var;
    }

    public /* synthetic */ rt(hq7 hq7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = hq7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ rt(wja wjaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, trb trbVar, e eVar) {
        this.a = (byte) 16;
        this.e = wjaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = trbVar;
        this.n = eVar;
    }

    public /* synthetic */ rt(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ rt(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ rt(TLObject tLObject, id idVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, trb trbVar, ie5 ie5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = idVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = trbVar;
        this.n = ie5Var;
    }

    public /* synthetic */ rt(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, qn1 qn1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = qn1Var;
    }

    public /* synthetic */ rt(c cVar, xrc xrcVar, o15 o15Var, ArrayList arrayList, ArrayList arrayList2, int i, rrc rrcVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = xrcVar;
        this.c = o15Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = rrcVar;
    }

    public /* synthetic */ rt(LaunchActivity launchActivity, TLObject tLObject, int i, gk3 gk3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = gk3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public /* synthetic */ rt(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, id idVar, qi5 qi5Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = idVar;
        this.n = qi5Var;
        this.b = str;
    }

    public /* synthetic */ rt(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, qi5 qi5Var, int i, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = qi5Var;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ rt(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
