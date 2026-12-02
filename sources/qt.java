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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ qt(hd hdVar, x01 x01Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = hdVar;
        this.f = x01Var;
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
        oi8 oi8Var;
        String h;
        JSONObject jSONObject;
        TL_wallet.tonConnectSession tonconnectsession;
        JSONObject put;
        p pVar;
        p31 b0;
        int i;
        tj5 tj5Var;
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
                ut utVar = (ut) obj4;
                TLObject tLObject = (TLObject) obj5;
                String str = (String) obj3;
                ot otVar = (ot) obj2;
                TLRPC.TL_messages_getWebPage tL_messages_getWebPage = (TLRPC.TL_messages_getWebPage) obj;
                if (oVar.H0 != 0 && i3 == oVar.J0) {
                    if (utVar != null) {
                        utVar.b();
                    }
                    oVar.H0 = 0;
                    oVar.Z(false);
                    if (oVar.W) {
                        if (tLObject instanceof TLRPC.TL_messages_webPage) {
                            TLRPC.TL_messages_webPage tL_messages_webPage = (TLRPC.TL_messages_webPage) tLObject;
                            fg7.s1(oVar.Y).j4(tL_messages_webPage.users, false);
                            fg7.s1(oVar.Y).c4(tL_messages_webPage.chats, false);
                            TLRPC.WebPage webPage = tL_messages_webPage.webpage;
                            if (webPage == null || !(webPage.cached_page instanceof TL_iv.TL_page)) {
                                if (!((Boolean) otVar.run()).booleanValue()) {
                                    if (fg7.s1(oVar.Y).T2(tL_messages_getWebPage.url)) {
                                        oVar.d(1, tL_messages_getWebPage.url);
                                        break;
                                    } else {
                                        y01.u(oVar.M, tL_messages_getWebPage.url);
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
                            if (!((Boolean) otVar.run()).booleanValue()) {
                                if (fg7.s1(oVar.Y).T2(tL_messages_getWebPage.url)) {
                                    oVar.d(1, tL_messages_getWebPage.url);
                                    break;
                                } else {
                                    y01.u(oVar.M, tL_messages_getWebPage.url);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                cw0 cw0Var = (cw0) obj6;
                String str2 = (String) obj3;
                TLObject tLObject2 = (TLObject) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                yv0 yv0Var = (yv0) obj2;
                aw0 aw0Var = (aw0) obj;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("req_id", str2);
                    if (tLObject2 instanceof TLRPC.TL_dataJSON) {
                        jSONObject2.put("result", new JSONTokener(((TLRPC.TL_dataJSON) tLObject2).data).nextValue());
                    } else if (tL_error != null) {
                        jSONObject2.put("error", tL_error.text);
                    }
                    cw0.t(i3, yv0Var, aw0Var, "custom_method_invoked", jSONObject2);
                    break;
                } catch (Exception e) {
                    zd4.g(e, true);
                    cw0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj5;
                hd hdVar = (hd) obj6;
                Context context = (Context) obj4;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) obj3;
                atb atbVar = (atb) obj2;
                gf5 gf5Var = (gf5) obj;
                if (tLObject3 instanceof TL_phone.exportedGroupCallInvite) {
                    hdVar.dismiss();
                    w91.m0(context, this.d, exportgroupcallinvite.call, ((TL_phone.exportedGroupCallInvite) tLObject3).link, atbVar, true, true);
                } else {
                    hdVar.dismiss();
                }
                gl.d3(gf5Var);
                break;
            case 3:
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) obj6;
                TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                togglegroupcallsettings.call = inputGroupCall;
                togglegroupcallsettings.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(togglegroupcallsettings, new i91(i4, inputGroupCall, (String[]) obj4, (FrameLayout) obj5, (t96) obj3, (yx0) obj2, (atb) obj));
                break;
            case 4:
                c cVar2 = (c) obj6;
                ctc ctcVar = (ctc) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                wsc wscVar = (wsc) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                oi8 a6 = chatActivityEnterView.E3.a6(ctcVar, (l25) obj5);
                if (a6 == null) {
                    gl.C2(ctcVar);
                    break;
                } else {
                    int J0 = chatActivityEnterView.J0(etb.E8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        ysc yscVar = i5 < arrayList2.size() ? (ysc) arrayList2.get(i5) : null;
                        if (yscVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            q53 q53Var = ho3.J0;
                            a6.f(new k7(context2, charSequence, null, J0, z), 44, new yd((Object) wscVar, i5, (byte) 22));
                            cVar = cVar2;
                            oi8Var = a6;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = yscVar.a;
                            boolean z2 = i5 == i3;
                            q53 q53Var2 = ho3.J0;
                            k7 k7Var = new k7(context3, charSequence2, str3, J0, z2);
                            a6.f(k7Var, 54, null);
                            cVar = cVar2;
                            oi8Var = a6;
                            k7Var.setOnClickListener(new hf((Object) cVar, (Object) yscVar, J0, (Object) oi8Var, (byte) 2));
                        }
                        i5++;
                        a6 = oi8Var;
                        cVar2 = cVar;
                    }
                    oi8 oi8Var2 = a6;
                    oi8Var2.J = new no1(ctcVar, (byte) 17);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    oi8Var2.F = iArr[1];
                    oi8Var2.H = gl.M(316.0f);
                    oi8Var2.m();
                    break;
                }
            case 5:
                TLObject tLObject4 = (TLObject) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                AtomicInteger atomicInteger = (AtomicInteger) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                co1 co1Var = (co1) obj;
                if (((TLRPC.TL_error) obj6) == null && (tLObject4 instanceof TLRPC.TL_channels_channelParticipants)) {
                    arrayList3.set(i3, (TLRPC.TL_channels_channelParticipants) tLObject4);
                }
                atomicInteger.getAndIncrement();
                if (atomicInteger.get() == arrayList4.size()) {
                    co1Var.run();
                    break;
                }
                break;
            case 6:
                x75 x75Var = (x75) obj6;
                t75 t75Var = (t75) obj4;
                String str4 = (String) obj3;
                r55 r55Var = (r55) obj2;
                vhc vhcVar = (vhc) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = t75Var.d;
                    tonconnectsession = t75Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj5);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(r55Var, tonconnectsession, t75Var.h, t75Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", t75Var.i).put("disconnect", i3 < 0 && "disconnect".equals(t75Var.e));
                } catch (Exception e2) {
                    h = x75.h("encrypt response", e2);
                    jSONObject = null;
                }
                if (!fg7.s1(x75Var.a).Y3.edit().putString(x75.k(tonconnectsession.id, t75Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                h = null;
                gl.d3(new hz4((Object) x75Var, (Object) jSONObject, (Object) vhcVar, (Object) h, (Object) t75Var, (byte) 4));
                break;
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj6;
                Context context4 = (Context) obj4;
                TLRPC.User user = (TLRPC.User) obj5;
                JSONObject jSONObject4 = (JSONObject) obj3;
                atb atbVar2 = (atb) obj2;
                i85 i85Var = (i85) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i6 = this.d;
                    org.telegram.ui.Wallet.c D = org.telegram.ui.Wallet.c.D(i6);
                    String y = D.y();
                    byte[] E = D.E();
                    if (y == null || E == null || D.b == null) {
                        p31.c0(ue6.M0(2131742504, null));
                        i85Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                x75.G(y, jSONObject5);
                                l85.c(context4, i6, user, jSONObject5, y, (byte[]) E.clone(), atbVar2, i85Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                x75.I(jSONObject6, y, currentTime);
                                l85.d(context4, i6, user, new w75(jSONObject6), y, (byte[]) E.clone(), atbVar2, i85Var);
                            }
                            break;
                        } catch (Exception e3) {
                            p31.c0(x75.h("widget call", e3));
                            i85Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                oe5.a((hd) obj6, (x01) obj4, (TLObject) obj5, this.d, (Activity) obj3, (TLRPC.TL_inputGroupCallSlug) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLObject tLObject5 = (TLObject) obj5;
                x01 x01Var = (x01) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                fg7 fg7Var = (fg7) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.C1;
                if (tLObject5 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject5;
                    fg7Var.i4(user2, false, false);
                    if (rgc.D(user2)) {
                        if (x01Var != null) {
                            x01Var.b();
                        }
                        launchActivity2.m0(i3, user2.id, null);
                        break;
                    } else {
                        launchActivity2.X(i3, user2, str6, x01Var);
                        break;
                    }
                } else {
                    if (x01Var != null) {
                        x01Var.b();
                    }
                    StringBuilder sb = new StringBuilder("cant import contact token, err=");
                    sb.append(tL_error2 == null ? null : tL_error2.text);
                    zd4.d(sb.toString());
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        psb.y(null, 2131747852, p31.b0(Q), null);
                        break;
                    }
                }
                break;
            case 10:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                yk3 yk3Var = (yk3) obj4;
                e eVar = (e) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.C1;
                if (((TLObject) obj5) instanceof TLRPC.TL_boolTrue) {
                    nv6.d0(i3).H0(false, true, new hz4((Object) launchActivity3, (Object) yk3Var, (Object) eVar, (Object) user3, (Object) str8, (byte) 11));
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                TLObject tLObject6 = (TLObject) obj5;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj2;
                tj5 tj5Var2 = (tj5) obj;
                String str10 = (String) obj3;
                String str11 = LaunchActivity.C1;
                if (tL_error3 != null) {
                    boolean equalsIgnoreCase = "SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error3.text);
                    ArrayList arrayList5 = launchActivity4.e0;
                    if (equalsIgnoreCase) {
                        b0 = p31.b0((e) m00.g(1, arrayList5));
                        i = 2131747109;
                    } else {
                        b0 = p31.b0((e) m00.g(1, arrayList5));
                        i = 2131747110;
                    }
                    psb.y(null, i, b0, null);
                } else if (!launchActivity4.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        n9a n9aVar = launchActivity4.Y0;
                        launchActivity4.Y0 = null;
                        j2b.v(launchActivity4.P, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new d36(tj5Var2, c == true ? 1 : 0), new o36(n9aVar, b2));
                        break;
                    } else {
                        if (tLObject6 instanceof TLRPC.PaymentForm) {
                            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                            fg7.s1(i3).j4(paymentForm.users, false);
                            pVar = new p(paymentForm, null, str10, launchActivity4.N().getLastFragment());
                        } else {
                            pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                        }
                        if (pVar != null) {
                            n9a n9aVar2 = launchActivity4.Y0;
                            if (n9aVar2 != null) {
                                launchActivity4.Y0 = null;
                                pVar.a1 = new p36(n9aVar2, b2);
                            }
                            launchActivity4.t0(pVar);
                        }
                    }
                }
                try {
                    tj5Var2.run();
                    break;
                } catch (Exception e4) {
                    zd4.g(e4, true);
                    return;
                }
            case 12:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                TLObject tLObject7 = (TLObject) obj5;
                hd hdVar2 = (hd) obj2;
                tj5 tj5Var3 = (tj5) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.C1;
                ArrayList arrayList6 = launchActivity5.e0;
                if (!launchActivity5.isFinishing()) {
                    if (tL_error4 != null) {
                        tj5Var = tj5Var3;
                        launchActivity = launchActivity5;
                        if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.S() != null) {
                            et2.u(null, 2131748898, p31.b0(LaunchActivity.S()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M0 = ue6.M0(R.string.AppName, null);
                        hd hdVar3 = alertDialog$Builder.a;
                        hdVar3.S = M0;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder.j(ue6.M0(2131747545, null), null);
                        launchActivity.F0(alertDialog$Builder);
                    } else if (launchActivity5.p0 != null) {
                        TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject7;
                        TLRPC.Chat chat = chatInvite.chat;
                        if (chat != null) {
                            if (ae2.l0(chat)) {
                                TLRPC.Chat chat2 = chatInvite.chat;
                                if (!chat2.kicked) {
                                    if (!ae2.t0(chat2)) {
                                        if (!(chatInvite instanceof TLRPC.TL_chatInvitePeek)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            fg7.s1(i3).a4(chatInvite.chat, false);
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(chatInvite.chat);
                            vi7.a0(i3).n1(null, arrayList7, false, true);
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatInvite.chat.id);
                            if (arrayList6.isEmpty() || fg7.s1(i3).C(bundle, (e) m00.g(1, arrayList6), null, null)) {
                                boolean[] zArr2 = new boolean[1];
                                hdVar2.setOnCancelListener(new oo1(zArr2, c2 == true ? 1 : 0));
                                if (!chatInvite.chat.forum) {
                                    fg7.s1(i3).r0(-chatInvite.chat.id, 0, new x46(launchActivity5, tj5Var3, zArr2, bundle, chatInvite));
                                    break;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", chatInvite.chat.id);
                                    launchActivity5.t0(y4c.G0(launchActivity5, bundle2));
                                }
                            }
                            tj5Var = tj5Var3;
                        }
                        tj5Var = tj5Var3;
                        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                        if (tL_starsSubscriptionPricing == null || chatInvite.can_refulfill_subscription) {
                            e eVar2 = (e) m00.g(1, arrayList6);
                            eVar2.showDialog(new lz5(launchActivity5, chatInvite, str12, eVar2, eVar2 instanceof ov1 ? ((ov1) eVar2).Da : null));
                        } else {
                            long j = tL_starsSubscriptionPricing.amount;
                            fg7.s1(i3).a4(chatInvite.chat, false);
                            j2b.v(launchActivity5.P, false).i0(str12, chatInvite, new vy((Object) launchActivity5, j, (byte) 3));
                        }
                    } else {
                        tj5Var = tj5Var3;
                        launchActivity = launchActivity5;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity);
                        String M02 = ue6.M0(R.string.AppName, null);
                        hd hdVar32 = alertDialog$Builder2.a;
                        hdVar32.S = M02;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                            hdVar32.U = ue6.M0(2131750639, null);
                        } else if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED")) {
                            hdVar32.S = ue6.M0(2131750832, null);
                            hdVar32.U = ue6.M0(2131748898, null);
                        } else {
                            hdVar32.U = ue6.M0(2131748821, null);
                        }
                        alertDialog$Builder2.j(ue6.M0(2131747545, null), null);
                        launchActivity.F0(alertDialog$Builder2);
                    }
                    try {
                        tj5Var.run();
                        break;
                    } catch (Exception e5) {
                        zd4.g(e5, true);
                        return;
                    }
                }
                break;
            case 13:
                fk6 fk6Var = (fk6) obj6;
                String str14 = (String) obj3;
                ri0 ri0Var = (ri0) obj4;
                List list = (List) obj5;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                xk6 xk6Var = fk6Var.w;
                StringBuilder p = zo8.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(ni0.i(ri0Var.a));
                zd4.b(p.toString());
                int i7 = ri0Var.a;
                if (i7 != 0) {
                    fk6Var.e = "BILLING_".concat(ni0.i(i7));
                    new p31(xk6Var.a0, null).H(R.raw.error, ue6.a0(null, null, 2131743520, ni0.i(ri0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    pt8 pt8Var = (pt8) list.get(0);
                    mt8 a = pt8Var.a();
                    TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = new TLRPC.TL_inputStorePaymentAuthCode();
                    tL_inputStorePaymentAuthCode.currency = a.c;
                    tL_inputStorePaymentAuthCode.amount = (long) (Math.pow(10.0d, ni0.h().g(tL_inputStorePaymentAuthCode.currency)) * (a.b / 1000000.0d));
                    tL_inputStorePaymentAuthCode.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    tL_inputStorePaymentAuthCode.phone_number = str16;
                    int i8 = this.d;
                    tL_inputStorePaymentAuthCode.premium_days = i8;
                    StringBuilder p2 = zo8.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(tL_inputStorePaymentAuthCode.currency);
                    p2.append(" amount=");
                    p2.append(tL_inputStorePaymentAuthCode.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    zd4.b(p2.toString());
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentAuthCode;
                    i2 = ((e) xk6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_payments_canPurchaseStore, new i91(fk6Var, a, i8, pt8Var, tL_inputStorePaymentAuthCode, str14, tL_payments_canPurchaseStore, (byte) 3), 10);
                    break;
                } else {
                    fk6Var.e = "PRODUCT_NOT_FOUND";
                    new p31(xk6Var.a0, null).H(R.raw.error, ue6.a0(null, null, 2131743520, "PRODUCT_NOT_FOUND"));
                    break;
                }
            case 14:
                ArrayList arrayList8 = (ArrayList) obj4;
                fl6 fl6Var = (fl6) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject8 = (TLObject) obj5;
                fg7 fg7Var2 = (fg7) obj;
                v47 v47Var = ((r47) obj6).h;
                if (v47Var.k0 != 0 && i3 == v47Var.j0 && v47Var.E != null && v47Var.y != null) {
                    v47Var.W(fl6Var, arrayList8, false);
                    if (tL_error5 == null) {
                        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject8;
                        fg7Var2.j4(tL_channels_channelParticipants.users, false);
                        fg7Var2.c4(tL_channels_channelParticipants.chats, false);
                        v47Var.y.isEmpty();
                        if (!tL_channels_channelParticipants.participants.isEmpty()) {
                            long e6 = dgc.h(v47Var.f).e();
                            for (int i9 = 0; i9 < tL_channels_channelParticipants.participants.size(); i9++) {
                                long B1 = z77.B1(tL_channels_channelParticipants.participants.get(i9).peer);
                                if (v47Var.E.h(B1) < 0 && ((B1 != 0 || v47Var.E.h(e6) < 0) && (v47Var.l0 || (B1 != e6 && B1 != 0)))) {
                                    if (B1 < 0) {
                                        TLRPC.Chat M03 = fg7Var2.M0(Long.valueOf(-B1));
                                        if (M03 == null) {
                                            break;
                                        } else {
                                            v47Var.y.add(M03);
                                        }
                                    } else {
                                        TLRPC.User X1 = fg7Var2.X1(Long.valueOf(B1));
                                        if (X1 == null) {
                                            break;
                                        } else {
                                            v47Var.y.add(X1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    v47Var.f();
                    v47Var.W.a(!v47Var.y.isEmpty());
                }
                v47Var.k0 = 0;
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
                    hx5 K = hx5.K(profileActivity, view);
                    K.Z(profileActivity.a.Z0(view, false));
                    K.w = false;
                    K.b(R.drawable.msg_copy, ue6.M0(2131751724, null), new j95((Object) profileActivity, (Object) str17, i3, (byte) 27), false);
                    K.l(R.drawable.msg_translate, ue6.M0(2131743598, null), new r17(profileActivity, strArr, str18, str17, (byte) 28), zArr3[0]);
                    K.c0();
                    break;
                }
                break;
            case 16:
                StringBuilder sb2 = new StringBuilder();
                rw6.v(sb2, fg7.s1(i3).N2, "/", (String) obj3, "/c/");
                sb2.append(((TL_stars.TL_starGiftCollection) obj4).collection_id);
                String sb3 = sb2.toString();
                new hy8((cla) obj6, (Context) obj5, sb3, sb3, (atb) obj2, (e) obj).show();
                break;
            case 17:
                oca ocaVar = (oca) obj6;
                TLObject tLObject9 = (TLObject) obj5;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj4;
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) obj2;
                aca acaVar = (aca) obj;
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
                    TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) acaVar.c;
                    if (i3 >= 0 && i3 < tL_messages_sendMultiMedia.multi_media.size()) {
                        tL_messages_sendMultiMedia.multi_media.get(i3).media = tL_inputMediaUploadedPhoto;
                    }
                    ArrayList arrayList9 = acaVar.A;
                    if (arrayList9 != null && i3 >= 0 && i3 < arrayList9.size()) {
                        acaVar.A.set(i3, tL_inputMediaUploadedPhoto);
                    }
                    acaVar.j = null;
                    acaVar.i = null;
                    HashMap hashMap = acaVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    ocaVar.z0(acaVar, tL_inputMediaUploadedPhoto, null, str19);
                    break;
                } else {
                    acaVar.c();
                    break;
                }
                break;
            default:
                TLObject tLObject10 = (TLObject) obj5;
                TLRPC.Document document2 = (TLRPC.Document) obj4;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = (TLRPC.TL_stickers_addStickerToSet) obj;
                ((hd) obj6).dismiss();
                if (tLObject10 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject10;
                    nv6.d0(i3).M1(tL_messages_stickerSet, true);
                    if (!nv6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                        nv6.d0(i3).i2(null, tLObject10, 2, null, false, false);
                    }
                    gl.e3(new w1b((Object) tLObject10, (Object) document2, (byte) 8), 250L);
                    break;
                } else if (tL_error6 != null) {
                    if (ue4.r(tL_error6.text)) {
                        ue4.n(i3).u(new Object[]{tL_stickers_addStickerToSet}, obj2);
                        break;
                    } else {
                        p31.e0(tL_error6);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ qt(hd hdVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 18;
        this.e = hdVar;
        this.c = tLObject;
        this.d = i;
        this.f = document;
        this.b = tL_error;
        this.h = obj;
        this.n = tL_stickers_addStickerToSet;
    }

    public /* synthetic */ qt(cw0 cw0Var, String str, TLObject tLObject, TLRPC.TL_error tL_error, int i, yv0 yv0Var, aw0 aw0Var) {
        this.a = (byte) 1;
        this.e = cw0Var;
        this.b = str;
        this.c = tLObject;
        this.f = tL_error;
        this.d = i;
        this.h = yv0Var;
        this.n = aw0Var;
    }

    public /* synthetic */ qt(fk6 fk6Var, String str, ri0 ri0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = fk6Var;
        this.b = str;
        this.f = ri0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ qt(r47 r47Var, int i, ArrayList arrayList, fl6 fl6Var, TLRPC.TL_error tL_error, TLObject tLObject, fg7 fg7Var) {
        this.a = (byte) 14;
        this.e = r47Var;
        this.d = i;
        this.f = arrayList;
        this.b = fl6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = fg7Var;
    }

    public /* synthetic */ qt(kr7 kr7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = kr7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ qt(cla claVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, atb atbVar, e eVar) {
        this.a = (byte) 16;
        this.e = claVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = atbVar;
        this.n = eVar;
    }

    public /* synthetic */ qt(Object obj, int i, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ qt(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
        this.b = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ qt(TLObject tLObject, hd hdVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, atb atbVar, gf5 gf5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = hdVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = atbVar;
        this.n = gf5Var;
    }

    public /* synthetic */ qt(TLRPC.TL_error tL_error, TLObject tLObject, ArrayList arrayList, int i, AtomicInteger atomicInteger, ArrayList arrayList2, co1 co1Var) {
        this.a = (byte) 5;
        this.e = tL_error;
        this.c = tLObject;
        this.f = arrayList;
        this.d = i;
        this.b = atomicInteger;
        this.h = arrayList2;
        this.n = co1Var;
    }

    public /* synthetic */ qt(c cVar, ctc ctcVar, l25 l25Var, ArrayList arrayList, ArrayList arrayList2, int i, wsc wscVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = ctcVar;
        this.c = l25Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = wscVar;
    }

    public /* synthetic */ qt(LaunchActivity launchActivity, TLObject tLObject, int i, yk3 yk3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = yk3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public /* synthetic */ qt(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, hd hdVar, tj5 tj5Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = hdVar;
        this.n = tj5Var;
        this.b = str;
    }

    public /* synthetic */ qt(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, tj5 tj5Var, int i, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = tj5Var;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ qt(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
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
