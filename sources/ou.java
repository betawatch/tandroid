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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ou implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ou(de deVar, u11 u11Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = deVar;
        this.f = u11Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x038f, code lost:
    
        if (r13.chat.has_geo != false) goto L112;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0495  */
    /* JADX WARN: Type inference failed for: r0v39, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v17, types: [android.app.Activity, ci0, org.telegram.ui.LaunchActivity] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        c cVar;
        am8 am8Var;
        JSONObject jSONObject;
        TL_wallet.tonConnectSession tonconnectsession;
        JSONObject put;
        p pVar;
        m41 b0;
        int i;
        g76 g76Var;
        LaunchActivity launchActivity;
        int i2;
        byte b = this.a;
        byte b2 = 29;
        int i3 = this.d;
        byte b3 = 0;
        ?? r8 = 1;
        ?? r82 = 1;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.b;
        Object obj4 = this.f;
        Object obj5 = this.c;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                o oVar = (o) obj6;
                su suVar = (su) obj4;
                TLObject tLObject = (TLObject) obj5;
                String str = (String) obj3;
                mu muVar = (mu) obj2;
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
                            xi7.s1(oVar.Y).k4(tL_messages_webPage.users, false);
                            xi7.s1(oVar.Y).d4(tL_messages_webPage.chats, false);
                            TLRPC.WebPage webPage = tL_messages_webPage.webpage;
                            if (webPage == null || !(webPage.cached_page instanceof TL_iv.TL_page)) {
                                if (!((Boolean) muVar.run()).booleanValue()) {
                                    if (xi7.s1(oVar.Y).T2(tL_messages_getWebPage.url)) {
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
                            if (!((Boolean) muVar.run()).booleanValue()) {
                                if (xi7.s1(oVar.Y).T2(tL_messages_getWebPage.url)) {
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
                TLObject tLObject2 = (TLObject) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                vw0 vw0Var = (vw0) obj2;
                xw0 xw0Var = (xw0) obj;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("req_id", str2);
                    if (tLObject2 instanceof TLRPC.TL_dataJSON) {
                        jSONObject2.put("result", new JSONTokener(((TLRPC.TL_dataJSON) tLObject2).data).nextValue());
                    } else if (tL_error != null) {
                        jSONObject2.put("error", tL_error.text);
                    }
                    zw0.t(i3, vw0Var, xw0Var, "custom_method_invoked", jSONObject2);
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    zw0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj5;
                de deVar = (de) obj6;
                Context context = (Context) obj4;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) obj3;
                iwb iwbVar = (iwb) obj2;
                th5 th5Var = (th5) obj;
                if (tLObject3 instanceof TL_phone.exportedGroupCallInvite) {
                    deVar.dismiss();
                    ta1.m0(context, this.d, exportgroupcallinvite.call, ((TL_phone.exportedGroupCallInvite) tLObject3).link, iwbVar, true, true);
                } else {
                    deVar.dismiss();
                }
                bm.f3(th5Var);
                break;
            case 3:
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) obj6;
                TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                togglegroupcallsettings.call = inputGroupCall;
                togglegroupcallsettings.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(togglegroupcallsettings, new fa1(i4, inputGroupCall, (String[]) obj4, (FrameLayout) obj5, (ic6) obj3, (vy0) obj2, (iwb) obj));
                break;
            case 4:
                c cVar2 = (c) obj6;
                nwc nwcVar = (nwc) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                hwc hwcVar = (hwc) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                am8 a6 = chatActivityEnterView.E3.a6(nwcVar, (xu9) obj5);
                if (a6 == null) {
                    bm.E2(nwcVar);
                    break;
                } else {
                    int I0 = chatActivityEnterView.I0(nwb.E8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        jwc jwcVar = i5 < arrayList2.size() ? (jwc) arrayList2.get(i5) : null;
                        if (jwcVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            t63 t63Var = lp3.J0;
                            a6.d(new m7(context2, charSequence, null, I0, z), 44, new be((Object) hwcVar, i5, (byte) 23));
                            cVar = cVar2;
                            am8Var = a6;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = jwcVar.a;
                            boolean z2 = i5 == i3;
                            t63 t63Var2 = lp3.J0;
                            m7 m7Var = new m7(context3, charSequence2, str3, I0, z2);
                            a6.d(m7Var, 54, null);
                            cVar = cVar2;
                            am8Var = a6;
                            m7Var.setOnClickListener(new dg((Object) cVar, (Object) jwcVar, I0, (Object) am8Var, (byte) 2));
                        }
                        i5++;
                        a6 = am8Var;
                        cVar2 = cVar;
                    }
                    am8 am8Var2 = a6;
                    am8Var2.J = new wj1(nwcVar, (byte) 19);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    am8Var2.F = iArr[1];
                    am8Var2.H = bm.M(316.0f);
                    am8Var2.m();
                    break;
                }
            case 5:
                TLObject tLObject4 = (TLObject) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                AtomicInteger atomicInteger = (AtomicInteger) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                yo1 yo1Var = (yo1) obj;
                if (((TLRPC.TL_error) obj6) == null && (tLObject4 instanceof TLRPC.TL_channels_channelParticipants)) {
                    arrayList3.set(i3, (TLRPC.TL_channels_channelParticipants) tLObject4);
                }
                atomicInteger.getAndIncrement();
                if (atomicInteger.get() == arrayList4.size()) {
                    yo1Var.run();
                    break;
                }
                break;
            case 6:
                ma5 ma5Var = (ma5) obj6;
                ia5 ia5Var = (ia5) obj4;
                String str4 = (String) obj3;
                h85 h85Var = (h85) obj2;
                glc glcVar = (glc) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = ia5Var.d;
                    tonconnectsession = ia5Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj5);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(h85Var, tonconnectsession, ia5Var.h, ia5Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", ia5Var.i).put("disconnect", i3 < 0 && "disconnect".equals(ia5Var.e));
                } catch (Exception e2) {
                    jSONObject = null;
                    r5 = ma5.h("encrypt response", e2);
                }
                if (!xi7.s1(ma5Var.a).a4.edit().putString(ma5.k(tonconnectsession.id, ia5Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                bm.f3(new v15((Object) ma5Var, (Object) jSONObject, (Object) glcVar, (Object) r5, (Object) ia5Var, (byte) 4));
                break;
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj6;
                Context context4 = (Context) obj4;
                TLRPC.User user = (TLRPC.User) obj5;
                JSONObject jSONObject4 = (JSONObject) obj3;
                iwb iwbVar2 = (iwb) obj2;
                xa5 xa5Var = (xa5) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i6 = this.d;
                    org.telegram.ui.Wallet.c D = org.telegram.ui.Wallet.c.D(i6);
                    String y = D.y();
                    byte[] E = D.E();
                    if (y == null || E == null || D.b == null) {
                        m41.c0(kh6.M0(2131742450, null));
                        xa5Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                ma5.G(y, jSONObject5);
                                ab5.c(context4, i6, user, jSONObject5, y, (byte[]) E.clone(), iwbVar2, xa5Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                ma5.I(jSONObject6, y, currentTime);
                                ab5.d(context4, i6, user, new la5(jSONObject6), y, (byte[]) E.clone(), iwbVar2, xa5Var);
                            }
                            break;
                        } catch (Exception e3) {
                            m41.c0(ma5.h("widget call", e3));
                            xa5Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                bh5.a((de) obj6, (u11) obj4, (TLObject) obj5, this.d, (Activity) obj3, (TLRPC.TL_inputGroupCallSlug) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLObject tLObject5 = (TLObject) obj5;
                u11 u11Var = (u11) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                xi7 xi7Var = (xi7) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.C1;
                if (tLObject5 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject5;
                    xi7Var.j4(user2, false, false);
                    if (bkc.D(user2)) {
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
                    mf4.d(sb.toString());
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        kwb.x(null, 2131747804, m41.b0(Q), null);
                        break;
                    }
                }
                break;
            case 10:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                bm3 bm3Var = (bm3) obj4;
                e eVar = (e) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.C1;
                if (((TLObject) obj5) instanceof TLRPC.TL_boolTrue) {
                    dy6.d0(i3).H0(false, true, new v15((Object) launchActivity3, (Object) bm3Var, (Object) eVar, (Object) user3, (Object) str8, (byte) 11));
                    break;
                }
                break;
            case 11:
                ?? r14 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                TLObject tLObject6 = (TLObject) obj5;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj2;
                g76 g76Var2 = (g76) obj;
                String str10 = (String) obj3;
                String str11 = LaunchActivity.C1;
                if (tL_error3 != null) {
                    boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error3.text);
                    ArrayList arrayList5 = r14.e0;
                    if (equalsIgnoreCase) {
                        b0 = m41.b0((e) k10.g(1, arrayList5));
                        i = 2131747061;
                    } else {
                        b0 = m41.b0((e) k10.g(1, arrayList5));
                        i = 2131747062;
                    }
                    kwb.x(null, i, b0, null);
                } else if (!r14.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        pca pcaVar = r14.Y0;
                        r14.Y0 = null;
                        s5b.v(r14.P, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new t56(g76Var2, r8 == true ? 1 : 0), new e66(pcaVar, b3));
                        break;
                    } else {
                        if (tLObject6 instanceof TLRPC.PaymentForm) {
                            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                            xi7.s1(i3).k4(paymentForm.users, false);
                            pVar = new p(paymentForm, null, str10, r14.N().getLastFragment());
                        } else {
                            pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                        }
                        if (pVar != null) {
                            pca pcaVar2 = r14.Y0;
                            if (pcaVar2 != null) {
                                r14.Y0 = null;
                                pVar.a1 = new f66(pcaVar2, b3);
                            }
                            r14.t0(pVar);
                        }
                    }
                }
                try {
                    g76Var2.run();
                    break;
                } catch (Exception e4) {
                    mf4.g(e4, true);
                    return;
                }
            case 12:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                TLObject tLObject7 = (TLObject) obj5;
                de deVar2 = (de) obj2;
                g76 g76Var3 = (g76) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.C1;
                ArrayList arrayList6 = launchActivity4.e0;
                if (!launchActivity4.isFinishing()) {
                    if (tL_error4 != null) {
                        g76Var = g76Var3;
                        launchActivity = launchActivity4;
                        if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.S() != null) {
                            lu2.u(null, 2131748890, m41.b0(LaunchActivity.S()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M0 = kh6.M0(R.string.AppName, null);
                        de deVar3 = alertDialog$Builder.a;
                        deVar3.S = M0;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                        launchActivity.F0(alertDialog$Builder);
                    } else if (launchActivity4.p0 != null) {
                        TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject7;
                        TLRPC.Chat chat = chatInvite.chat;
                        if (chat != null) {
                            if (we2.l0(chat)) {
                                TLRPC.Chat chat2 = chatInvite.chat;
                                if (!chat2.kicked) {
                                    if (!we2.t0(chat2)) {
                                        if (!(chatInvite instanceof TLRPC.TL_chatInvitePeek)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            xi7.s1(i3).b4(chatInvite.chat, false);
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(chatInvite.chat);
                            ml7.a0(i3).o1(null, arrayList7, false, true);
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatInvite.chat.id);
                            if (arrayList6.isEmpty() || xi7.s1(i3).C(bundle, (e) k10.g(1, arrayList6), null, null)) {
                                boolean[] zArr2 = new boolean[1];
                                deVar2.setOnCancelListener(new mp1(zArr2, r82 == true ? 1 : 0));
                                if (!chatInvite.chat.forum) {
                                    xi7.s1(i3).r0(-chatInvite.chat.id, 0, new p76(launchActivity4, g76Var3, zArr2, bundle, chatInvite));
                                    break;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", chatInvite.chat.id);
                                    launchActivity4.t0(f8c.G0(launchActivity4, bundle2));
                                }
                            }
                            g76Var = g76Var3;
                        }
                        g76Var = g76Var3;
                        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                        if (tL_starsSubscriptionPricing == null || chatInvite.can_refulfill_subscription) {
                            e eVar2 = (e) k10.g(1, arrayList6);
                            eVar2.showDialog(new z16(launchActivity4, chatInvite, str12, eVar2, eVar2 instanceof kw1 ? ((kw1) eVar2).Da : null));
                        } else {
                            long j = tL_starsSubscriptionPricing.amount;
                            xi7.s1(i3).b4(chatInvite.chat, false);
                            s5b.v(launchActivity4.P, false).i0(str12, chatInvite, new uz((Object) launchActivity4, j, (byte) 3));
                        }
                    } else {
                        g76Var = g76Var3;
                        launchActivity = launchActivity4;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity);
                        String M02 = kh6.M0(R.string.AppName, null);
                        de deVar32 = alertDialog$Builder2.a;
                        deVar32.S = M02;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                            deVar32.U = kh6.M0(2131750640, null);
                        } else if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED")) {
                            deVar32.S = kh6.M0(2131750833, null);
                            deVar32.U = kh6.M0(2131748890, null);
                        } else {
                            deVar32.U = kh6.M0(2131748813, null);
                        }
                        alertDialog$Builder2.j(kh6.M0(2131747497, null), null);
                        launchActivity.F0(alertDialog$Builder2);
                    }
                    try {
                        g76Var.run();
                        break;
                    } catch (Exception e5) {
                        mf4.g(e5, true);
                        return;
                    }
                }
                break;
            case 13:
                wm6 wm6Var = (wm6) obj6;
                String str14 = (String) obj3;
                pj0 pj0Var = (pj0) obj4;
                List list = (List) obj5;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                nn6 nn6Var = wm6Var.w;
                StringBuilder p = js8.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(lj0.i(pj0Var.a));
                mf4.b(p.toString());
                int i7 = pj0Var.a;
                if (i7 != 0) {
                    wm6Var.e = "BILLING_".concat(lj0.i(i7));
                    new m41(nn6Var.a0, null).H(R.raw.error, kh6.a0(null, null, 2131743466, lj0.i(pj0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    xw8 xw8Var = (xw8) list.get(0);
                    uw8 a = xw8Var.a();
                    TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = new TLRPC.TL_inputStorePaymentAuthCode();
                    tL_inputStorePaymentAuthCode.currency = a.c;
                    tL_inputStorePaymentAuthCode.amount = (long) (Math.pow(10.0d, lj0.h().g(tL_inputStorePaymentAuthCode.currency)) * (a.b / 1000000.0d));
                    tL_inputStorePaymentAuthCode.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    tL_inputStorePaymentAuthCode.phone_number = str16;
                    int i8 = this.d;
                    tL_inputStorePaymentAuthCode.premium_days = i8;
                    StringBuilder p2 = js8.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(tL_inputStorePaymentAuthCode.currency);
                    p2.append(" amount=");
                    p2.append(tL_inputStorePaymentAuthCode.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    mf4.b(p2.toString());
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentAuthCode;
                    i2 = ((e) nn6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_payments_canPurchaseStore, new fa1(wm6Var, a, i8, xw8Var, tL_inputStorePaymentAuthCode, str14, tL_payments_canPurchaseStore, (byte) 3), 10);
                    break;
                } else {
                    wm6Var.e = "PRODUCT_NOT_FOUND";
                    new m41(nn6Var.a0, null).H(R.raw.error, kh6.a0(null, null, 2131743466, "PRODUCT_NOT_FOUND"));
                    break;
                }
            case 14:
                ArrayList arrayList8 = (ArrayList) obj4;
                wn6 wn6Var = (wn6) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject8 = (TLObject) obj5;
                xi7 xi7Var2 = (xi7) obj;
                k77 k77Var = ((g77) obj6).h;
                if (k77Var.k0 != 0 && i3 == k77Var.j0 && k77Var.E != null && k77Var.y != null) {
                    k77Var.W(wn6Var, arrayList8, false);
                    if (tL_error5 == null) {
                        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject8;
                        xi7Var2.k4(tL_channels_channelParticipants.users, false);
                        xi7Var2.d4(tL_channels_channelParticipants.chats, false);
                        k77Var.y.isEmpty();
                        if (!tL_channels_channelParticipants.participants.isEmpty()) {
                            long e6 = njc.h(k77Var.f).e();
                            for (int i9 = 0; i9 < tL_channels_channelParticipants.participants.size(); i9++) {
                                long C1 = pa7.C1(tL_channels_channelParticipants.participants.get(i9).peer);
                                if (k77Var.E.h(C1) < 0 && ((C1 != 0 || k77Var.E.h(e6) < 0) && (k77Var.l0 || (C1 != e6 && C1 != 0)))) {
                                    if (C1 < 0) {
                                        TLRPC.Chat M03 = xi7Var2.M0(Long.valueOf(-C1));
                                        if (M03 == null) {
                                            break;
                                        } else {
                                            k77Var.y.add(M03);
                                        }
                                    } else {
                                        TLRPC.User X1 = xi7Var2.X1(Long.valueOf(C1));
                                        if (X1 == null) {
                                            break;
                                        } else {
                                            k77Var.y.add(X1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    k77Var.f();
                    k77Var.W.a(!k77Var.y.isEmpty());
                }
                k77Var.k0 = 0;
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
                    wz5 K = wz5.K(profileActivity, view);
                    K.Z(profileActivity.a.a1(view, false));
                    K.w = false;
                    K.b(R.drawable.msg_copy, kh6.M0(2131751725, null), new yb5(profileActivity, str17, i3, b2), false);
                    K.l(R.drawable.msg_translate, kh6.M0(2131743544, null), new nx8((Object) profileActivity, (Object) strArr, (Object) str18, (Object) str17, (byte) 0), zArr3[0]);
                    K.c0();
                    break;
                }
                break;
            case 16:
                StringBuilder sb2 = new StringBuilder();
                j07.u(sb2, xi7.s1(i3).P2, "/", (String) obj3, "/c/");
                sb2.append(((TL_stars.TL_starGiftCollection) obj4).collection_id);
                String sb3 = sb2.toString();
                new z19((goa) obj6, (Context) obj5, sb3, sb3, (iwb) obj2, (e) obj).show();
                break;
            case 17:
                qfa qfaVar = (qfa) obj6;
                TLObject tLObject9 = (TLObject) obj5;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj4;
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) obj2;
                cfa cfaVar = (cfa) obj;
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
                    TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) cfaVar.c;
                    if (i3 >= 0 && i3 < tL_messages_sendMultiMedia.multi_media.size()) {
                        tL_messages_sendMultiMedia.multi_media.get(i3).media = tL_inputMediaUploadedPhoto;
                    }
                    ArrayList arrayList9 = cfaVar.A;
                    if (arrayList9 != null && i3 >= 0 && i3 < arrayList9.size()) {
                        cfaVar.A.set(i3, tL_inputMediaUploadedPhoto);
                    }
                    cfaVar.j = null;
                    cfaVar.i = null;
                    HashMap hashMap = cfaVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    qfaVar.z0(cfaVar, tL_inputMediaUploadedPhoto, null, str19);
                    break;
                } else {
                    cfaVar.c();
                    break;
                }
                break;
            default:
                TLObject tLObject10 = (TLObject) obj5;
                TLRPC.Document document2 = (TLRPC.Document) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = (TLRPC.TL_stickers_addStickerToSet) obj;
                ((de) obj6).dismiss();
                if (tLObject10 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject10;
                    dy6.d0(i3).M1(tL_messages_stickerSet, true);
                    if (!dy6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                        dy6.d0(i3).i2(null, tLObject10, 2, null, false, false);
                    }
                    bm.g3(new fqa(tLObject10, document2, b2), 250L);
                    break;
                } else if (tL_error6 != null) {
                    if (ig4.r(tL_error6.text)) {
                        ig4.n(i3).u(new Object[]{tL_stickers_addStickerToSet}, obj2);
                        break;
                    } else {
                        m41.e0(tL_error6);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ou(de deVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = deVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tL_stickers_addStickerToSet;
    }

    public /* synthetic */ ou(zw0 zw0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, vw0 vw0Var, xw0 xw0Var) {
        this.a = (byte) 1;
        this.e = zw0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = vw0Var;
        this.n = xw0Var;
    }

    public /* synthetic */ ou(wm6 wm6Var, String str, pj0 pj0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = wm6Var;
        this.b = str;
        this.f = pj0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ ou(g77 g77Var, int i, ArrayList arrayList, wn6 wn6Var, TLRPC.TL_error tL_error, TLObject tLObject, xi7 xi7Var) {
        this.a = (byte) 14;
        this.e = g77Var;
        this.d = i;
        this.f = arrayList;
        this.b = wn6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = xi7Var;
    }

    public /* synthetic */ ou(zu7 zu7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = zu7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ ou(goa goaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, iwb iwbVar, e eVar) {
        this.a = (byte) 16;
        this.e = goaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = iwbVar;
        this.n = eVar;
    }

    public /* synthetic */ ou(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ ou(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ ou(TLObject tLObject, de deVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, iwb iwbVar, th5 th5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = deVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = iwbVar;
        this.n = th5Var;
    }

    public /* synthetic */ ou(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, yo1 yo1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = yo1Var;
    }

    public /* synthetic */ ou(c cVar, nwc nwcVar, xu9 xu9Var, ArrayList arrayList, ArrayList arrayList2, int i, hwc hwcVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = nwcVar;
        this.c = xu9Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = hwcVar;
    }

    public /* synthetic */ ou(LaunchActivity launchActivity, TLObject tLObject, int i, bm3 bm3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = bm3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public /* synthetic */ ou(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, de deVar, g76 g76Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = deVar;
        this.n = g76Var;
        this.b = str;
    }

    public /* synthetic */ ou(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, g76 g76Var, int i, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = g76Var;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ ou(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
