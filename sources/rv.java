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
import org.telegram.tlgen.TLMethod_messages_getWebPage;
import org.telegram.tlgen.TLMethod_messages_sendMultiMedia;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.tlgen.TLMethod_stickers_addStickerToSet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.o;
import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rv implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ rv(ef efVar, l31 l31Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = efVar;
        this.f = l31Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x043d, code lost:
    
        if (r11.chat.has_geo != false) goto L140;
     */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x053d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        c cVar;
        yu8 yu8Var;
        String h;
        JSONObject jSONObject;
        TL_wallet.tonConnectSession tonconnectsession;
        JSONObject put;
        p pVar;
        d61 b0;
        int i;
        int i2;
        byte b = this.a;
        int i3 = this.d;
        char c = 1;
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
                uv uvVar = (uv) obj5;
                TLObject tLObject = (TLObject) obj4;
                String str = (String) obj3;
                pv pvVar = (pv) obj2;
                TLMethod_messages_getWebPage tLMethod_messages_getWebPage = (TLMethod_messages_getWebPage) obj;
                if (oVar.K0 != 0 && i3 == oVar.M0) {
                    if (uvVar != null) {
                        uvVar.b();
                    }
                    oVar.K0 = 0;
                    oVar.Z(false);
                    if (oVar.Z) {
                        if (tLObject instanceof TLRPC.TL_messages_webPage) {
                            TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                            pq7.v1(oVar.b0).o4(tL_messages_webPage.users, false);
                            pq7.v1(oVar.b0).h4(tL_messages_webPage.chats, false);
                            TLRPC.WebPage webPage = tL_messages_webPage.webpage;
                            if (webPage == null || !(webPage.cached_page instanceof TL_iv.TL_page)) {
                                if (!((Boolean) pvVar.run()).booleanValue()) {
                                    if (pq7.v1(oVar.b0).W2(tLMethod_messages_getWebPage.url)) {
                                        oVar.d(1, tLMethod_messages_getWebPage.url);
                                        break;
                                    } else {
                                        m31.u(oVar.P, tLMethod_messages_getWebPage.url);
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
                            if (!((Boolean) pvVar.run()).booleanValue()) {
                                if (pq7.v1(oVar.b0).W2(tLMethod_messages_getWebPage.url)) {
                                    oVar.d(1, tLMethod_messages_getWebPage.url);
                                    break;
                                } else {
                                    m31.u(oVar.P, tLMethod_messages_getWebPage.url);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                my0 my0Var = (my0) obj6;
                String str2 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                hy0 hy0Var = (hy0) obj2;
                jy0 jy0Var = (jy0) obj;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("req_id", str2);
                    if (tLObject2 instanceof TLRPC.TL_dataJSON) {
                        jSONObject2.put("result", new JSONTokener(((TLRPC.TL_dataJSON) tLObject2).data).nextValue());
                    } else if (tL_error != null) {
                        jSONObject2.put("error", tL_error.text);
                    }
                    my0.t(i3, hy0Var, jy0Var, "custom_method_invoked", jSONObject2);
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    my0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj4;
                ef efVar = (ef) obj6;
                Context context = (Context) obj5;
                TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = (TLMethod_phone_exportGroupCallInvite) obj3;
                h8c h8cVar = (h8c) obj2;
                to5 to5Var = (to5) obj;
                if (tLObject3 instanceof TL_phone.exportedGroupCallInvite) {
                    efVar.dismiss();
                    mc1.t0(context, this.d, tLMethod_phone_exportGroupCallInvite.call, ((TL_phone.exportedGroupCallInvite) tLObject3).link, h8cVar, true, true);
                } else {
                    efVar.dismiss();
                }
                cn.g3(to5Var);
                break;
            case 3:
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) obj6;
                TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                togglegroupcallsettings.call = inputGroupCall;
                togglegroupcallsettings.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(togglegroupcallsettings, new yb1(i4, inputGroupCall, (String[]) obj5, (FrameLayout) obj4, (vj6) obj3, (i01) obj2, (h8c) obj));
                break;
            case 4:
                c cVar2 = (c) obj6;
                fbd fbdVar = (fbd) obj5;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                yad yadVar = (yad) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                yu8 g6 = chatActivityEnterView.H3.g6(fbdVar, (qb5) obj4);
                if (g6 == null) {
                    cn.F2(fbdVar);
                    break;
                } else {
                    int M0 = chatActivityEnterView.M0(l8c.y8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        abd abdVar = i5 < arrayList2.size() ? (abd) arrayList2.get(i5) : null;
                        if (abdVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            m93 m93Var = ut3.M0;
                            g6.e(new m7(context2, charSequence, null, M0, z), 44, new cf((Object) yadVar, i5, (byte) 23));
                            cVar = cVar2;
                            yu8Var = g6;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = abdVar.a;
                            boolean z2 = i5 == i3;
                            m93 m93Var2 = ut3.M0;
                            m7 m7Var = new m7(context3, charSequence2, str3, M0, z2);
                            g6.e(m7Var, 54, null);
                            cVar = cVar2;
                            yu8Var = g6;
                            m7Var.setOnClickListener(new eh((Object) cVar, (Object) abdVar, M0, (Object) yu8Var, (byte) 2));
                        }
                        i5++;
                        g6 = yu8Var;
                        cVar2 = cVar;
                    }
                    yu8 yu8Var2 = g6;
                    yu8Var2.M = new zq1(fbdVar, (byte) 18);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    yu8Var2.I = iArr[1];
                    yu8Var2.K = cn.M(316.0f);
                    yu8Var2.n();
                    break;
                }
            case 5:
                TLObject tLObject4 = (TLObject) obj4;
                ArrayList arrayList3 = (ArrayList) obj5;
                AtomicInteger atomicInteger = (AtomicInteger) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                jr1 jr1Var = (jr1) obj;
                if (((TLRPC.TL_error) obj6) == null && (tLObject4 instanceof TLRPC.TL_channels_channelParticipants)) {
                    arrayList3.set(i3, (TLRPC.TL_channels_channelParticipants) tLObject4);
                }
                atomicInteger.getAndIncrement();
                if (atomicInteger.get() == arrayList4.size()) {
                    jr1Var.run();
                    break;
                }
                break;
            case 6:
                fh5 fh5Var = (fh5) obj6;
                bh5 bh5Var = (bh5) obj5;
                String str4 = (String) obj3;
                ye5 ye5Var = (ye5) obj2;
                kyc kycVar = (kyc) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = bh5Var.d;
                    tonconnectsession = bh5Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj4);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(ye5Var, tonconnectsession, bh5Var.h, bh5Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", bh5Var.i).put("disconnect", i3 < 0 && "disconnect".equals(bh5Var.e));
                } catch (Exception e2) {
                    h = fh5.h("encrypt response", e2);
                    jSONObject = null;
                }
                if (!pq7.v1(fh5Var.a).d4.edit().putString(fh5.k(tonconnectsession.id, bh5Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                h = null;
                cn.g3(new p75((Object) fh5Var, (Object) jSONObject, (Object) kycVar, (Object) h, (Object) bh5Var, (byte) 5));
                break;
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj6;
                Context context4 = (Context) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                JSONObject jSONObject4 = (JSONObject) obj3;
                h8c h8cVar2 = (h8c) obj2;
                qh5 qh5Var = (qh5) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i6 = this.d;
                    org.telegram.ui.Wallet.c F = org.telegram.ui.Wallet.c.F(i6);
                    String A = F.A();
                    byte[] G = F.G();
                    if (A == null || G == null || F.b == null) {
                        d61.c0(xo6.M0(2131742302, null));
                        qh5Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                fh5.G(A, jSONObject5);
                                th5.c(context4, i6, user, jSONObject5, A, (byte[]) G.clone(), h8cVar2, qh5Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                fh5.I(jSONObject6, A, currentTime);
                                th5.d(context4, i6, user, new eh5(jSONObject6), A, (byte[]) G.clone(), h8cVar2, qh5Var);
                            }
                            break;
                        } catch (Exception e3) {
                            d61.c0(fh5.h("widget call", e3));
                            qh5Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                bo5.a((ef) obj6, (l31) obj5, (TLObject) obj4, this.d, (Activity) obj3, (TLRPC.TL_inputGroupCallSlug) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj2;
                pc6 pc6Var = (pc6) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.J1;
                if (tL_error2 != null) {
                    boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error2.text);
                    ArrayList arrayList5 = launchActivity.h0;
                    if (equalsIgnoreCase) {
                        b0 = d61.b0((e) y50.g(1, arrayList5));
                        i = 2131746957;
                    } else {
                        b0 = d61.b0((e) y50.g(1, arrayList5));
                        i = 2131746958;
                    }
                    xyb.v(null, i, b0, null);
                } else if (!launchActivity.isFinishing()) {
                    if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                        ena enaVar = launchActivity.b1;
                        launchActivity.b1 = null;
                        ygb.v(launchActivity.S, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject5, new dd6(pc6Var, b2), new ed6(enaVar, b2));
                        break;
                    } else {
                        if (tLObject5 instanceof TLRPC.PaymentForm) {
                            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject5;
                            pq7.v1(i3).o4(paymentForm.users, false);
                            pVar = new p(paymentForm, null, str6, launchActivity.O().getLastFragment());
                        } else {
                            pVar = tLObject5 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject5) : null;
                        }
                        if (pVar != null) {
                            ena enaVar2 = launchActivity.b1;
                            if (enaVar2 != null) {
                                launchActivity.b1 = null;
                                pVar.d1 = new fd6(enaVar2, b2);
                            }
                            launchActivity.u0(pVar);
                        }
                    }
                }
                try {
                    pc6Var.run();
                    break;
                } catch (Exception e4) {
                    tk4.g(e4, true);
                    return;
                }
            case 10:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj5;
                TLObject tLObject6 = (TLObject) obj4;
                ef efVar2 = (ef) obj2;
                pc6 pc6Var2 = (pc6) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.J1;
                ArrayList arrayList6 = launchActivity2.h0;
                if (!launchActivity2.isFinishing()) {
                    if (tL_error3 == null) {
                        if (launchActivity2.s0 != null) {
                            TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                            TLRPC.Chat chat = chatInvite.chat;
                            if (chat != null) {
                                if (hh2.l0(chat)) {
                                    TLRPC.Chat chat2 = chatInvite.chat;
                                    if (!chat2.kicked) {
                                        if (!hh2.t0(chat2)) {
                                            if (!(chatInvite instanceof TLRPC.TL_chatInvitePeek)) {
                                                break;
                                            }
                                        }
                                    }
                                }
                                pq7.v1(i3).f4(chatInvite.chat, false);
                                ArrayList arrayList7 = new ArrayList();
                                arrayList7.add(chatInvite.chat);
                                et7.a0(i3).q1(null, arrayList7, false, true);
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", chatInvite.chat.id);
                                if (arrayList6.isEmpty() || pq7.v1(i3).C(bundle, (e) y50.g(1, arrayList6), null, null)) {
                                    boolean[] zArr2 = new boolean[1];
                                    efVar2.setOnCancelListener(new cr1(zArr2, c == true ? 1 : 0));
                                    if (!chatInvite.chat.forum) {
                                        pq7.v1(i3).r0(-chatInvite.chat.id, 0, new af6(launchActivity2, pc6Var2, zArr2, bundle, chatInvite));
                                        break;
                                    } else {
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putLong("chat_id", chatInvite.chat.id);
                                        launchActivity2.u0(qkc.O0(launchActivity2, bundle2));
                                    }
                                }
                            }
                            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                            if (tL_starsSubscriptionPricing == null || chatInvite.can_refulfill_subscription) {
                                e eVar = (e) y50.g(1, arrayList6);
                                eVar.showDialog(new l96(launchActivity2, chatInvite, str8, eVar, eVar instanceof yx1 ? ((yx1) eVar).Ma : null));
                            } else {
                                long j = tL_starsSubscriptionPricing.amount;
                                pq7.v1(i3).f4(chatInvite.chat, false);
                                ygb.v(launchActivity2.S, false).i0(str8, chatInvite, new a10((Object) launchActivity2, j, (byte) 3));
                            }
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity2);
                        String M02 = xo6.M0(R.string.AppName, null);
                        ef efVar3 = alertDialog$Builder.a;
                        efVar3.V = M02;
                        if (!tL_error3.text.startsWith("FLOOD_WAIT")) {
                            efVar3.X = xo6.M0(2131750605, null);
                        } else if (tL_error3.text.startsWith("INVITE_HASH_EXPIRED")) {
                            efVar3.V = xo6.M0(2131750798, null);
                            efVar3.X = xo6.M0(2131748791, null);
                        } else {
                            efVar3.X = xo6.M0(2131748714, null);
                        }
                        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                        launchActivity2.G0(alertDialog$Builder);
                    } else {
                        if (tL_error3.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.T() != null) {
                            ax2.v(null, 2131748791, d61.b0(LaunchActivity.T()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity2);
                        String M022 = xo6.M0(R.string.AppName, null);
                        ef efVar32 = alertDialog$Builder2.a;
                        efVar32.V = M022;
                        if (!tL_error3.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder2.j(xo6.M0(2131747393, null), null);
                        launchActivity2.G0(alertDialog$Builder2);
                    }
                    try {
                        pc6Var2.run();
                        break;
                    } catch (Exception e5) {
                        tk4.g(e5, true);
                        return;
                    }
                }
                break;
            case 11:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                TLObject tLObject7 = (TLObject) obj4;
                l31 l31Var = (l31) obj5;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                pq7 pq7Var = (pq7) obj;
                String str10 = (String) obj3;
                String str11 = LaunchActivity.J1;
                if (tLObject7 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject7;
                    pq7Var.n4(user2, false, false);
                    if (uwc.D(user2)) {
                        if (l31Var != null) {
                            l31Var.b();
                        }
                        launchActivity3.n0(i3, user2.id, null);
                        break;
                    } else {
                        launchActivity3.Y(i3, user2, str10, l31Var);
                        break;
                    }
                } else {
                    if (l31Var != null) {
                        l31Var.b();
                    }
                    StringBuilder sb = new StringBuilder("cant import contact token, err=");
                    sb.append(tL_error4 == null ? null : tL_error4.text);
                    tk4.d(sb.toString());
                    e R = LaunchActivity.R();
                    if (R != null) {
                        xyb.v(null, 2131747700, d61.b0(R), null);
                        break;
                    }
                }
                break;
            case 12:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                gq3 gq3Var = (gq3) obj5;
                e eVar2 = (e) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.J1;
                if (((TLObject) obj4) instanceof TLRPC.TL_boolTrue) {
                    x57.e0(i3).I0(false, true, new p75((Object) launchActivity4, (Object) gq3Var, (Object) eVar2, (Object) user3, (Object) str12, (byte) 12));
                    break;
                }
                break;
            case 13:
                nu6 nu6Var = (nu6) obj6;
                String str14 = (String) obj3;
                bl0 bl0Var = (bl0) obj5;
                List list = (List) obj4;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                ev6 ev6Var = nu6Var.w;
                StringBuilder p = j19.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(yk0.i(bl0Var.a));
                tk4.b(p.toString());
                int i7 = bl0Var.a;
                if (i7 != 0) {
                    nu6Var.e = "BILLING_".concat(yk0.i(i7));
                    new d61(ev6Var.d0, null).H(R.raw.error, xo6.a0(null, null, 2131743324, yk0.i(bl0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    b69 b69Var = (b69) list.get(0);
                    y59 a = b69Var.a();
                    TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = new TLRPC.TL_inputStorePaymentAuthCode();
                    tL_inputStorePaymentAuthCode.currency = a.c;
                    tL_inputStorePaymentAuthCode.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_inputStorePaymentAuthCode.currency)) * (a.b / 1000000.0d));
                    tL_inputStorePaymentAuthCode.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    tL_inputStorePaymentAuthCode.phone_number = str16;
                    int i8 = this.d;
                    tL_inputStorePaymentAuthCode.premium_days = i8;
                    StringBuilder p2 = j19.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(tL_inputStorePaymentAuthCode.currency);
                    p2.append(" amount=");
                    p2.append(tL_inputStorePaymentAuthCode.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    tk4.b(p2.toString());
                    TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
                    tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentAuthCode;
                    i2 = ((e) ev6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_payments_canPurchaseStore, new yb1(nu6Var, a, i8, b69Var, tL_inputStorePaymentAuthCode, str14, tLMethod_payments_canPurchaseStore, (byte) 3), 10);
                    break;
                } else {
                    nu6Var.e = "PRODUCT_NOT_FOUND";
                    new d61(ev6Var.d0, null).H(R.raw.error, xo6.a0(null, null, 2131743324, "PRODUCT_NOT_FOUND"));
                    break;
                }
                break;
            case 14:
                ArrayList arrayList8 = (ArrayList) obj5;
                mv6 mv6Var = (mv6) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject8 = (TLObject) obj4;
                pq7 pq7Var2 = (pq7) obj;
                cf7 cf7Var = ((ye7) obj6).h;
                if (cf7Var.n0 != 0 && i3 == cf7Var.m0 && cf7Var.H != null && cf7Var.y != null) {
                    cf7Var.W(mv6Var, arrayList8, false);
                    if (tL_error5 == null) {
                        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject8;
                        pq7Var2.o4(tL_channels_channelParticipants.users, false);
                        pq7Var2.h4(tL_channels_channelParticipants.chats, false);
                        cf7Var.y.isEmpty();
                        if (!tL_channels_channelParticipants.participants.isEmpty()) {
                            long e6 = hwc.h(cf7Var.f).e();
                            for (int i9 = 0; i9 < tL_channels_channelParticipants.participants.size(); i9++) {
                                long F1 = fi7.F1(tL_channels_channelParticipants.participants.get(i9).peer);
                                if (cf7Var.H.h(F1) < 0 && ((F1 != 0 || cf7Var.H.h(e6) < 0) && (cf7Var.o0 || (F1 != e6 && F1 != 0)))) {
                                    if (F1 < 0) {
                                        TLRPC.Chat N0 = pq7Var2.N0(Long.valueOf(-F1));
                                        if (N0 == null) {
                                            break;
                                        } else {
                                            cf7Var.y.add(N0);
                                        }
                                    } else {
                                        TLRPC.User a2 = pq7Var2.a2(Long.valueOf(F1));
                                        if (a2 == null) {
                                            break;
                                        } else {
                                            cf7Var.y.add(a2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    cf7Var.f();
                    cf7Var.Z.a(!cf7Var.y.isEmpty());
                }
                cf7Var.n0 = 0;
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
                    g76 K = g76.K(profileActivity, view);
                    K.Z(profileActivity.a.c1(view, false));
                    K.w = false;
                    K.b(R.drawable.msg_copy, xo6.M0(2131751690, null), new xf5((Object) profileActivity, (Object) str17, i3, (byte) 29), false);
                    K.l(R.drawable.msg_translate, xo6.M0(2131743402, null), new q69((Object) profileActivity, (Object) strArr, (Object) str18, (Object) str17, (byte) 0), zArr3[0]);
                    K.c0();
                    break;
                }
                break;
            case 16:
                StringBuilder sb2 = new StringBuilder();
                yz6.v(sb2, pq7.v1(i3).S2, "/", (String) obj3, "/c/");
                sb2.append(((TL_stars.TL_starGiftCollection) obj5).collection_id);
                String sb3 = sb2.toString();
                new db9((dza) obj6, (Context) obj4, sb3, sb3, (h8c) obj2, (e) obj).show();
                break;
            case 17:
                eqa eqaVar = (eqa) obj6;
                TLObject tLObject9 = (TLObject) obj4;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj5;
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) obj2;
                qpa qpaVar = (qpa) obj;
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
                    TLMethod_messages_sendMultiMedia tLMethod_messages_sendMultiMedia = (TLMethod_messages_sendMultiMedia) qpaVar.c;
                    if (i3 >= 0 && i3 < tLMethod_messages_sendMultiMedia.multi_media.size()) {
                        tLMethod_messages_sendMultiMedia.multi_media.get(i3).media = tL_inputMediaUploadedPhoto;
                    }
                    ArrayList arrayList9 = qpaVar.A;
                    if (arrayList9 != null && i3 >= 0 && i3 < arrayList9.size()) {
                        qpaVar.A.set(i3, tL_inputMediaUploadedPhoto);
                    }
                    qpaVar.j = null;
                    qpaVar.i = null;
                    HashMap hashMap = qpaVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    eqaVar.z0(qpaVar, tL_inputMediaUploadedPhoto, null, str19);
                    break;
                } else {
                    qpaVar.c();
                    break;
                }
                break;
            case 18:
                TLObject tLObject10 = (TLObject) obj4;
                TLRPC.Document document2 = (TLRPC.Document) obj5;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                TLMethod_stickers_addStickerToSet tLMethod_stickers_addStickerToSet = (TLMethod_stickers_addStickerToSet) obj;
                ((ef) obj6).dismiss();
                if (tLObject10 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject10;
                    x57.e0(i3).N1(tL_messages_stickerSet, true);
                    if (!x57.e0(i3).E0(tL_messages_stickerSet.set.id, true)) {
                        x57.e0(i3).j2(null, tLObject10, 2, null, false, false);
                    }
                    cn.h3(new abb((Object) tLObject10, (Object) document2, (byte) 24), 250L);
                    break;
                } else if (tL_error6 != null) {
                    if (ql4.r(tL_error6.text)) {
                        ql4.n(i3).u(new Object[]{tLMethod_stickers_addStickerToSet}, obj2);
                        break;
                    } else {
                        d61.e0(tL_error6);
                        break;
                    }
                }
                break;
            default:
                long[] jArr = (long[]) obj3;
                try {
                    ((float[][]) obj5)[i3] = qrb.c((orb) obj4, jArr[i3] - 200, jArr[i3 + 1], ((long[][]) obj2)[i3], (qrb) obj6, (AtomicBoolean) obj);
                    break;
                } catch (Throwable th) {
                    tk4.e("Dictation: captions: can't hear the video", th);
                }
        }
    }

    public /* synthetic */ rv(ef efVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLMethod_stickers_addStickerToSet tLMethod_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = efVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tLMethod_stickers_addStickerToSet;
    }

    public /* synthetic */ rv(my0 my0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, hy0 hy0Var, jy0 jy0Var) {
        this.a = (byte) 1;
        this.e = my0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = hy0Var;
        this.n = jy0Var;
    }

    public /* synthetic */ rv(nu6 nu6Var, String str, bl0 bl0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = nu6Var;
        this.b = str;
        this.f = bl0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ rv(ye7 ye7Var, int i, ArrayList arrayList, mv6 mv6Var, TLRPC.TL_error tL_error, TLObject tLObject, pq7 pq7Var) {
        this.a = (byte) 14;
        this.e = ye7Var;
        this.d = i;
        this.f = arrayList;
        this.b = mv6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = pq7Var;
    }

    public /* synthetic */ rv(f38 f38Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = f38Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ rv(dza dzaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, h8c h8cVar, e eVar) {
        this.a = (byte) 16;
        this.e = dzaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = h8cVar;
        this.n = eVar;
    }

    public /* synthetic */ rv(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ rv(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ rv(TLObject tLObject, ef efVar, Context context, int i, TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite, h8c h8cVar, to5 to5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = efVar;
        this.f = context;
        this.d = i;
        this.b = tLMethod_phone_exportGroupCallInvite;
        this.h = h8cVar;
        this.n = to5Var;
    }

    public /* synthetic */ rv(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, jr1 jr1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = jr1Var;
    }

    public /* synthetic */ rv(c cVar, fbd fbdVar, qb5 qb5Var, ArrayList arrayList, ArrayList arrayList2, int i, yad yadVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = fbdVar;
        this.c = qb5Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = yadVar;
    }

    public /* synthetic */ rv(LaunchActivity launchActivity, TLObject tLObject, int i, gq3 gq3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = gq3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public /* synthetic */ rv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, ef efVar, pc6 pc6Var, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = efVar;
        this.n = pc6Var;
        this.b = str;
    }

    public /* synthetic */ rv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, pc6 pc6Var, int i, String str) {
        this.a = (byte) 9;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = pc6Var;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ rv(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
