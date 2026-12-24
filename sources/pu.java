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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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

    public /* synthetic */ pu(de deVar, r11 r11Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = deVar;
        this.f = r11Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x0442, code lost:
    
        if (r12.chat.has_geo != false) goto L140;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:192:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0548  */
    /* JADX WARN: Type inference failed for: r0v39, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v16, types: [android.app.Activity, di0, org.telegram.ui.LaunchActivity] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        c cVar;
        mo8 mo8Var;
        JSONObject jSONObject;
        TL_wallet.tonConnectSession tonconnectsession;
        JSONObject put;
        p pVar;
        j41 b0;
        int i;
        LaunchActivity launchActivity;
        int i2;
        byte b = this.a;
        byte b2 = 10;
        int i3 = this.d;
        ?? r7 = 1;
        byte b3 = 0;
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
                TLMethod_messages_getWebPage tLMethod_messages_getWebPage = (TLMethod_messages_getWebPage) obj;
                if (oVar.H0 != 0 && i3 == oVar.J0) {
                    if (suVar != null) {
                        suVar.b();
                    }
                    oVar.H0 = 0;
                    oVar.Z(false);
                    if (oVar.W) {
                        if (tLObject instanceof TLRPC.TL_messages_webPage) {
                            TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                            pk7.u1(oVar.Y).m4(tL_messages_webPage.users, false);
                            pk7.u1(oVar.Y).f4(tL_messages_webPage.chats, false);
                            TLRPC.WebPage webPage = tL_messages_webPage.webpage;
                            if (webPage == null || !(webPage.cached_page instanceof TL_iv.TL_page)) {
                                if (!((Boolean) nuVar.run()).booleanValue()) {
                                    if (pk7.u1(oVar.Y).U2(tLMethod_messages_getWebPage.url)) {
                                        oVar.d(1, tLMethod_messages_getWebPage.url);
                                        break;
                                    } else {
                                        s11.u(oVar.M, tLMethod_messages_getWebPage.url);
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
                                if (pk7.u1(oVar.Y).U2(tLMethod_messages_getWebPage.url)) {
                                    oVar.d(1, tLMethod_messages_getWebPage.url);
                                    break;
                                } else {
                                    s11.u(oVar.M, tLMethod_messages_getWebPage.url);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                vw0 vw0Var = (vw0) obj6;
                String str2 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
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
                    vw0.t(i3, qw0Var, sw0Var, "custom_method_invoked", jSONObject2);
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    vw0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj4;
                de deVar = (de) obj6;
                Context context = (Context) obj5;
                TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = (TLMethod_phone_exportGroupCallInvite) obj3;
                k0c k0cVar = (k0c) obj2;
                ej5 ej5Var = (ej5) obj;
                if (tLObject3 instanceof TL_phone.exportedGroupCallInvite) {
                    deVar.dismiss();
                    ta1.m0(context, this.d, tLMethod_phone_exportGroupCallInvite.call, ((TL_phone.exportedGroupCallInvite) tLObject3).link, k0cVar, true, true);
                } else {
                    deVar.dismiss();
                }
                bm.g3(ej5Var);
                break;
            case 3:
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) obj6;
                k0c k0cVar2 = (k0c) obj;
                TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                togglegroupcallsettings.call = inputGroupCall;
                togglegroupcallsettings.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(togglegroupcallsettings, new fa1(i4, inputGroupCall, (String[]) obj5, (FrameLayout) obj4, (ud6) obj3, (ry0) obj2, k0cVar2));
                break;
            case 4:
                c cVar2 = (c) obj6;
                r1d r1dVar = (r1d) obj5;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                k1d k1dVar = (k1d) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                mo8 Z5 = chatActivityEnterView.E3.Z5(r1dVar, (d65) obj4);
                if (Z5 == null) {
                    bm.F2(r1dVar);
                    break;
                } else {
                    int J0 = chatActivityEnterView.J0(p0c.y8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        m1d m1dVar = i5 < arrayList2.size() ? (m1d) arrayList2.get(i5) : null;
                        if (m1dVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            a73 a73Var = cq3.J0;
                            Z5.d(new m7(context2, charSequence, null, J0, z), 44, new be((Object) k1dVar, i5, (byte) 23));
                            cVar = cVar2;
                            mo8Var = Z5;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = m1dVar.a;
                            boolean z2 = i5 == i3;
                            a73 a73Var2 = cq3.J0;
                            m7 m7Var = new m7(context3, charSequence2, str3, J0, z2);
                            Z5.d(m7Var, 54, null);
                            cVar = cVar2;
                            mo8Var = Z5;
                            m7Var.setOnClickListener(new dg((Object) cVar, (Object) m1dVar, J0, (Object) mo8Var, (byte) 2));
                        }
                        i5++;
                        Z5 = mo8Var;
                        cVar2 = cVar;
                    }
                    mo8 mo8Var2 = Z5;
                    mo8Var2.J = new ep1(r1dVar, (byte) 17);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    mo8Var2.F = iArr[1];
                    mo8Var2.H = bm.M(316.0f);
                    mo8Var2.m();
                    break;
                }
            case 5:
                TLObject tLObject4 = (TLObject) obj4;
                ArrayList arrayList3 = (ArrayList) obj5;
                AtomicInteger atomicInteger = (AtomicInteger) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                op1 op1Var = (op1) obj;
                if (((TLRPC.TL_error) obj6) == null && (tLObject4 instanceof TLRPC.TL_channels_channelParticipants)) {
                    arrayList3.set(i3, (TLRPC.TL_channels_channelParticipants) tLObject4);
                }
                atomicInteger.getAndIncrement();
                if (atomicInteger.get() == arrayList4.size()) {
                    op1Var.run();
                    break;
                }
                break;
            case 6:
                pb5 pb5Var = (pb5) obj6;
                lb5 lb5Var = (lb5) obj5;
                String str4 = (String) obj3;
                j95 j95Var = (j95) obj2;
                cqc cqcVar = (cqc) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = lb5Var.d;
                    tonconnectsession = lb5Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj4);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(j95Var, tonconnectsession, lb5Var.h, lb5Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", lb5Var.i).put("disconnect", i3 < 0 && "disconnect".equals(lb5Var.e));
                } catch (Exception e2) {
                    jSONObject = null;
                    r5 = pb5.h("encrypt response", e2);
                }
                if (!pk7.u1(pb5Var.a).a4.edit().putString(pb5.k(tonconnectsession.id, lb5Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                bm.g3(new n25((Object) pb5Var, (Object) jSONObject, (Object) cqcVar, (Object) r5, (Object) lb5Var, (byte) 5));
                break;
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj6;
                Context context4 = (Context) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                JSONObject jSONObject4 = (JSONObject) obj3;
                k0c k0cVar3 = (k0c) obj2;
                ac5 ac5Var = (ac5) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i6 = this.d;
                    org.telegram.ui.Wallet.c F = org.telegram.ui.Wallet.c.F(i6);
                    String A = F.A();
                    byte[] G = F.G();
                    if (A == null || G == null || F.b == null) {
                        j41.c0(wi6.M0(2131742333, null));
                        ac5Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                pb5.G(A, jSONObject5);
                                dc5.c(context4, i6, user, jSONObject5, A, (byte[]) G.clone(), k0cVar3, ac5Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                pb5.I(jSONObject6, A, currentTime);
                                dc5.d(context4, i6, user, new ob5(jSONObject6), A, (byte[]) G.clone(), k0cVar3, ac5Var);
                            }
                            break;
                        } catch (Exception e3) {
                            j41.c0(pb5.h("widget call", e3));
                            ac5Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                mi5.a((de) obj6, (r11) obj5, (TLObject) obj4, this.d, (Activity) obj3, (TLRPC.TL_inputGroupCallSlug) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                ?? r14 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj2;
                n86 n86Var = (n86) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.G1;
                if (tL_error2 != null) {
                    boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error2.text);
                    ArrayList arrayList5 = r14.e0;
                    if (equalsIgnoreCase) {
                        b0 = j41.b0((e) o40.h(1, arrayList5));
                        i = 2131746988;
                    } else {
                        b0 = j41.b0((e) o40.h(1, arrayList5));
                        i = 2131746989;
                    }
                    m0c.x(null, i, b0, null);
                } else if (!r14.isFinishing()) {
                    if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                        ofa ofaVar = r14.Y0;
                        r14.Y0 = null;
                        a9b.v(r14.P, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject5, new b76(n86Var, b3), new c76(ofaVar, b3));
                        break;
                    } else {
                        if (tLObject5 instanceof TLRPC.PaymentForm) {
                            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject5;
                            pk7.u1(i3).m4(paymentForm.users, false);
                            pVar = new p(paymentForm, null, str6, r14.O().getLastFragment());
                        } else {
                            pVar = tLObject5 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject5) : null;
                        }
                        if (pVar != null) {
                            ofa ofaVar2 = r14.Y0;
                            if (ofaVar2 != null) {
                                r14.Y0 = null;
                                pVar.a1 = new d76(ofaVar2, b3);
                            }
                            r14.u0(pVar);
                        }
                    }
                }
                try {
                    n86Var.run();
                    break;
                } catch (Exception e4) {
                    zf4.g(e4, true);
                    return;
                }
            case 10:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj5;
                TLObject tLObject6 = (TLObject) obj4;
                de deVar2 = (de) obj2;
                n86 n86Var2 = (n86) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.G1;
                ArrayList arrayList6 = launchActivity2.e0;
                if (!launchActivity2.isFinishing()) {
                    if (tL_error3 != null) {
                        launchActivity = launchActivity2;
                        if (tL_error3.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.T() != null) {
                            xu2.u(null, 2131748824, j41.b0(LaunchActivity.T()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M0 = wi6.M0(R.string.AppName, null);
                        de deVar3 = alertDialog$Builder.a;
                        deVar3.S = M0;
                        if (!tL_error3.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                        launchActivity.G0(alertDialog$Builder);
                    } else if (launchActivity2.p0 != null) {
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
                            pk7.u1(i3).d4(chatInvite.chat, false);
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(chatInvite.chat);
                            en7.a0(i3).q1(null, arrayList7, false, true);
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatInvite.chat.id);
                            if (arrayList6.isEmpty() || pk7.u1(i3).C(bundle, (e) o40.h(1, arrayList6), null, null)) {
                                boolean[] zArr2 = new boolean[1];
                                deVar2.setOnCancelListener(new gp1(zArr2, r7 == true ? 1 : 0));
                                if (!chatInvite.chat.forum) {
                                    pk7.u1(i3).r0(-chatInvite.chat.id, 0, new a96(launchActivity2, n86Var2, zArr2, bundle, chatInvite));
                                    break;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", chatInvite.chat.id);
                                    launchActivity2.u0(scc.H0(launchActivity2, bundle2));
                                }
                            }
                        }
                        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                        if (tL_starsSubscriptionPricing == null || chatInvite.can_refulfill_subscription) {
                            e eVar = (e) o40.h(1, arrayList6);
                            eVar.showDialog(new j36(launchActivity2, chatInvite, str8, eVar, eVar instanceof zv1 ? ((zv1) eVar).Ia : null));
                        } else {
                            long j = tL_starsSubscriptionPricing.amount;
                            pk7.u1(i3).d4(chatInvite.chat, false);
                            a9b.v(launchActivity2.P, false).i0(str8, chatInvite, new uz((Object) launchActivity2, j, (byte) 3));
                        }
                    } else {
                        launchActivity = launchActivity2;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity);
                        String M02 = wi6.M0(R.string.AppName, null);
                        de deVar32 = alertDialog$Builder2.a;
                        deVar32.S = M02;
                        if (!tL_error3.text.startsWith("FLOOD_WAIT")) {
                            deVar32.U = wi6.M0(2131750638, null);
                        } else if (tL_error3.text.startsWith("INVITE_HASH_EXPIRED")) {
                            deVar32.S = wi6.M0(2131750831, null);
                            deVar32.U = wi6.M0(2131748824, null);
                        } else {
                            deVar32.U = wi6.M0(2131748747, null);
                        }
                        alertDialog$Builder2.j(wi6.M0(2131747424, null), null);
                        launchActivity.G0(alertDialog$Builder2);
                    }
                    try {
                        n86Var2.run();
                        break;
                    } catch (Exception e5) {
                        zf4.g(e5, true);
                        return;
                    }
                }
                break;
            case 11:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                TLObject tLObject7 = (TLObject) obj4;
                r11 r11Var = (r11) obj5;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                pk7 pk7Var = (pk7) obj;
                String str10 = (String) obj3;
                String str11 = LaunchActivity.G1;
                if (tLObject7 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject7;
                    pk7Var.l4(user2, false, false);
                    if (moc.D(user2)) {
                        if (r11Var != null) {
                            r11Var.b();
                        }
                        launchActivity3.n0(i3, user2.id, null);
                        break;
                    } else {
                        launchActivity3.Y(i3, user2, str10, r11Var);
                        break;
                    }
                } else {
                    if (r11Var != null) {
                        r11Var.b();
                    }
                    StringBuilder sb = new StringBuilder("cant import contact token, err=");
                    sb.append(tL_error4 == null ? null : tL_error4.text);
                    zf4.d(sb.toString());
                    e R = LaunchActivity.R();
                    if (R != null) {
                        m0c.x(null, 2131747731, j41.b0(R), null);
                        break;
                    }
                }
                break;
            case 12:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                om3 om3Var = (om3) obj5;
                e eVar2 = (e) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.G1;
                if (((TLObject) obj4) instanceof TLRPC.TL_boolTrue) {
                    uz6.e0(i3).I0(false, true, new n25((Object) launchActivity4, (Object) om3Var, (Object) eVar2, (Object) user3, (Object) str12, (byte) 12));
                    break;
                }
                break;
            case 13:
                ko6 ko6Var = (ko6) obj6;
                String str14 = (String) obj3;
                pj0 pj0Var = (pj0) obj5;
                List list = (List) obj4;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                cp6 cp6Var = ko6Var.w;
                StringBuilder p = vu8.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(mj0.i(pj0Var.a));
                zf4.b(p.toString());
                int i7 = pj0Var.a;
                if (i7 != 0) {
                    ko6Var.e = "BILLING_".concat(mj0.i(i7));
                    new j41(cp6Var.a0, null).H(R.raw.error, wi6.a0(null, null, 2131743355, mj0.i(pj0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    jz8 jz8Var = (jz8) list.get(0);
                    gz8 a = jz8Var.a();
                    TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = new TLRPC.TL_inputStorePaymentAuthCode();
                    tL_inputStorePaymentAuthCode.currency = a.c;
                    tL_inputStorePaymentAuthCode.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_inputStorePaymentAuthCode.currency)) * (a.b / 1000000.0d));
                    tL_inputStorePaymentAuthCode.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    tL_inputStorePaymentAuthCode.phone_number = str16;
                    int i8 = this.d;
                    tL_inputStorePaymentAuthCode.premium_days = i8;
                    StringBuilder p2 = vu8.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(tL_inputStorePaymentAuthCode.currency);
                    p2.append(" amount=");
                    p2.append(tL_inputStorePaymentAuthCode.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    zf4.b(p2.toString());
                    TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
                    tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentAuthCode;
                    i2 = ((e) cp6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_payments_canPurchaseStore, new fa1(ko6Var, a, i8, jz8Var, tL_inputStorePaymentAuthCode, str14, tLMethod_payments_canPurchaseStore, (byte) 3), 10);
                    break;
                } else {
                    ko6Var.e = "PRODUCT_NOT_FOUND";
                    new j41(cp6Var.a0, null).H(R.raw.error, wi6.a0(null, null, 2131743355, "PRODUCT_NOT_FOUND"));
                    break;
                }
            case 14:
                ArrayList arrayList8 = (ArrayList) obj5;
                kp6 kp6Var = (kp6) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject8 = (TLObject) obj4;
                pk7 pk7Var2 = (pk7) obj;
                b97 b97Var = ((x87) obj6).h;
                if (b97Var.k0 != 0 && i3 == b97Var.j0 && b97Var.E != null && b97Var.y != null) {
                    b97Var.W(kp6Var, arrayList8, false);
                    if (tL_error5 == null) {
                        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject8;
                        pk7Var2.m4(tL_channels_channelParticipants.users, false);
                        pk7Var2.f4(tL_channels_channelParticipants.chats, false);
                        b97Var.y.isEmpty();
                        if (!tL_channels_channelParticipants.participants.isEmpty()) {
                            long e6 = znc.h(b97Var.f).e();
                            for (int i9 = 0; i9 < tL_channels_channelParticipants.participants.size(); i9++) {
                                long F1 = fc7.F1(tL_channels_channelParticipants.participants.get(i9).peer);
                                if (b97Var.E.h(F1) < 0 && ((F1 != 0 || b97Var.E.h(e6) < 0) && (b97Var.l0 || (F1 != e6 && F1 != 0)))) {
                                    if (F1 < 0) {
                                        TLRPC.Chat M03 = pk7Var2.M0(Long.valueOf(-F1));
                                        if (M03 == null) {
                                            break;
                                        } else {
                                            b97Var.y.add(M03);
                                        }
                                    } else {
                                        TLRPC.User Z1 = pk7Var2.Z1(Long.valueOf(F1));
                                        if (Z1 == null) {
                                            break;
                                        } else {
                                            b97Var.y.add(Z1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    b97Var.f();
                    b97Var.W.a(!b97Var.y.isEmpty());
                }
                b97Var.k0 = 0;
                break;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) obj6;
                View view = (View) obj5;
                String str17 = (String) obj3;
                boolean[] zArr3 = (boolean[]) obj4;
                String[] strArr = (String[]) obj2;
                String str18 = (String) obj;
                RectF rectF = ProfileActivity.g7;
                if (profileActivity.getParentActivity() != null) {
                    g16 K = g16.K(profileActivity, view);
                    K.Z(profileActivity.a.c1(view, false));
                    K.w = false;
                    K.b(R.drawable.msg_copy, wi6.M0(2131751723, null), new ga5((Object) profileActivity, (Object) str17, i3, (byte) 29), false);
                    K.l(R.drawable.msg_translate, wi6.M0(2131743433, null), new h67(profileActivity, strArr, str18, str17, (byte) 29), zArr3[0]);
                    K.c0();
                    break;
                }
                break;
            case 16:
                StringBuilder sb2 = new StringBuilder();
                j47.u(sb2, pk7.u1(i3).P2, "/", (String) obj3, "/c/");
                sb2.append(((TL_stars.TL_starGiftCollection) obj5).collection_id);
                String sb3 = sb2.toString();
                new m49((mra) obj6, (Context) obj4, sb3, sb3, (k0c) obj2, (e) obj).show();
                break;
            case 17:
                pia piaVar = (pia) obj6;
                TLObject tLObject9 = (TLObject) obj4;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj5;
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) obj2;
                bia biaVar = (bia) obj;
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
                    TLMethod_messages_sendMultiMedia tLMethod_messages_sendMultiMedia = (TLMethod_messages_sendMultiMedia) biaVar.c;
                    if (i3 >= 0 && i3 < tLMethod_messages_sendMultiMedia.multi_media.size()) {
                        tLMethod_messages_sendMultiMedia.multi_media.get(i3).media = tL_inputMediaUploadedPhoto;
                    }
                    ArrayList arrayList9 = biaVar.A;
                    if (arrayList9 != null && i3 >= 0 && i3 < arrayList9.size()) {
                        biaVar.A.set(i3, tL_inputMediaUploadedPhoto);
                    }
                    biaVar.j = null;
                    biaVar.i = null;
                    HashMap hashMap = biaVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    piaVar.z0(biaVar, tL_inputMediaUploadedPhoto, null, str19);
                    break;
                } else {
                    biaVar.c();
                    break;
                }
                break;
            case 18:
                TLObject tLObject10 = (TLObject) obj4;
                TLRPC.Document document2 = (TLRPC.Document) obj5;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                TLMethod_stickers_addStickerToSet tLMethod_stickers_addStickerToSet = (TLMethod_stickers_addStickerToSet) obj;
                ((de) obj6).dismiss();
                if (tLObject10 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject10;
                    uz6.e0(i3).N1(tL_messages_stickerSet, true);
                    if (!uz6.e0(i3).E0(tL_messages_stickerSet.set.id, true)) {
                        uz6.e0(i3).j2(null, tLObject10, 2, null, false, false);
                    }
                    bm.h3(new c7b(tLObject10, document2, b2), 250L);
                    break;
                } else if (tL_error6 != null) {
                    if (vg4.r(tL_error6.text)) {
                        vg4.n(i3).u(new Object[]{tLMethod_stickers_addStickerToSet}, obj2);
                        break;
                    } else {
                        j41.e0(tL_error6);
                        break;
                    }
                }
                break;
            default:
                long[] jArr = (long[]) obj3;
                try {
                    ((float[][]) obj5)[i3] = wjb.c((ujb) obj4, jArr[i3] - 200, jArr[i3 + 1], ((long[][]) obj2)[i3], (wjb) obj6, (AtomicBoolean) obj);
                    break;
                } catch (Throwable th) {
                    zf4.e("Dictation: captions: can't hear the video", th);
                }
        }
    }

    public /* synthetic */ pu(de deVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLMethod_stickers_addStickerToSet tLMethod_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = deVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tLMethod_stickers_addStickerToSet;
    }

    public /* synthetic */ pu(vw0 vw0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, qw0 qw0Var, sw0 sw0Var) {
        this.a = (byte) 1;
        this.e = vw0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = qw0Var;
        this.n = sw0Var;
    }

    public /* synthetic */ pu(ko6 ko6Var, String str, pj0 pj0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = ko6Var;
        this.b = str;
        this.f = pj0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ pu(x87 x87Var, int i, ArrayList arrayList, kp6 kp6Var, TLRPC.TL_error tL_error, TLObject tLObject, pk7 pk7Var) {
        this.a = (byte) 14;
        this.e = x87Var;
        this.d = i;
        this.f = arrayList;
        this.b = kp6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = pk7Var;
    }

    public /* synthetic */ pu(tw7 tw7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = tw7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ pu(mra mraVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, k0c k0cVar, e eVar) {
        this.a = (byte) 16;
        this.e = mraVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = k0cVar;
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

    public /* synthetic */ pu(TLObject tLObject, de deVar, Context context, int i, TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite, k0c k0cVar, ej5 ej5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = deVar;
        this.f = context;
        this.d = i;
        this.b = tLMethod_phone_exportGroupCallInvite;
        this.h = k0cVar;
        this.n = ej5Var;
    }

    public /* synthetic */ pu(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, op1 op1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = op1Var;
    }

    public /* synthetic */ pu(c cVar, r1d r1dVar, d65 d65Var, ArrayList arrayList, ArrayList arrayList2, int i, k1d k1dVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = r1dVar;
        this.c = d65Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = k1dVar;
    }

    public /* synthetic */ pu(LaunchActivity launchActivity, TLObject tLObject, int i, om3 om3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = om3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public /* synthetic */ pu(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, de deVar, n86 n86Var, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = deVar;
        this.n = n86Var;
        this.b = str;
    }

    public /* synthetic */ pu(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, n86 n86Var, int i, String str) {
        this.a = (byte) 9;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = n86Var;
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
