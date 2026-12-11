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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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

    public /* synthetic */ ou(ce ceVar, u11 u11Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = ceVar;
        this.f = u11Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    /* JADX WARN: Code restructure failed: missing block: B:161:0x0441, code lost:
    
        if (r13.chat.has_geo != false) goto L141;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0543  */
    /* JADX WARN: Type inference failed for: r0v39, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v17, types: [android.app.Activity, di0, org.telegram.ui.LaunchActivity] */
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
        ql8 ql8Var;
        JSONObject jSONObject;
        TL_wallet.tonConnectSession tonconnectsession;
        JSONObject put;
        b76 b76Var;
        p pVar;
        m41 b0;
        int i;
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
                ru ruVar = (ru) obj4;
                TLObject tLObject = (TLObject) obj5;
                String str = (String) obj3;
                mu muVar = (mu) obj2;
                TLRPC.TL_messages_getWebPage tL_messages_getWebPage = (TLRPC.TL_messages_getWebPage) obj;
                if (oVar.H0 != 0 && i3 == oVar.J0) {
                    if (ruVar != null) {
                        ruVar.b();
                    }
                    oVar.H0 = 0;
                    oVar.Z(false);
                    if (oVar.W) {
                        if (tLObject instanceof TLRPC.TL_messages_webPage) {
                            TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                            li7.s1(oVar.Y).k4(tL_messages_webPage.users, false);
                            li7.s1(oVar.Y).d4(tL_messages_webPage.chats, false);
                            TLRPC.WebPage webPage = tL_messages_webPage.webpage;
                            if (webPage == null || !(webPage.cached_page instanceof TL_iv.TL_page)) {
                                if (!((Boolean) muVar.run()).booleanValue()) {
                                    if (li7.s1(oVar.Y).T2(tL_messages_getWebPage.url)) {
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
                                if (li7.s1(oVar.Y).T2(tL_messages_getWebPage.url)) {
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
                    lf4.g(e, true);
                    zw0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj5;
                ce ceVar = (ce) obj6;
                Context context = (Context) obj4;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) obj3;
                ewb ewbVar = (ewb) obj2;
                th5 th5Var = (th5) obj;
                if (tLObject3 instanceof TL_phone.exportedGroupCallInvite) {
                    ceVar.dismiss();
                    ta1.n0(context, this.d, exportgroupcallinvite.call, ((TL_phone.exportedGroupCallInvite) tLObject3).link, ewbVar, true, true);
                } else {
                    ceVar.dismiss();
                }
                am.f3(th5Var);
                break;
            case 3:
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) obj6;
                TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                togglegroupcallsettings.call = inputGroupCall;
                togglegroupcallsettings.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(togglegroupcallsettings, new fa1(i4, inputGroupCall, (String[]) obj4, (FrameLayout) obj5, (hc6) obj3, (vy0) obj2, (ewb) obj));
                break;
            case 4:
                c cVar2 = (c) obj6;
                ewc ewcVar = (ewc) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                yvc yvcVar = (yvc) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                ql8 b6 = chatActivityEnterView.E3.b6(ewcVar, (a55) obj5);
                if (b6 == null) {
                    am.E2(ewcVar);
                    break;
                } else {
                    int I0 = chatActivityEnterView.I0(jwb.E8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        awc awcVar = i5 < arrayList2.size() ? (awc) arrayList2.get(i5) : null;
                        if (awcVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            r63 r63Var = kp3.J0;
                            b6.d(new m7(context2, charSequence, null, I0, z), 44, new ae((Object) yvcVar, i5, (byte) 23));
                            cVar = cVar2;
                            ql8Var = b6;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = awcVar.a;
                            boolean z2 = i5 == i3;
                            r63 r63Var2 = kp3.J0;
                            m7 m7Var = new m7(context3, charSequence2, str3, I0, z2);
                            b6.d(m7Var, 54, null);
                            cVar = cVar2;
                            ql8Var = b6;
                            m7Var.setOnClickListener(new cg((Object) cVar, (Object) awcVar, I0, (Object) ql8Var, (byte) 2));
                        }
                        i5++;
                        b6 = ql8Var;
                        cVar2 = cVar;
                    }
                    ql8 ql8Var2 = b6;
                    ql8Var2.J = new jp1(ewcVar, (byte) 17);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    ql8Var2.F = iArr[1];
                    ql8Var2.H = am.M(316.0f);
                    ql8Var2.m();
                    break;
                }
            case 5:
                TLObject tLObject4 = (TLObject) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                AtomicInteger atomicInteger = (AtomicInteger) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                wo1 wo1Var = (wo1) obj;
                if (((TLRPC.TL_error) obj6) == null && (tLObject4 instanceof TLRPC.TL_channels_channelParticipants)) {
                    arrayList3.set(i3, (TLRPC.TL_channels_channelParticipants) tLObject4);
                }
                atomicInteger.getAndIncrement();
                if (atomicInteger.get() == arrayList4.size()) {
                    wo1Var.run();
                    break;
                }
                break;
            case 6:
                la5 la5Var = (la5) obj6;
                ha5 ha5Var = (ha5) obj4;
                String str4 = (String) obj3;
                g85 g85Var = (g85) obj2;
                xkc xkcVar = (xkc) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = ha5Var.d;
                    tonconnectsession = ha5Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj5);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(g85Var, tonconnectsession, ha5Var.h, ha5Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", ha5Var.i).put("disconnect", i3 < 0 && "disconnect".equals(ha5Var.e));
                } catch (Exception e2) {
                    jSONObject = null;
                    r5 = la5.h("encrypt response", e2);
                }
                if (!li7.s1(la5Var.a).a4.edit().putString(la5.k(tonconnectsession.id, ha5Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                am.f3(new v15((Object) la5Var, (Object) jSONObject, (Object) xkcVar, (Object) r5, (Object) ha5Var, (byte) 4));
                break;
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj6;
                Context context4 = (Context) obj4;
                TLRPC.User user = (TLRPC.User) obj5;
                JSONObject jSONObject4 = (JSONObject) obj3;
                ewb ewbVar2 = (ewb) obj2;
                wa5 wa5Var = (wa5) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i6 = this.d;
                    org.telegram.ui.Wallet.c D = org.telegram.ui.Wallet.c.D(i6);
                    String y = D.y();
                    byte[] E = D.E();
                    if (y == null || E == null || D.b == null) {
                        m41.c0(jh6.M0(2131742436, null));
                        wa5Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                la5.G(y, jSONObject5);
                                za5.c(context4, i6, user, jSONObject5, y, (byte[]) E.clone(), ewbVar2, wa5Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                la5.I(jSONObject6, y, currentTime);
                                za5.d(context4, i6, user, new ka5(jSONObject6), y, (byte[]) E.clone(), ewbVar2, wa5Var);
                            }
                            break;
                        } catch (Exception e3) {
                            m41.c0(la5.h("widget call", e3));
                            wa5Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                bh5.a((ce) obj6, (u11) obj4, (TLObject) obj5, this.d, (Activity) obj3, (TLRPC.TL_inputGroupCallSlug) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                TLObject tLObject5 = (TLObject) obj5;
                u11 u11Var = (u11) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                li7 li7Var = (li7) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.D1;
                if (tLObject5 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject5;
                    li7Var.j4(user2, false, false);
                    if (rjc.D(user2)) {
                        if (u11Var != null) {
                            u11Var.b();
                        }
                        launchActivity.m0(i3, user2.id, null);
                        break;
                    } else {
                        launchActivity.X(i3, user2, str6, u11Var);
                        break;
                    }
                } else {
                    if (u11Var != null) {
                        u11Var.b();
                    }
                    StringBuilder sb = new StringBuilder("cant import contact token, err=");
                    sb.append(tL_error2 == null ? null : tL_error2.text);
                    lf4.d(sb.toString());
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        gwb.x(null, 2131747796, m41.b0(Q), null);
                        break;
                    }
                }
                break;
            case 10:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                am3 am3Var = (am3) obj4;
                e eVar = (e) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.D1;
                if (((TLObject) obj5) instanceof TLRPC.TL_boolTrue) {
                    rx6.d0(i3).H0(false, true, new v15((Object) launchActivity2, (Object) am3Var, (Object) eVar, (Object) user3, (Object) str8, (byte) 12));
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                TLObject tLObject6 = (TLObject) obj5;
                ce ceVar2 = (ce) obj2;
                b76 b76Var2 = (b76) obj;
                String str10 = (String) obj3;
                String str11 = LaunchActivity.D1;
                ArrayList arrayList5 = launchActivity3.e0;
                if (!launchActivity3.isFinishing()) {
                    if (tL_error3 != null) {
                        b76Var = b76Var2;
                        if (tL_error3.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.S() != null) {
                            ku2.u(null, 2131748882, m41.b0(LaunchActivity.S()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity3);
                        String M0 = jh6.M0(R.string.AppName, null);
                        ce ceVar3 = alertDialog$Builder.a;
                        ceVar3.S = M0;
                        if (!tL_error3.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                        launchActivity3.F0(alertDialog$Builder);
                    } else if (launchActivity3.p0 != null) {
                        TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                        TLRPC.Chat chat = chatInvite.chat;
                        if (chat != null) {
                            if (ve2.l0(chat)) {
                                TLRPC.Chat chat2 = chatInvite.chat;
                                if (!chat2.kicked) {
                                    if (!ve2.t0(chat2)) {
                                        if (!(chatInvite instanceof TLRPC.TL_chatInvitePeek)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            li7.s1(i3).b4(chatInvite.chat, false);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(chatInvite.chat);
                            zk7.a0(i3).o1(null, arrayList6, false, true);
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatInvite.chat.id);
                            if (arrayList5.isEmpty() || li7.s1(i3).C(bundle, (e) j10.g(1, arrayList5), null, null)) {
                                boolean[] zArr2 = new boolean[1];
                                ceVar2.setOnCancelListener(new kp1(zArr2, r8 == true ? 1 : 0));
                                if (!chatInvite.chat.forum) {
                                    li7.s1(i3).r0(-chatInvite.chat.id, 0, new l76(launchActivity3, b76Var2, zArr2, bundle, chatInvite));
                                    break;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", chatInvite.chat.id);
                                    launchActivity3.t0(z7c.H0(launchActivity3, bundle2));
                                }
                            }
                            b76Var = b76Var2;
                        }
                        b76Var = b76Var2;
                        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                        if (tL_starsSubscriptionPricing == null || chatInvite.can_refulfill_subscription) {
                            e eVar2 = (e) j10.g(1, arrayList5);
                            eVar2.showDialog(new x16(launchActivity3, chatInvite, str10, eVar2, eVar2 instanceof hw1 ? ((hw1) eVar2).Ha : null));
                        } else {
                            long j = tL_starsSubscriptionPricing.amount;
                            li7.s1(i3).b4(chatInvite.chat, false);
                            o5b.v(launchActivity3.P, false).i0(str10, chatInvite, new sz((Object) launchActivity3, j, (byte) 3));
                        }
                    } else {
                        b76Var = b76Var2;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity3);
                        String M02 = jh6.M0(R.string.AppName, null);
                        ce ceVar32 = alertDialog$Builder2.a;
                        ceVar32.S = M02;
                        if (!tL_error3.text.startsWith("FLOOD_WAIT")) {
                            ceVar32.U = jh6.M0(2131750641, null);
                        } else if (tL_error3.text.startsWith("INVITE_HASH_EXPIRED")) {
                            ceVar32.S = jh6.M0(2131750834, null);
                            ceVar32.U = jh6.M0(2131748882, null);
                        } else {
                            ceVar32.U = jh6.M0(2131748805, null);
                        }
                        alertDialog$Builder2.j(jh6.M0(2131747489, null), null);
                        launchActivity3.F0(alertDialog$Builder2);
                    }
                    try {
                        b76Var.run();
                        break;
                    } catch (Exception e4) {
                        lf4.g(e4, true);
                        return;
                    }
                }
                break;
            case 12:
                ?? r14 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                TLObject tLObject7 = (TLObject) obj5;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj2;
                b76 b76Var3 = (b76) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.D1;
                if (tL_error4 != null) {
                    boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error4.text);
                    ArrayList arrayList7 = r14.e0;
                    if (equalsIgnoreCase) {
                        b0 = m41.b0((e) j10.g(1, arrayList7));
                        i = 2131747053;
                    } else {
                        b0 = m41.b0((e) j10.g(1, arrayList7));
                        i = 2131747054;
                    }
                    gwb.x(null, i, b0, null);
                } else if (!r14.isFinishing()) {
                    if (tLObject7 instanceof TLRPC.TL_payments_paymentFormStars) {
                        ica icaVar = r14.Y0;
                        r14.Y0 = null;
                        o5b.v(r14.P, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject7, new l56(b76Var3, r82 == true ? 1 : 0), new t56(icaVar, b3));
                        break;
                    } else {
                        if (tLObject7 instanceof TLRPC.PaymentForm) {
                            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject7;
                            li7.s1(i3).k4(paymentForm.users, false);
                            pVar = new p(paymentForm, null, str12, r14.N().getLastFragment());
                        } else {
                            pVar = tLObject7 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject7) : null;
                        }
                        if (pVar != null) {
                            ica icaVar2 = r14.Y0;
                            if (icaVar2 != null) {
                                r14.Y0 = null;
                                pVar.a1 = new u56(icaVar2, b3);
                            }
                            r14.t0(pVar);
                        }
                    }
                }
                try {
                    b76Var3.run();
                    break;
                } catch (Exception e5) {
                    lf4.g(e5, true);
                    return;
                }
            case 13:
                wm6 wm6Var = (wm6) obj6;
                String str14 = (String) obj3;
                qj0 qj0Var = (qj0) obj4;
                List list = (List) obj5;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                nn6 nn6Var = wm6Var.w;
                StringBuilder p = zr8.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(mj0.i(qj0Var.a));
                lf4.b(p.toString());
                int i7 = qj0Var.a;
                if (i7 != 0) {
                    wm6Var.e = "BILLING_".concat(mj0.i(i7));
                    new m41(nn6Var.a0, null).H(R.raw.error, jh6.a0(null, null, 2131743452, mj0.i(qj0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    ow8 ow8Var = (ow8) list.get(0);
                    lw8 a = ow8Var.a();
                    TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = new TLRPC.TL_inputStorePaymentAuthCode();
                    tL_inputStorePaymentAuthCode.currency = a.c;
                    tL_inputStorePaymentAuthCode.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_inputStorePaymentAuthCode.currency)) * (a.b / 1000000.0d));
                    tL_inputStorePaymentAuthCode.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    tL_inputStorePaymentAuthCode.phone_number = str16;
                    int i8 = this.d;
                    tL_inputStorePaymentAuthCode.premium_days = i8;
                    StringBuilder p2 = zr8.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(tL_inputStorePaymentAuthCode.currency);
                    p2.append(" amount=");
                    p2.append(tL_inputStorePaymentAuthCode.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    lf4.b(p2.toString());
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentAuthCode;
                    i2 = ((e) nn6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_payments_canPurchaseStore, new fa1(wm6Var, a, i8, ow8Var, tL_inputStorePaymentAuthCode, str14, tL_payments_canPurchaseStore, (byte) 3), 10);
                    break;
                } else {
                    wm6Var.e = "PRODUCT_NOT_FOUND";
                    new m41(nn6Var.a0, null).H(R.raw.error, jh6.a0(null, null, 2131743452, "PRODUCT_NOT_FOUND"));
                    break;
                }
            case 14:
                ArrayList arrayList8 = (ArrayList) obj4;
                vn6 vn6Var = (vn6) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject8 = (TLObject) obj5;
                li7 li7Var2 = (li7) obj;
                y67 y67Var = ((u67) obj6).h;
                if (y67Var.k0 != 0 && i3 == y67Var.j0 && y67Var.E != null && y67Var.y != null) {
                    y67Var.W(vn6Var, arrayList8, false);
                    if (tL_error5 == null) {
                        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject8;
                        li7Var2.k4(tL_channels_channelParticipants.users, false);
                        li7Var2.d4(tL_channels_channelParticipants.chats, false);
                        y67Var.y.isEmpty();
                        if (!tL_channels_channelParticipants.participants.isEmpty()) {
                            long e6 = djc.h(y67Var.f).e();
                            for (int i9 = 0; i9 < tL_channels_channelParticipants.participants.size(); i9++) {
                                long C1 = ca7.C1(tL_channels_channelParticipants.participants.get(i9).peer);
                                if (y67Var.E.h(C1) < 0 && ((C1 != 0 || y67Var.E.h(e6) < 0) && (y67Var.l0 || (C1 != e6 && C1 != 0)))) {
                                    if (C1 < 0) {
                                        TLRPC.Chat M03 = li7Var2.M0(Long.valueOf(-C1));
                                        if (M03 == null) {
                                            break;
                                        } else {
                                            y67Var.y.add(M03);
                                        }
                                    } else {
                                        TLRPC.User X1 = li7Var2.X1(Long.valueOf(C1));
                                        if (X1 == null) {
                                            break;
                                        } else {
                                            y67Var.y.add(X1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    y67Var.f();
                    y67Var.W.a(!y67Var.y.isEmpty());
                }
                y67Var.k0 = 0;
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
                    uz5 K = uz5.K(profileActivity, view);
                    K.Z(profileActivity.a.a1(view, false));
                    K.w = false;
                    K.b(R.drawable.msg_copy, jh6.M0(2131751726, null), new yb5(profileActivity, str17, i3, b2), false);
                    K.l(R.drawable.msg_translate, jh6.M0(2131743530, null), new ex8((Object) profileActivity, (Object) strArr, (Object) str18, (Object) str17, (byte) 0), zArr3[0]);
                    K.c0();
                    break;
                }
                break;
            case 16:
                StringBuilder sb2 = new StringBuilder();
                xz6.u(sb2, li7.s1(i3).P2, "/", (String) obj3, "/c/");
                sb2.append(((TL_stars.TL_starGiftCollection) obj4).collection_id);
                String sb3 = sb2.toString();
                new o19((aoa) obj6, (Context) obj5, sb3, sb3, (ewb) obj2, (e) obj).show();
                break;
            case 17:
                ifa ifaVar = (ifa) obj6;
                TLObject tLObject9 = (TLObject) obj5;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj4;
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) obj2;
                uea ueaVar = (uea) obj;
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
                    TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) ueaVar.c;
                    if (i3 >= 0 && i3 < tL_messages_sendMultiMedia.multi_media.size()) {
                        tL_messages_sendMultiMedia.multi_media.get(i3).media = tL_inputMediaUploadedPhoto;
                    }
                    ArrayList arrayList9 = ueaVar.A;
                    if (arrayList9 != null && i3 >= 0 && i3 < arrayList9.size()) {
                        ueaVar.A.set(i3, tL_inputMediaUploadedPhoto);
                    }
                    ueaVar.j = null;
                    ueaVar.i = null;
                    HashMap hashMap = ueaVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    ifaVar.z0(ueaVar, tL_inputMediaUploadedPhoto, null, str19);
                    break;
                } else {
                    ueaVar.c();
                    break;
                }
                break;
            default:
                TLObject tLObject10 = (TLObject) obj5;
                TLRPC.Document document2 = (TLRPC.Document) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = (TLRPC.TL_stickers_addStickerToSet) obj;
                ((ce) obj6).dismiss();
                if (tLObject10 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject10;
                    rx6.d0(i3).M1(tL_messages_stickerSet, true);
                    if (!rx6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                        rx6.d0(i3).i2(null, tLObject10, 2, null, false, false);
                    }
                    am.g3(new zpa(tLObject10, document2, b2), 250L);
                    break;
                } else if (tL_error6 != null) {
                    if (hg4.r(tL_error6.text)) {
                        hg4.n(i3).u(new Object[]{tL_stickers_addStickerToSet}, obj2);
                        break;
                    } else {
                        m41.e0(tL_error6);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ou(ce ceVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = ceVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tL_stickers_addStickerToSet;
    }

    public /* synthetic */ ou(zw0 zw0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, uw0 uw0Var, ww0 ww0Var) {
        this.a = (byte) 1;
        this.e = zw0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = uw0Var;
        this.n = ww0Var;
    }

    public /* synthetic */ ou(wm6 wm6Var, String str, qj0 qj0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = wm6Var;
        this.b = str;
        this.f = qj0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ ou(u67 u67Var, int i, ArrayList arrayList, vn6 vn6Var, TLRPC.TL_error tL_error, TLObject tLObject, li7 li7Var) {
        this.a = (byte) 14;
        this.e = u67Var;
        this.d = i;
        this.f = arrayList;
        this.b = vn6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = li7Var;
    }

    public /* synthetic */ ou(nu7 nu7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = nu7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ ou(aoa aoaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, ewb ewbVar, e eVar) {
        this.a = (byte) 16;
        this.e = aoaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = ewbVar;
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

    public /* synthetic */ ou(TLObject tLObject, ce ceVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, ewb ewbVar, th5 th5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = ceVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = ewbVar;
        this.n = th5Var;
    }

    public /* synthetic */ ou(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, wo1 wo1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = wo1Var;
    }

    public /* synthetic */ ou(c cVar, ewc ewcVar, a55 a55Var, ArrayList arrayList, ArrayList arrayList2, int i, yvc yvcVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = ewcVar;
        this.c = a55Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = yvcVar;
    }

    public /* synthetic */ ou(LaunchActivity launchActivity, TLObject tLObject, int i, am3 am3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = am3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public /* synthetic */ ou(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, ce ceVar, b76 b76Var, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = ceVar;
        this.n = b76Var;
        this.b = str;
    }

    public /* synthetic */ ou(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, b76 b76Var, int i, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = b76Var;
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
