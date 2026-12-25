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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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

    public /* synthetic */ rv(ef efVar, j31 j31Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = efVar;
        this.f = j31Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x03ba, code lost:
    
        if (r12.chat.has_geo != false) goto L118;
     */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x04c0  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        c cVar;
        yt8 yt8Var;
        String h;
        JSONObject jSONObject;
        TL_wallet.tonConnectSession tonconnectsession;
        JSONObject put;
        p pVar;
        b61 b0;
        int i;
        mc6 mc6Var;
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
                            cq7.w1(oVar.b0).p4(tL_messages_webPage.users, false);
                            cq7.w1(oVar.b0).i4(tL_messages_webPage.chats, false);
                            TLRPC.WebPage webPage = tL_messages_webPage.webpage;
                            if (webPage == null || !(webPage.cached_page instanceof TL_iv.TL_page)) {
                                if (!((Boolean) pvVar.run()).booleanValue()) {
                                    if (cq7.w1(oVar.b0).X2(tLMethod_messages_getWebPage.url)) {
                                        oVar.d(1, tLMethod_messages_getWebPage.url);
                                        break;
                                    } else {
                                        k31.u(oVar.P, tLMethod_messages_getWebPage.url);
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
                                if (cq7.w1(oVar.b0).X2(tLMethod_messages_getWebPage.url)) {
                                    oVar.d(1, tLMethod_messages_getWebPage.url);
                                    break;
                                } else {
                                    k31.u(oVar.P, tLMethod_messages_getWebPage.url);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                ly0 ly0Var = (ly0) obj6;
                String str2 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                gy0 gy0Var = (gy0) obj2;
                iy0 iy0Var = (iy0) obj;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("req_id", str2);
                    if (tLObject2 instanceof TLRPC.TL_dataJSON) {
                        jSONObject2.put("result", new JSONTokener(((TLRPC.TL_dataJSON) tLObject2).data).nextValue());
                    } else if (tL_error != null) {
                        jSONObject2.put("error", tL_error.text);
                    }
                    ly0.t(i3, gy0Var, iy0Var, "custom_method_invoked", jSONObject2);
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    ly0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj4;
                ef efVar = (ef) obj6;
                Context context = (Context) obj5;
                TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = (TLMethod_phone_exportGroupCallInvite) obj3;
                z6c z6cVar = (z6c) obj2;
                po5 po5Var = (po5) obj;
                if (tLObject3 instanceof TL_phone.exportedGroupCallInvite) {
                    efVar.dismiss();
                    kc1.t0(context, this.d, tLMethod_phone_exportGroupCallInvite.call, ((TL_phone.exportedGroupCallInvite) tLObject3).link, z6cVar, true, true);
                } else {
                    efVar.dismiss();
                }
                cn.g3(po5Var);
                break;
            case 3:
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) obj6;
                TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                togglegroupcallsettings.call = inputGroupCall;
                togglegroupcallsettings.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(togglegroupcallsettings, new wb1(i4, inputGroupCall, (String[]) obj5, (FrameLayout) obj4, (tj6) obj3, (h01) obj2, (z6c) obj));
                break;
            case 4:
                c cVar2 = (c) obj6;
                v9d v9dVar = (v9d) obj5;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                n9d n9dVar = (n9d) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                yt8 g6 = chatActivityEnterView.H3.g6(v9dVar, (ob5) obj4);
                if (g6 == null) {
                    cn.F2(v9dVar);
                    break;
                } else {
                    int M0 = chatActivityEnterView.M0(d7c.y8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        q9d q9dVar = i5 < arrayList2.size() ? (q9d) arrayList2.get(i5) : null;
                        if (q9dVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            k93 k93Var = st3.M0;
                            g6.e(new m7(context2, charSequence, null, M0, z), 44, new cf((Object) n9dVar, i5, (byte) 23));
                            cVar = cVar2;
                            yt8Var = g6;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = q9dVar.a;
                            boolean z2 = i5 == i3;
                            k93 k93Var2 = st3.M0;
                            m7 m7Var = new m7(context3, charSequence2, str3, M0, z2);
                            g6.e(m7Var, 54, null);
                            cVar = cVar2;
                            yt8Var = g6;
                            m7Var.setOnClickListener(new eh((Object) cVar, (Object) q9dVar, M0, (Object) yt8Var, (byte) 2));
                        }
                        i5++;
                        g6 = yt8Var;
                        cVar2 = cVar;
                    }
                    yt8 yt8Var2 = g6;
                    yt8Var2.M = new xq1(v9dVar, (byte) 18);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    yt8Var2.I = iArr[1];
                    yt8Var2.K = cn.M(316.0f);
                    yt8Var2.o();
                    break;
                }
            case 5:
                TLObject tLObject4 = (TLObject) obj4;
                ArrayList arrayList3 = (ArrayList) obj5;
                AtomicInteger atomicInteger = (AtomicInteger) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                hr1 hr1Var = (hr1) obj;
                if (((TLRPC.TL_error) obj6) == null && (tLObject4 instanceof TLRPC.TL_channels_channelParticipants)) {
                    arrayList3.set(i3, (TLRPC.TL_channels_channelParticipants) tLObject4);
                }
                atomicInteger.getAndIncrement();
                if (atomicInteger.get() == arrayList4.size()) {
                    hr1Var.run();
                    break;
                }
                break;
            case 6:
                bh5 bh5Var = (bh5) obj6;
                xg5 xg5Var = (xg5) obj5;
                String str4 = (String) obj3;
                ue5 ue5Var = (ue5) obj2;
                cxc cxcVar = (cxc) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = xg5Var.d;
                    tonconnectsession = xg5Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj4);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(ue5Var, tonconnectsession, xg5Var.h, xg5Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", xg5Var.i).put("disconnect", i3 < 0 && "disconnect".equals(xg5Var.e));
                } catch (Exception e2) {
                    h = bh5.h("encrypt response", e2);
                    jSONObject = null;
                }
                if (!cq7.w1(bh5Var.a).d4.edit().putString(bh5.k(tonconnectsession.id, xg5Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                h = null;
                cn.g3(new m75((Object) bh5Var, (Object) jSONObject, (Object) cxcVar, (Object) h, (Object) xg5Var, (byte) 5));
                break;
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj6;
                Context context4 = (Context) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                JSONObject jSONObject4 = (JSONObject) obj3;
                z6c z6cVar2 = (z6c) obj2;
                mh5 mh5Var = (mh5) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i6 = this.d;
                    org.telegram.ui.Wallet.c F = org.telegram.ui.Wallet.c.F(i6);
                    String A = F.A();
                    byte[] G = F.G();
                    if (A == null || G == null || F.b == null) {
                        b61.c0(uo6.M0(2131742305, null));
                        mh5Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                bh5.G(A, jSONObject5);
                                ph5.c(context4, i6, user, jSONObject5, A, (byte[]) G.clone(), z6cVar2, mh5Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                bh5.I(jSONObject6, A, currentTime);
                                ph5.d(context4, i6, user, new ah5(jSONObject6), A, (byte[]) G.clone(), z6cVar2, mh5Var);
                            }
                            break;
                        } catch (Exception e3) {
                            b61.c0(bh5.h("widget call", e3));
                            mh5Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                xn5.a((ef) obj6, (j31) obj5, (TLObject) obj4, this.d, (Activity) obj3, (TLRPC.TL_inputGroupCallSlug) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                TLObject tLObject5 = (TLObject) obj4;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj2;
                mc6 mc6Var2 = (mc6) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.I1;
                if (tL_error2 != null) {
                    boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error2.text);
                    ArrayList arrayList5 = launchActivity2.h0;
                    if (equalsIgnoreCase) {
                        b0 = b61.b0((e) y50.g(1, arrayList5));
                        i = 2131746960;
                    } else {
                        b0 = b61.b0((e) y50.g(1, arrayList5));
                        i = 2131746961;
                    }
                    bxb.v(null, i, b0, null);
                } else if (!launchActivity2.isFinishing()) {
                    if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                        ema emaVar = launchActivity2.b1;
                        launchActivity2.b1 = null;
                        zfb.v(launchActivity2.S, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject5, new yc6(mc6Var2, c == true ? 1 : 0), new md6(emaVar, b2));
                        break;
                    } else {
                        if (tLObject5 instanceof TLRPC.PaymentForm) {
                            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject5;
                            cq7.w1(i3).p4(paymentForm.users, false);
                            pVar = new p(paymentForm, null, str6, launchActivity2.O().getLastFragment());
                        } else {
                            pVar = tLObject5 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject5) : null;
                        }
                        if (pVar != null) {
                            ema emaVar2 = launchActivity2.b1;
                            if (emaVar2 != null) {
                                launchActivity2.b1 = null;
                                pVar.d1 = new nd6(emaVar2, b2);
                            }
                            launchActivity2.u0(pVar);
                        }
                    }
                }
                try {
                    mc6Var2.run();
                    break;
                } catch (Exception e4) {
                    rk4.g(e4, true);
                    return;
                }
            case 10:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                TLObject tLObject6 = (TLObject) obj4;
                j31 j31Var = (j31) obj5;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                cq7 cq7Var = (cq7) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.I1;
                if (tLObject6 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject6;
                    cq7Var.o4(user2, false, false);
                    if (lvc.D(user2)) {
                        if (j31Var != null) {
                            j31Var.b();
                        }
                        launchActivity3.n0(i3, user2.id, null);
                        break;
                    } else {
                        launchActivity3.Y(i3, user2, str8, j31Var);
                        break;
                    }
                } else {
                    if (j31Var != null) {
                        j31Var.b();
                    }
                    StringBuilder sb = new StringBuilder("cant import contact token, err=");
                    sb.append(tL_error3 == null ? null : tL_error3.text);
                    rk4.d(sb.toString());
                    e R = LaunchActivity.R();
                    if (R != null) {
                        bxb.v(null, 2131747703, b61.b0(R), null);
                        break;
                    }
                }
                break;
            case 11:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                eq3 eq3Var = (eq3) obj5;
                e eVar = (e) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                String str10 = (String) obj3;
                String str11 = LaunchActivity.I1;
                if (((TLObject) obj4) instanceof TLRPC.TL_boolTrue) {
                    i57.e0(i3).I0(false, true, new m75((Object) launchActivity4, (Object) eq3Var, (Object) eVar, (Object) user3, (Object) str10, (byte) 12));
                    break;
                }
                break;
            case 12:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj5;
                TLObject tLObject7 = (TLObject) obj4;
                ef efVar2 = (ef) obj2;
                mc6 mc6Var3 = (mc6) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.I1;
                ArrayList arrayList6 = launchActivity5.h0;
                if (!launchActivity5.isFinishing()) {
                    if (tL_error4 != null) {
                        mc6Var = mc6Var3;
                        launchActivity = launchActivity5;
                        if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.T() != null) {
                            yw2.v(null, 2131748794, b61.b0(LaunchActivity.T()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M02 = uo6.M0(R.string.AppName, null);
                        ef efVar3 = alertDialog$Builder.a;
                        efVar3.V = M02;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                        launchActivity.G0(alertDialog$Builder);
                    } else if (launchActivity5.s0 != null) {
                        TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject7;
                        TLRPC.Chat chat = chatInvite.chat;
                        if (chat != null) {
                            if (fh2.l0(chat)) {
                                TLRPC.Chat chat2 = chatInvite.chat;
                                if (!chat2.kicked) {
                                    if (!fh2.t0(chat2)) {
                                        if (!(chatInvite instanceof TLRPC.TL_chatInvitePeek)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            cq7.w1(i3).g4(chatInvite.chat, false);
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(chatInvite.chat);
                            qs7.a0(i3).q1(null, arrayList7, false, true);
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatInvite.chat.id);
                            if (arrayList6.isEmpty() || cq7.w1(i3).C(bundle, (e) y50.g(1, arrayList6), null, null)) {
                                boolean[] zArr2 = new boolean[1];
                                efVar2.setOnCancelListener(new ar1(zArr2, c2 == true ? 1 : 0));
                                if (!chatInvite.chat.forum) {
                                    cq7.w1(i3).s0(-chatInvite.chat.id, 0, new xe6(launchActivity5, mc6Var3, zArr2, bundle, chatInvite));
                                    break;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", chatInvite.chat.id);
                                    launchActivity5.u0(gjc.O0(launchActivity5, bundle2));
                                }
                            }
                            mc6Var = mc6Var3;
                        }
                        mc6Var = mc6Var3;
                        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                        if (tL_starsSubscriptionPricing == null || chatInvite.can_refulfill_subscription) {
                            e eVar2 = (e) y50.g(1, arrayList6);
                            eVar2.showDialog(new i96(launchActivity5, chatInvite, str12, eVar2, eVar2 instanceof wx1 ? ((wx1) eVar2).Ma : null));
                        } else {
                            long j = tL_starsSubscriptionPricing.amount;
                            cq7.w1(i3).g4(chatInvite.chat, false);
                            zfb.v(launchActivity5.S, false).i0(str12, chatInvite, new a10((Object) launchActivity5, j, (byte) 3));
                        }
                    } else {
                        mc6Var = mc6Var3;
                        launchActivity = launchActivity5;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity);
                        String M022 = uo6.M0(R.string.AppName, null);
                        ef efVar32 = alertDialog$Builder2.a;
                        efVar32.V = M022;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                            efVar32.X = uo6.M0(2131750605, null);
                        } else if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED")) {
                            efVar32.V = uo6.M0(2131750798, null);
                            efVar32.X = uo6.M0(2131748794, null);
                        } else {
                            efVar32.X = uo6.M0(2131748717, null);
                        }
                        alertDialog$Builder2.j(uo6.M0(2131747396, null), null);
                        launchActivity.G0(alertDialog$Builder2);
                    }
                    try {
                        mc6Var.run();
                        break;
                    } catch (Exception e5) {
                        rk4.g(e5, true);
                        return;
                    }
                }
                break;
            case 13:
                ku6 ku6Var = (ku6) obj6;
                String str14 = (String) obj3;
                bl0 bl0Var = (bl0) obj5;
                List list = (List) obj4;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                bv6 bv6Var = ku6Var.w;
                StringBuilder p = k09.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(yk0.i(bl0Var.a));
                rk4.b(p.toString());
                int i7 = bl0Var.a;
                if (i7 != 0) {
                    ku6Var.e = "BILLING_".concat(yk0.i(i7));
                    new b61(bv6Var.d0, null).H(R.raw.error, uo6.a0(null, null, 2131743327, yk0.i(bl0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    c59 c59Var = (c59) list.get(0);
                    z49 a = c59Var.a();
                    TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = new TLRPC.TL_inputStorePaymentAuthCode();
                    tL_inputStorePaymentAuthCode.currency = a.c;
                    tL_inputStorePaymentAuthCode.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_inputStorePaymentAuthCode.currency)) * (a.b / 1000000.0d));
                    tL_inputStorePaymentAuthCode.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    tL_inputStorePaymentAuthCode.phone_number = str16;
                    int i8 = this.d;
                    tL_inputStorePaymentAuthCode.premium_days = i8;
                    StringBuilder p2 = k09.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(tL_inputStorePaymentAuthCode.currency);
                    p2.append(" amount=");
                    p2.append(tL_inputStorePaymentAuthCode.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    rk4.b(p2.toString());
                    TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
                    tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentAuthCode;
                    i2 = ((e) bv6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_payments_canPurchaseStore, new wb1(ku6Var, a, i8, c59Var, tL_inputStorePaymentAuthCode, str14, tLMethod_payments_canPurchaseStore, (byte) 3), 10);
                    break;
                } else {
                    ku6Var.e = "PRODUCT_NOT_FOUND";
                    new b61(bv6Var.d0, null).H(R.raw.error, uo6.a0(null, null, 2131743327, "PRODUCT_NOT_FOUND"));
                    break;
                }
                break;
            case 14:
                ArrayList arrayList8 = (ArrayList) obj5;
                jv6 jv6Var = (jv6) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject8 = (TLObject) obj4;
                cq7 cq7Var2 = (cq7) obj;
                ne7 ne7Var = ((je7) obj6).h;
                if (ne7Var.n0 != 0 && i3 == ne7Var.m0 && ne7Var.H != null && ne7Var.y != null) {
                    ne7Var.W(jv6Var, arrayList8, false);
                    if (tL_error5 == null) {
                        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject8;
                        cq7Var2.p4(tL_channels_channelParticipants.users, false);
                        cq7Var2.i4(tL_channels_channelParticipants.chats, false);
                        ne7Var.y.isEmpty();
                        if (!tL_channels_channelParticipants.participants.isEmpty()) {
                            long e6 = yuc.h(ne7Var.f).e();
                            for (int i9 = 0; i9 < tL_channels_channelParticipants.participants.size(); i9++) {
                                long F1 = qh7.F1(tL_channels_channelParticipants.participants.get(i9).peer);
                                if (ne7Var.H.h(F1) < 0 && ((F1 != 0 || ne7Var.H.h(e6) < 0) && (ne7Var.o0 || (F1 != e6 && F1 != 0)))) {
                                    if (F1 < 0) {
                                        TLRPC.Chat O0 = cq7Var2.O0(Long.valueOf(-F1));
                                        if (O0 == null) {
                                            break;
                                        } else {
                                            ne7Var.y.add(O0);
                                        }
                                    } else {
                                        TLRPC.User b22 = cq7Var2.b2(Long.valueOf(F1));
                                        if (b22 == null) {
                                            break;
                                        } else {
                                            ne7Var.y.add(b22);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ne7Var.f();
                    ne7Var.Z.a(!ne7Var.y.isEmpty());
                }
                ne7Var.n0 = 0;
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
                    d76 K = d76.K(profileActivity, view);
                    K.Z(profileActivity.a.c1(view, false));
                    K.w = false;
                    K.b(R.drawable.msg_copy, uo6.M0(2131751690, null), new tf5((Object) profileActivity, (Object) str17, i3, (byte) 29), false);
                    K.l(R.drawable.msg_translate, uo6.M0(2131743405, null), new r59((Object) profileActivity, (Object) strArr, (Object) str18, (Object) str17, (byte) 0), zArr3[0]);
                    K.c0();
                    break;
                }
                break;
            case 16:
                StringBuilder sb2 = new StringBuilder();
                jz6.w(sb2, cq7.w1(i3).S2, "/", (String) obj3, "/c/");
                sb2.append(((TL_stars.TL_starGiftCollection) obj5).collection_id);
                String sb3 = sb2.toString();
                new ea9((dya) obj6, (Context) obj4, sb3, sb3, (z6c) obj2, (e) obj).show();
                break;
            case 17:
                epa epaVar = (epa) obj6;
                TLObject tLObject9 = (TLObject) obj4;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj5;
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) obj2;
                qoa qoaVar = (qoa) obj;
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
                    TLMethod_messages_sendMultiMedia tLMethod_messages_sendMultiMedia = (TLMethod_messages_sendMultiMedia) qoaVar.c;
                    if (i3 >= 0 && i3 < tLMethod_messages_sendMultiMedia.multi_media.size()) {
                        tLMethod_messages_sendMultiMedia.multi_media.get(i3).media = tL_inputMediaUploadedPhoto;
                    }
                    ArrayList arrayList9 = qoaVar.A;
                    if (arrayList9 != null && i3 >= 0 && i3 < arrayList9.size()) {
                        qoaVar.A.set(i3, tL_inputMediaUploadedPhoto);
                    }
                    qoaVar.j = null;
                    qoaVar.i = null;
                    HashMap hashMap = qoaVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    epaVar.z0(qoaVar, tL_inputMediaUploadedPhoto, null, str19);
                    break;
                } else {
                    qoaVar.c();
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
                    i57.e0(i3).N1(tL_messages_stickerSet, true);
                    if (!i57.e0(i3).E0(tL_messages_stickerSet.set.id, true)) {
                        i57.e0(i3).j2(null, tLObject10, 2, null, false, false);
                    }
                    cn.h3(new xab((Object) tLObject10, (Object) document2, (byte) 20), 250L);
                    break;
                } else if (tL_error6 != null) {
                    if (ol4.r(tL_error6.text)) {
                        ol4.n(i3).u(new Object[]{tLMethod_stickers_addStickerToSet}, obj2);
                        break;
                    } else {
                        b61.e0(tL_error6);
                        break;
                    }
                }
                break;
            default:
                long[] jArr = (long[]) obj3;
                try {
                    ((float[][]) obj5)[i3] = rqb.c((pqb) obj4, jArr[i3] - 200, jArr[i3 + 1], ((long[][]) obj2)[i3], (rqb) obj6, (AtomicBoolean) obj);
                    break;
                } catch (Throwable th) {
                    rk4.e("Dictation: captions: can't hear the video", th);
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

    public /* synthetic */ rv(ly0 ly0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, gy0 gy0Var, iy0 iy0Var) {
        this.a = (byte) 1;
        this.e = ly0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = gy0Var;
        this.n = iy0Var;
    }

    public /* synthetic */ rv(ku6 ku6Var, String str, bl0 bl0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = ku6Var;
        this.b = str;
        this.f = bl0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ rv(je7 je7Var, int i, ArrayList arrayList, jv6 jv6Var, TLRPC.TL_error tL_error, TLObject tLObject, cq7 cq7Var) {
        this.a = (byte) 14;
        this.e = je7Var;
        this.d = i;
        this.f = arrayList;
        this.b = jv6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = cq7Var;
    }

    public /* synthetic */ rv(r28 r28Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = r28Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ rv(dya dyaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, z6c z6cVar, e eVar) {
        this.a = (byte) 16;
        this.e = dyaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = z6cVar;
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

    public /* synthetic */ rv(TLObject tLObject, ef efVar, Context context, int i, TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite, z6c z6cVar, po5 po5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = efVar;
        this.f = context;
        this.d = i;
        this.b = tLMethod_phone_exportGroupCallInvite;
        this.h = z6cVar;
        this.n = po5Var;
    }

    public /* synthetic */ rv(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, hr1 hr1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = hr1Var;
    }

    public /* synthetic */ rv(c cVar, v9d v9dVar, ob5 ob5Var, ArrayList arrayList, ArrayList arrayList2, int i, n9d n9dVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = v9dVar;
        this.c = ob5Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = n9dVar;
    }

    public /* synthetic */ rv(LaunchActivity launchActivity, TLObject tLObject, int i, eq3 eq3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = eq3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public /* synthetic */ rv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, ef efVar, mc6 mc6Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = efVar;
        this.n = mc6Var;
        this.b = str;
    }

    public /* synthetic */ rv(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, mc6 mc6Var, int i, String str) {
        this.a = (byte) 9;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = mc6Var;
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
