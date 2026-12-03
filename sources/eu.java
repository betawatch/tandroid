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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ eu(qd qdVar, k11 k11Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = qdVar;
        this.f = k11Var;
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
        ej8 ej8Var;
        String h;
        JSONObject jSONObject;
        TL_wallet.tonConnectSession tonconnectsession;
        JSONObject put;
        p pVar;
        c41 b0;
        int i;
        pk5 pk5Var;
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
                iu iuVar = (iu) obj4;
                TLObject tLObject = (TLObject) obj5;
                String str = (String) obj3;
                cu cuVar = (cu) obj2;
                TLRPC.TL_messages_getWebPage tL_messages_getWebPage = (TLRPC.TL_messages_getWebPage) obj;
                if (oVar.H0 != 0 && i3 == oVar.J0) {
                    if (iuVar != null) {
                        iuVar.b();
                    }
                    oVar.H0 = 0;
                    oVar.Z(false);
                    if (oVar.W) {
                        if (tLObject instanceof TLRPC.TL_messages_webPage) {
                            TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                            ah7.s1(oVar.Y).k4(tL_messages_webPage.users, false);
                            ah7.s1(oVar.Y).d4(tL_messages_webPage.chats, false);
                            TLRPC.WebPage webPage = tL_messages_webPage.webpage;
                            if (webPage == null || !(webPage.cached_page instanceof TL_iv.TL_page)) {
                                if (!((Boolean) cuVar.run()).booleanValue()) {
                                    if (ah7.s1(oVar.Y).T2(tL_messages_getWebPage.url)) {
                                        oVar.d(1, tL_messages_getWebPage.url);
                                        break;
                                    } else {
                                        l11.u(oVar.M, tL_messages_getWebPage.url);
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
                            if (!((Boolean) cuVar.run()).booleanValue()) {
                                if (ah7.s1(oVar.Y).T2(tL_messages_getWebPage.url)) {
                                    oVar.d(1, tL_messages_getWebPage.url);
                                    break;
                                } else {
                                    l11.u(oVar.M, tL_messages_getWebPage.url);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                pw0 pw0Var = (pw0) obj6;
                String str2 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                lw0 lw0Var = (lw0) obj2;
                nw0 nw0Var = (nw0) obj;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("req_id", str2);
                    if (tLObject2 instanceof TLRPC.TL_dataJSON) {
                        jSONObject2.put("result", new JSONTokener(((TLRPC.TL_dataJSON) tLObject2).data).nextValue());
                    } else if (tL_error != null) {
                        jSONObject2.put("error", tL_error.text);
                    }
                    pw0.t(i3, lw0Var, nw0Var, "custom_method_invoked", jSONObject2);
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    pw0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj5;
                qd qdVar = (qd) obj6;
                Context context = (Context) obj4;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) obj3;
                stb stbVar = (stb) obj2;
                cg5 cg5Var = (cg5) obj;
                if (tLObject3 instanceof TL_phone.exportedGroupCallInvite) {
                    qdVar.dismiss();
                    ja1.m0(context, this.d, exportgroupcallinvite.call, ((TL_phone.exportedGroupCallInvite) tLObject3).link, stbVar, true, true);
                } else {
                    qdVar.dismiss();
                }
                pl.e3(cg5Var);
                break;
            case 3:
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) obj6;
                TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                togglegroupcallsettings.call = inputGroupCall;
                togglegroupcallsettings.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(togglegroupcallsettings, new v91(i4, inputGroupCall, (String[]) obj4, (FrameLayout) obj5, (oa6) obj3, (ly0) obj2, (stb) obj));
                break;
            case 4:
                c cVar2 = (c) obj6;
                xtc xtcVar = (xtc) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                rtc rtcVar = (rtc) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                ej8 a6 = chatActivityEnterView.E3.a6(xtcVar, (vu2) obj5);
                if (a6 == null) {
                    pl.D2(xtcVar);
                    break;
                } else {
                    int I0 = chatActivityEnterView.I0(wtb.E8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        ttc ttcVar = i5 < arrayList2.size() ? (ttc) arrayList2.get(i5) : null;
                        if (ttcVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            k63 k63Var = dp3.J0;
                            a6.f(new k7(context2, charSequence, null, I0, z), 44, new he((Object) rtcVar, i5, (byte) 22));
                            cVar = cVar2;
                            ej8Var = a6;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = ttcVar.a;
                            boolean z2 = i5 == i3;
                            k63 k63Var2 = dp3.J0;
                            k7 k7Var = new k7(context3, charSequence2, str3, I0, z2);
                            a6.f(k7Var, 54, null);
                            cVar = cVar2;
                            ej8Var = a6;
                            k7Var.setOnClickListener(new rf((Object) cVar, (Object) ttcVar, I0, (Object) ej8Var, (byte) 2));
                        }
                        i5++;
                        a6 = ej8Var;
                        cVar2 = cVar;
                    }
                    ej8 ej8Var2 = a6;
                    ej8Var2.J = new cp1(xtcVar, (byte) 17);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    ej8Var2.F = iArr[1];
                    ej8Var2.H = pl.M(316.0f);
                    ej8Var2.m();
                    break;
                }
            case 5:
                TLObject tLObject4 = (TLObject) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                AtomicInteger atomicInteger = (AtomicInteger) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                ko1 ko1Var = (ko1) obj;
                if (((TLRPC.TL_error) obj6) == null && (tLObject4 instanceof TLRPC.TL_channels_channelParticipants)) {
                    arrayList3.set(i3, (TLRPC.TL_channels_channelParticipants) tLObject4);
                }
                atomicInteger.getAndIncrement();
                if (atomicInteger.get() == arrayList4.size()) {
                    ko1Var.run();
                    break;
                }
                break;
            case 6:
                t85 t85Var = (t85) obj6;
                p85 p85Var = (p85) obj4;
                String str4 = (String) obj3;
                n65 n65Var = (n65) obj2;
                qic qicVar = (qic) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = p85Var.d;
                    tonconnectsession = p85Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj5);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(n65Var, tonconnectsession, p85Var.h, p85Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", p85Var.i).put("disconnect", i3 < 0 && "disconnect".equals(p85Var.e));
                } catch (Exception e2) {
                    h = t85.h("encrypt response", e2);
                    jSONObject = null;
                }
                if (!ah7.s1(t85Var.a).a4.edit().putString(t85.k(tonconnectsession.id, p85Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                h = null;
                pl.e3(new d05((Object) t85Var, (Object) jSONObject, (Object) qicVar, (Object) h, (Object) p85Var, (byte) 4));
                break;
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj6;
                Context context4 = (Context) obj4;
                TLRPC.User user = (TLRPC.User) obj5;
                JSONObject jSONObject4 = (JSONObject) obj3;
                stb stbVar2 = (stb) obj2;
                e95 e95Var = (e95) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i6 = this.d;
                    org.telegram.ui.Wallet.c D = org.telegram.ui.Wallet.c.D(i6);
                    String y = D.y();
                    byte[] E = D.E();
                    if (y == null || E == null || D.b == null) {
                        c41.c0(qf6.M0(2131742501, null));
                        e95Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                t85.G(y, jSONObject5);
                                h95.c(context4, i6, user, jSONObject5, y, (byte[]) E.clone(), stbVar2, e95Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                t85.I(jSONObject6, y, currentTime);
                                h95.d(context4, i6, user, new s85(jSONObject6), y, (byte[]) E.clone(), stbVar2, e95Var);
                            }
                            break;
                        } catch (Exception e3) {
                            c41.c0(t85.h("widget call", e3));
                            e95Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                kf5.a((qd) obj6, (k11) obj4, (TLObject) obj5, this.d, (Activity) obj3, (TLRPC.TL_inputGroupCallSlug) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLObject tLObject5 = (TLObject) obj5;
                k11 k11Var = (k11) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ah7 ah7Var = (ah7) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.C1;
                if (tLObject5 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject5;
                    ah7Var.j4(user2, false, false);
                    if (mhc.D(user2)) {
                        if (k11Var != null) {
                            k11Var.b();
                        }
                        launchActivity2.m0(i3, user2.id, null);
                        break;
                    } else {
                        launchActivity2.X(i3, user2, str6, k11Var);
                        break;
                    }
                } else {
                    if (k11Var != null) {
                        k11Var.b();
                    }
                    StringBuilder sb = new StringBuilder("cant import contact token, err=");
                    sb.append(tL_error2 == null ? null : tL_error2.text);
                    ve4.d(sb.toString());
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        zzb.x(null, 2131747852, c41.b0(Q), null);
                        break;
                    }
                }
                break;
            case 10:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                sl3 sl3Var = (sl3) obj4;
                e eVar = (e) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.C1;
                if (((TLObject) obj5) instanceof TLRPC.TL_boolTrue) {
                    iw6.d0(i3).H0(false, true, new d05((Object) launchActivity3, (Object) sl3Var, (Object) eVar, (Object) user3, (Object) str8, (byte) 11));
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                TLObject tLObject6 = (TLObject) obj5;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj2;
                pk5 pk5Var2 = (pk5) obj;
                String str10 = (String) obj3;
                String str11 = LaunchActivity.C1;
                if (tL_error3 != null) {
                    boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error3.text);
                    ArrayList arrayList5 = launchActivity4.e0;
                    if (equalsIgnoreCase) {
                        b0 = c41.b0((e) a10.g(1, arrayList5));
                        i = 2131747109;
                    } else {
                        b0 = c41.b0((e) a10.g(1, arrayList5));
                        i = 2131747110;
                    }
                    zzb.x(null, i, b0, null);
                } else if (!launchActivity4.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        caa caaVar = launchActivity4.Y0;
                        launchActivity4.Y0 = null;
                        c3b.v(launchActivity4.P, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new z36(pk5Var2, c == true ? 1 : 0), new k46(caaVar, b2));
                        break;
                    } else {
                        if (tLObject6 instanceof TLRPC.PaymentForm) {
                            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                            ah7.s1(i3).k4(paymentForm.users, false);
                            pVar = new p(paymentForm, null, str10, launchActivity4.N().getLastFragment());
                        } else {
                            pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                        }
                        if (pVar != null) {
                            caa caaVar2 = launchActivity4.Y0;
                            if (caaVar2 != null) {
                                launchActivity4.Y0 = null;
                                pVar.a1 = new l46(caaVar2, b2);
                            }
                            launchActivity4.t0(pVar);
                        }
                    }
                }
                try {
                    pk5Var2.run();
                    break;
                } catch (Exception e4) {
                    ve4.g(e4, true);
                    return;
                }
            case 12:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                TLObject tLObject7 = (TLObject) obj5;
                qd qdVar2 = (qd) obj2;
                pk5 pk5Var3 = (pk5) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.C1;
                ArrayList arrayList6 = launchActivity5.e0;
                if (!launchActivity5.isFinishing()) {
                    if (tL_error4 != null) {
                        pk5Var = pk5Var3;
                        launchActivity = launchActivity5;
                        if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.S() != null) {
                            zt2.v(null, 2131748898, c41.b0(LaunchActivity.S()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M0 = qf6.M0(R.string.AppName, null);
                        qd qdVar3 = alertDialog$Builder.a;
                        qdVar3.S = M0;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                        launchActivity.F0(alertDialog$Builder);
                    } else if (launchActivity5.p0 != null) {
                        TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject7;
                        TLRPC.Chat chat = chatInvite.chat;
                        if (chat != null) {
                            if (oe2.l0(chat)) {
                                TLRPC.Chat chat2 = chatInvite.chat;
                                if (!chat2.kicked) {
                                    if (!oe2.t0(chat2)) {
                                        if (!(chatInvite instanceof TLRPC.TL_chatInvitePeek)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            ah7.s1(i3).b4(chatInvite.chat, false);
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(chatInvite.chat);
                            pj7.a0(i3).o1(null, arrayList7, false, true);
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatInvite.chat.id);
                            if (arrayList6.isEmpty() || ah7.s1(i3).C(bundle, (e) a10.g(1, arrayList6), null, null)) {
                                boolean[] zArr2 = new boolean[1];
                                qdVar2.setOnCancelListener(new dp1(zArr2, c2 == true ? 1 : 0));
                                if (!chatInvite.chat.forum) {
                                    ah7.s1(i3).r0(-chatInvite.chat.id, 0, new t56(launchActivity5, pk5Var3, zArr2, bundle, chatInvite));
                                    break;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", chatInvite.chat.id);
                                    launchActivity5.t0(r5c.G0(launchActivity5, bundle2));
                                }
                            }
                            pk5Var = pk5Var3;
                        }
                        pk5Var = pk5Var3;
                        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                        if (tL_starsSubscriptionPricing == null || chatInvite.can_refulfill_subscription) {
                            e eVar2 = (e) a10.g(1, arrayList6);
                            eVar2.showDialog(new h06(launchActivity5, chatInvite, str12, eVar2, eVar2 instanceof cw1 ? ((cw1) eVar2).Da : null));
                        } else {
                            long j = tL_starsSubscriptionPricing.amount;
                            ah7.s1(i3).b4(chatInvite.chat, false);
                            c3b.v(launchActivity5.P, false).i0(str12, chatInvite, new jz((Object) launchActivity5, j, (byte) 3));
                        }
                    } else {
                        pk5Var = pk5Var3;
                        launchActivity = launchActivity5;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity);
                        String M02 = qf6.M0(R.string.AppName, null);
                        qd qdVar32 = alertDialog$Builder2.a;
                        qdVar32.S = M02;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                            qdVar32.U = qf6.M0(2131750639, null);
                        } else if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED")) {
                            qdVar32.S = qf6.M0(2131750832, null);
                            qdVar32.U = qf6.M0(2131748898, null);
                        } else {
                            qdVar32.U = qf6.M0(2131748821, null);
                        }
                        alertDialog$Builder2.j(qf6.M0(2131747545, null), null);
                        launchActivity.F0(alertDialog$Builder2);
                    }
                    try {
                        pk5Var.run();
                        break;
                    } catch (Exception e5) {
                        ve4.g(e5, true);
                        return;
                    }
                }
                break;
            case 13:
                bl6 bl6Var = (bl6) obj6;
                String str14 = (String) obj3;
                fj0 fj0Var = (fj0) obj4;
                List list = (List) obj5;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                tl6 tl6Var = bl6Var.w;
                StringBuilder p = op8.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(bj0.i(fj0Var.a));
                ve4.b(p.toString());
                int i7 = fj0Var.a;
                if (i7 != 0) {
                    bl6Var.e = "BILLING_".concat(bj0.i(i7));
                    new c41(tl6Var.a0, null).H(R.raw.error, qf6.a0(null, null, 2131743517, bj0.i(fj0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    gu8 gu8Var = (gu8) list.get(0);
                    cu8 a = gu8Var.a();
                    TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = new TLRPC.TL_inputStorePaymentAuthCode();
                    tL_inputStorePaymentAuthCode.currency = a.c;
                    tL_inputStorePaymentAuthCode.amount = (long) (Math.pow(10.0d, bj0.h().g(tL_inputStorePaymentAuthCode.currency)) * (a.b / 1000000.0d));
                    tL_inputStorePaymentAuthCode.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    tL_inputStorePaymentAuthCode.phone_number = str16;
                    int i8 = this.d;
                    tL_inputStorePaymentAuthCode.premium_days = i8;
                    StringBuilder p2 = op8.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(tL_inputStorePaymentAuthCode.currency);
                    p2.append(" amount=");
                    p2.append(tL_inputStorePaymentAuthCode.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    ve4.b(p2.toString());
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentAuthCode;
                    i2 = ((e) tl6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_payments_canPurchaseStore, new v91(bl6Var, a, i8, gu8Var, tL_inputStorePaymentAuthCode, str14, tL_payments_canPurchaseStore, (byte) 3), 10);
                    break;
                } else {
                    bl6Var.e = "PRODUCT_NOT_FOUND";
                    new c41(tl6Var.a0, null).H(R.raw.error, qf6.a0(null, null, 2131743517, "PRODUCT_NOT_FOUND"));
                    break;
                }
            case 14:
                ArrayList arrayList8 = (ArrayList) obj4;
                bm6 bm6Var = (bm6) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject8 = (TLObject) obj5;
                ah7 ah7Var2 = (ah7) obj;
                q57 q57Var = ((m57) obj6).h;
                if (q57Var.k0 != 0 && i3 == q57Var.j0 && q57Var.E != null && q57Var.y != null) {
                    q57Var.W(bm6Var, arrayList8, false);
                    if (tL_error5 == null) {
                        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject8;
                        ah7Var2.k4(tL_channels_channelParticipants.users, false);
                        ah7Var2.d4(tL_channels_channelParticipants.chats, false);
                        q57Var.y.isEmpty();
                        if (!tL_channels_channelParticipants.participants.isEmpty()) {
                            long e6 = ygc.h(q57Var.f).e();
                            for (int i9 = 0; i9 < tL_channels_channelParticipants.participants.size(); i9++) {
                                long C1 = u87.C1(tL_channels_channelParticipants.participants.get(i9).peer);
                                if (q57Var.E.h(C1) < 0 && ((C1 != 0 || q57Var.E.h(e6) < 0) && (q57Var.l0 || (C1 != e6 && C1 != 0)))) {
                                    if (C1 < 0) {
                                        TLRPC.Chat M03 = ah7Var2.M0(Long.valueOf(-C1));
                                        if (M03 == null) {
                                            break;
                                        } else {
                                            q57Var.y.add(M03);
                                        }
                                    } else {
                                        TLRPC.User X1 = ah7Var2.X1(Long.valueOf(C1));
                                        if (X1 == null) {
                                            break;
                                        } else {
                                            q57Var.y.add(X1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    q57Var.f();
                    q57Var.W.a(!q57Var.y.isEmpty());
                }
                q57Var.k0 = 0;
                break;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) obj6;
                View view = (View) obj4;
                String str17 = (String) obj3;
                boolean[] zArr3 = (boolean[]) obj5;
                String[] strArr = (String[]) obj2;
                String str18 = (String) obj;
                RectF rectF = ProfileActivity.a7;
                if (profileActivity.getParentActivity() != null) {
                    dy5 K = dy5.K(profileActivity, view);
                    K.Z(profileActivity.a.Z0(view, false));
                    K.w = false;
                    K.b(R.drawable.msg_copy, qf6.M0(2131751724, null), new fa5((Object) profileActivity, (Object) str17, i3, (byte) 27), false);
                    K.l(R.drawable.msg_translate, qf6.M0(2131743595, null), new m27(profileActivity, strArr, str18, str17, (byte) 29), zArr3[0]);
                    K.c0();
                    break;
                }
                break;
            case 16:
                StringBuilder sb2 = new StringBuilder();
                x07.u(sb2, ah7.s1(i3).P2, "/", (String) obj3, "/c/");
                sb2.append(((TL_stars.TL_starGiftCollection) obj4).collection_id);
                String sb3 = sb2.toString();
                new zy8((sla) obj6, (Context) obj5, sb3, sb3, (stb) obj2, (e) obj).show();
                break;
            case 17:
                dda ddaVar = (dda) obj6;
                TLObject tLObject9 = (TLObject) obj5;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj4;
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) obj2;
                pca pcaVar = (pca) obj;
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
                    TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) pcaVar.c;
                    if (i3 >= 0 && i3 < tL_messages_sendMultiMedia.multi_media.size()) {
                        tL_messages_sendMultiMedia.multi_media.get(i3).media = tL_inputMediaUploadedPhoto;
                    }
                    ArrayList arrayList9 = pcaVar.A;
                    if (arrayList9 != null && i3 >= 0 && i3 < arrayList9.size()) {
                        pcaVar.A.set(i3, tL_inputMediaUploadedPhoto);
                    }
                    pcaVar.j = null;
                    pcaVar.i = null;
                    HashMap hashMap = pcaVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    ddaVar.z0(pcaVar, tL_inputMediaUploadedPhoto, null, str19);
                    break;
                } else {
                    pcaVar.c();
                    break;
                }
                break;
            default:
                TLObject tLObject10 = (TLObject) obj5;
                TLRPC.Document document2 = (TLRPC.Document) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = (TLRPC.TL_stickers_addStickerToSet) obj;
                ((qd) obj6).dismiss();
                if (tLObject10 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject10;
                    iw6.d0(i3).M1(tL_messages_stickerSet, true);
                    if (!iw6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                        iw6.d0(i3).i2(null, tLObject10, 2, null, false, false);
                    }
                    pl.f3(new p2b((Object) tLObject10, (Object) document2, (byte) 8), 250L);
                    break;
                } else if (tL_error6 != null) {
                    if (rf4.r(tL_error6.text)) {
                        rf4.n(i3).u(new Object[]{tL_stickers_addStickerToSet}, obj2);
                        break;
                    } else {
                        c41.e0(tL_error6);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ eu(qd qdVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = qdVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tL_stickers_addStickerToSet;
    }

    public /* synthetic */ eu(pw0 pw0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, lw0 lw0Var, nw0 nw0Var) {
        this.a = (byte) 1;
        this.e = pw0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = lw0Var;
        this.n = nw0Var;
    }

    public /* synthetic */ eu(bl6 bl6Var, String str, fj0 fj0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = bl6Var;
        this.b = str;
        this.f = fj0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ eu(m57 m57Var, int i, ArrayList arrayList, bm6 bm6Var, TLRPC.TL_error tL_error, TLObject tLObject, ah7 ah7Var) {
        this.a = (byte) 14;
        this.e = m57Var;
        this.d = i;
        this.f = arrayList;
        this.b = bm6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = ah7Var;
    }

    public /* synthetic */ eu(as7 as7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = as7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ eu(sla slaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, stb stbVar, e eVar) {
        this.a = (byte) 16;
        this.e = slaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = stbVar;
        this.n = eVar;
    }

    public /* synthetic */ eu(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ eu(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ eu(TLObject tLObject, qd qdVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, stb stbVar, cg5 cg5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = qdVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = stbVar;
        this.n = cg5Var;
    }

    public /* synthetic */ eu(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, ko1 ko1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = ko1Var;
    }

    public /* synthetic */ eu(c cVar, xtc xtcVar, vu2 vu2Var, ArrayList arrayList, ArrayList arrayList2, int i, rtc rtcVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = xtcVar;
        this.c = vu2Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = rtcVar;
    }

    public /* synthetic */ eu(LaunchActivity launchActivity, TLObject tLObject, int i, sl3 sl3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = sl3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public /* synthetic */ eu(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, qd qdVar, pk5 pk5Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = qdVar;
        this.n = pk5Var;
        this.b = str;
    }

    public /* synthetic */ eu(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, pk5 pk5Var, int i, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = pk5Var;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ eu(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
