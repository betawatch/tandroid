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
import org.telegram.messenger.MediaController;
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
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.o;
import org.telegram.ui.p;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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

    public /* synthetic */ rt(int i, ArrayList arrayList, ArrayList arrayList2, Integer num, hp6 hp6Var, hp6 hp6Var2, hp6 hp6Var3) {
        this.a = (byte) 14;
        this.d = i;
        this.e = arrayList;
        this.f = arrayList2;
        this.c = num;
        this.b = hp6Var;
        this.h = hp6Var2;
        this.n = hp6Var3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:0x03f7, code lost:
    
        if (r14.chat.has_geo != false) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04fc  */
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
        p pVar;
        e31 b0;
        int i;
        sh5 sh5Var;
        LaunchActivity launchActivity;
        int i2;
        byte b = this.a;
        byte b2 = 3;
        int i3 = this.d;
        byte b3 = 0;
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
                            ce7.s1(oVar.Y).j4(tL_messages_webPage.users, false);
                            ce7.s1(oVar.Y).c4(tL_messages_webPage.chats, false);
                            TLRPC.WebPage webPage = tL_messages_webPage.webpage;
                            if (webPage == null || !(webPage.cached_page instanceof TL_iv.TL_page)) {
                                if (!((Boolean) ptVar.run()).booleanValue()) {
                                    if (ce7.s1(oVar.Y).T2(tL_messages_getWebPage.url)) {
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
                                if (ce7.s1(oVar.Y).T2(tL_messages_getWebPage.url)) {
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
                    yc4.g(e, true);
                    rv0Var.Y(null);
                    return;
                }
            case 2:
                TLObject tLObject3 = (TLObject) obj5;
                hd hdVar = (hd) obj6;
                Context context = (Context) obj4;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) obj3;
                kqb kqbVar = (kqb) obj2;
                ed5 ed5Var = (ed5) obj;
                if (tLObject3 instanceof TL_phone.exportedGroupCallInvite) {
                    hdVar.dismiss();
                    k91.k0(context, this.d, exportgroupcallinvite.call, ((TL_phone.exportedGroupCallInvite) tLObject3).link, kqbVar, true, true);
                } else {
                    hdVar.dismiss();
                }
                gl.d3(ed5Var);
                break;
            case 3:
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) obj6;
                TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                togglegroupcallsettings.call = inputGroupCall;
                togglegroupcallsettings.reset_invite_hash = true;
                int i4 = this.d;
                ConnectionsManager.getInstance(i4).sendRequest(togglegroupcallsettings, new w81(i4, inputGroupCall, (String[]) obj4, (FrameLayout) obj5, (s76) obj3, (nx0) obj2, (kqb) obj));
                break;
            case 4:
                c cVar2 = (c) obj6;
                nqc nqcVar = (nqc) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                hqc hqcVar = (hqc) obj;
                ChatActivityEnterView chatActivityEnterView = cVar2.a;
                bg8 Z5 = chatActivityEnterView.E3.Z5(nqcVar, (t05) obj5);
                if (Z5 == null) {
                    gl.C2(nqcVar);
                    break;
                } else {
                    int J0 = chatActivityEnterView.J0(pqb.E8);
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        jqc jqcVar = i5 < arrayList2.size() ? (jqc) arrayList2.get(i5) : null;
                        if (jqcVar == null) {
                            Context context2 = chatActivityEnterView.getContext();
                            CharSequence charSequence = (CharSequence) arrayList.get(i5);
                            boolean z = i5 == i3;
                            t43 t43Var = ln3.J0;
                            Z5.e(new k7(context2, charSequence, null, J0, z), 44, new yd((Object) hqcVar, i5, (byte) 22));
                            cVar = cVar2;
                        } else {
                            Context context3 = chatActivityEnterView.getContext();
                            CharSequence charSequence2 = (CharSequence) arrayList.get(i5);
                            String str3 = jqcVar.a;
                            boolean z2 = i5 == i3;
                            t43 t43Var2 = ln3.J0;
                            k7 k7Var = new k7(context3, charSequence2, str3, J0, z2);
                            Z5.e(k7Var, 54, null);
                            cVar = cVar2;
                            int i6 = J0;
                            J0 = i6;
                            k7Var.setOnClickListener(new hf((Object) cVar, (Object) jqcVar, i6, (Object) Z5, (byte) 2));
                        }
                        i5++;
                        cVar2 = cVar;
                    }
                    Z5.J = new io1(nqcVar, (byte) 15);
                    int[] iArr = new int[2];
                    chatActivityEnterView.getLocationInWindow(iArr);
                    Z5.F = iArr[1];
                    Z5.H = gl.M(316.0f);
                    Z5.j();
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
                x55 x55Var = (x55) obj6;
                t55 t55Var = (t55) obj4;
                String str4 = (String) obj3;
                z35 z35Var = (z35) obj2;
                gfc gfcVar = (gfc) obj;
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    String str5 = t55Var.d;
                    tonconnectsession = t55Var.a;
                    JSONObject put2 = jSONObject3.put("id", str5);
                    if (i3 < 0) {
                        put2.put("result", obj5);
                    } else {
                        if (str4 == null) {
                            str4 = "Could not complete request";
                        }
                        put2.put("error", new JSONObject().put("code", i3).put("message", str4));
                    }
                    put = new JSONObject().put("body", WalletEngine2.tonConnectCrypto(z35Var, tonconnectsession, t55Var.h, t55Var.g, new JSONObject().put("encrypt", put2)).getString("body")).put("traceId", t55Var.i).put("disconnect", i3 < 0 && "disconnect".equals(t55Var.e));
                } catch (Exception e2) {
                    h = x55.h("encrypt response", e2);
                    jSONObject = null;
                }
                if (!ce7.s1(x55Var.a).Y3.edit().putString(x55.k(tonconnectsession.id, t55Var.b), put.toString()).commit()) {
                    throw new IllegalStateException("Could not save TON Connect response");
                }
                jSONObject = put;
                h = null;
                gl.d3(new qx4((Object) x55Var, (Object) jSONObject, (Object) gfcVar, (Object) h, (Object) t55Var, (byte) 4));
                break;
                break;
            case 7:
                boolean[] zArr = (boolean[]) obj6;
                Context context4 = (Context) obj4;
                TLRPC.User user = (TLRPC.User) obj5;
                JSONObject jSONObject4 = (JSONObject) obj3;
                kqb kqbVar2 = (kqb) obj2;
                i65 i65Var = (i65) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i7 = this.d;
                    org.telegram.ui.Wallet.c C = org.telegram.ui.Wallet.c.C(i7);
                    String x = C.x();
                    byte[] D = C.D();
                    if (x == null || D == null || C.b == null) {
                        e31.c0(sc6.M0(2131742582, null));
                        i65Var.a();
                        break;
                    } else {
                        int currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                        try {
                            if ("signData".equals(jSONObject4.optString("method"))) {
                                JSONObject jSONObject5 = jSONObject4.getJSONObject("payload");
                                x55.G(x, jSONObject5);
                                l65.c(context4, i7, user, jSONObject5, x, (byte[]) D.clone(), kqbVar2, i65Var);
                            } else {
                                JSONObject jSONObject6 = jSONObject4.getJSONObject("transaction");
                                x55.I(jSONObject6, x, currentTime);
                                l65.d(context4, i7, user, new w55(jSONObject6), x, (byte[]) D.clone(), kqbVar2, i65Var);
                            }
                            break;
                        } catch (Exception e3) {
                            e31.c0(x55.h("widget call", e3));
                            i65Var.a();
                            return;
                        }
                    }
                }
                break;
            case 8:
                mc5.a((hd) obj6, (m01) obj4, (TLObject) obj5, this.d, (Activity) obj3, (TLRPC.TL_inputGroupCallSlug) obj2, (TLRPC.TL_error) obj);
                break;
            case 9:
                LaunchActivity launchActivity2 = (LaunchActivity) obj6;
                TLObject tLObject5 = (TLObject) obj5;
                m01 m01Var = (m01) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ce7 ce7Var = (ce7) obj;
                String str6 = (String) obj3;
                String str7 = LaunchActivity.C1;
                if (tLObject5 instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject5;
                    ce7Var.i4(user2, false, false);
                    if (cec.D(user2)) {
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
                    yc4.d(sb.toString());
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        mqb.x(null, 2131747857, e31.b0(Q), null);
                        break;
                    }
                }
                break;
            case 10:
                LaunchActivity launchActivity3 = (LaunchActivity) obj6;
                dk3 dk3Var = (dk3) obj4;
                e eVar = (e) obj2;
                TLRPC.User user3 = (TLRPC.User) obj;
                String str8 = (String) obj3;
                String str9 = LaunchActivity.C1;
                if (((TLObject) obj5) instanceof TLRPC.TL_boolTrue) {
                    ot6.d0(i3).H0(false, true, new qx4((Object) launchActivity3, (Object) dk3Var, (Object) eVar, (Object) user3, (Object) str8, (byte) 11));
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity4 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                TLObject tLObject6 = (TLObject) obj5;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) obj2;
                sh5 sh5Var2 = (sh5) obj;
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
                    mqb.x(null, i, b0, null);
                } else if (!launchActivity4.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        c7a c7aVar = launchActivity4.Y0;
                        launchActivity4.Y0 = null;
                        wza.v(launchActivity4.P, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new d16(sh5Var2, c == true ? 1 : 0), new o16(c7aVar, b3));
                        break;
                    } else {
                        if (tLObject6 instanceof TLRPC.PaymentForm) {
                            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                            ce7.s1(i3).j4(paymentForm.users, false);
                            pVar = new p(paymentForm, null, str10, launchActivity4.N().getLastFragment());
                        } else {
                            pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                        }
                        if (pVar != null) {
                            c7a c7aVar2 = launchActivity4.Y0;
                            if (c7aVar2 != null) {
                                launchActivity4.Y0 = null;
                                pVar.a1 = new p16(c7aVar2, b3);
                            }
                            launchActivity4.t0(pVar);
                        }
                    }
                }
                try {
                    sh5Var2.run();
                    break;
                } catch (Exception e4) {
                    yc4.g(e4, true);
                    return;
                }
            case 12:
                LaunchActivity launchActivity5 = (LaunchActivity) obj6;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                TLObject tLObject7 = (TLObject) obj5;
                hd hdVar2 = (hd) obj2;
                sh5 sh5Var3 = (sh5) obj;
                String str12 = (String) obj3;
                String str13 = LaunchActivity.C1;
                ArrayList arrayList6 = launchActivity5.e0;
                if (!launchActivity5.isFinishing()) {
                    if (tL_error4 != null) {
                        sh5Var = sh5Var3;
                        launchActivity = launchActivity5;
                        if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED") && LaunchActivity.S() != null) {
                            ks2.v(null, 2131748898, e31.b0(LaunchActivity.S()), R.raw.linkbroken, 36);
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M0 = sc6.M0(R.string.AppName, null);
                        hd hdVar3 = alertDialog$Builder.a;
                        hdVar3.S = M0;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                        }
                        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                        launchActivity.F0(alertDialog$Builder);
                    } else if (launchActivity5.p0 != null) {
                        TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject7;
                        TLRPC.Chat chat = chatInvite.chat;
                        if (chat != null) {
                            if (fd2.l0(chat)) {
                                TLRPC.Chat chat2 = chatInvite.chat;
                                if (!chat2.kicked) {
                                    if (!fd2.t0(chat2)) {
                                        if (!(chatInvite instanceof TLRPC.TL_chatInvitePeek)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            ce7.s1(i3).a4(chatInvite.chat, false);
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(chatInvite.chat);
                            rg7.a0(i3).n1(null, arrayList7, false, true);
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatInvite.chat.id);
                            if (arrayList6.isEmpty() || ce7.s1(i3).C(bundle, (e) b00.g(1, arrayList6), null, null)) {
                                boolean[] zArr2 = new boolean[1];
                                hdVar2.setOnCancelListener(new bo1(zArr2, c2 == true ? 1 : 0));
                                if (!chatInvite.chat.forum) {
                                    ce7.s1(i3).r0(-chatInvite.chat.id, 0, new x26(launchActivity5, sh5Var3, zArr2, bundle, chatInvite));
                                    break;
                                } else {
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putLong("chat_id", chatInvite.chat.id);
                                    launchActivity5.t0(k2c.F0(launchActivity5, bundle2));
                                }
                            }
                            sh5Var = sh5Var3;
                        }
                        sh5Var = sh5Var3;
                        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = chatInvite.subscription_pricing;
                        if (tL_starsSubscriptionPricing == null || chatInvite.can_refulfill_subscription) {
                            e eVar2 = (e) b00.g(1, arrayList6);
                            eVar2.showDialog(new kx5(launchActivity5, chatInvite, str12, eVar2, eVar2 instanceof cv1 ? ((cv1) eVar2).Ca : null));
                        } else {
                            long j = tL_starsSubscriptionPricing.amount;
                            ce7.s1(i3).a4(chatInvite.chat, false);
                            wza.v(launchActivity5.P, false).i0(str12, chatInvite, new jy(launchActivity5, j, b2));
                        }
                    } else {
                        sh5Var = sh5Var3;
                        launchActivity = launchActivity5;
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(launchActivity);
                        String M02 = sc6.M0(R.string.AppName, null);
                        hd hdVar32 = alertDialog$Builder2.a;
                        hdVar32.S = M02;
                        if (!tL_error4.text.startsWith("FLOOD_WAIT")) {
                            hdVar32.U = sc6.M0(2131750639, null);
                        } else if (tL_error4.text.startsWith("INVITE_HASH_EXPIRED")) {
                            hdVar32.S = sc6.M0(2131750832, null);
                            hdVar32.U = sc6.M0(2131748898, null);
                        } else {
                            hdVar32.U = sc6.M0(2131748821, null);
                        }
                        alertDialog$Builder2.j(sc6.M0(2131747550, null), null);
                        launchActivity.F0(alertDialog$Builder2);
                    }
                    try {
                        sh5Var.run();
                        break;
                    } catch (Exception e5) {
                        yc4.g(e5, true);
                        return;
                    }
                }
                break;
            case 13:
                ei6 ei6Var = (ei6) obj6;
                String str14 = (String) obj3;
                gi0 gi0Var = (gi0) obj4;
                List list = (List) obj5;
                String str15 = (String) obj2;
                String str16 = (String) obj;
                vi6 vi6Var = ei6Var.w;
                StringBuilder p = km8.p("LoginBilling queried \"", str14, "\" product: ");
                p.append(di0.i(gi0Var.a));
                yc4.b(p.toString());
                int i8 = gi0Var.a;
                if (i8 != 0) {
                    ei6Var.e = "BILLING_".concat(di0.i(i8));
                    new e31(vi6Var.a0, null).H(R.raw.error, sc6.a0(null, null, 2131743525, di0.i(gi0Var.a)));
                    break;
                } else if (list != null && !list.isEmpty()) {
                    cr8 cr8Var = (cr8) list.get(0);
                    zq8 a = cr8Var.a();
                    TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = new TLRPC.TL_inputStorePaymentAuthCode();
                    tL_inputStorePaymentAuthCode.currency = a.c;
                    tL_inputStorePaymentAuthCode.amount = (long) (Math.pow(10.0d, di0.h().g(tL_inputStorePaymentAuthCode.currency)) * (a.b / 1000000.0d));
                    tL_inputStorePaymentAuthCode.phone_code_hash = TextUtils.isEmpty(str15) ? "" : str15;
                    tL_inputStorePaymentAuthCode.phone_number = str16;
                    int i9 = this.d;
                    tL_inputStorePaymentAuthCode.premium_days = i9;
                    StringBuilder p2 = km8.p("LoginBilling found \"", str14, "\" product, with currency=");
                    p2.append(tL_inputStorePaymentAuthCode.currency);
                    p2.append(" amount=");
                    p2.append(tL_inputStorePaymentAuthCode.amount);
                    p2.append("; phone=");
                    p2.append(str16);
                    p2.append(", phone_code_hash=");
                    p2.append(str15);
                    yc4.b(p2.toString());
                    TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                    tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentAuthCode;
                    i2 = ((e) vi6Var).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_payments_canPurchaseStore, new w81(ei6Var, a, i9, cr8Var, tL_inputStorePaymentAuthCode, str14, tL_payments_canPurchaseStore, (byte) 3), 10);
                    break;
                } else {
                    ei6Var.e = "PRODUCT_NOT_FOUND";
                    new e31(vi6Var.a0, null).H(R.raw.error, sc6.a0(null, null, 2131743525, "PRODUCT_NOT_FOUND"));
                    break;
                }
                break;
            case 14:
                ArrayList arrayList8 = (ArrayList) obj6;
                ArrayList arrayList9 = (ArrayList) obj4;
                Integer num = (Integer) obj5;
                hp6 hp6Var = (hp6) obj3;
                hp6 hp6Var2 = (hp6) obj2;
                hp6 hp6Var3 = (hp6) obj;
                String[] strArr = MediaController.W1;
                boolean V0 = PhotoViewer.q0().V0();
                int i10 = this.d;
                if (!V0 || MediaController.m2) {
                    MediaController.c2 = arrayList8;
                    MediaController.d2 = arrayList9;
                    MediaController.e2 = null;
                    MediaController.b2 = hp6Var2;
                    MediaController.a2 = hp6Var;
                    ep7.e().k(ep7.r2, Integer.valueOf(i10), arrayList8, arrayList9, num);
                    break;
                } else {
                    rt rtVar = MediaController.e2;
                    if (rtVar != null) {
                        gl.r(rtVar);
                    }
                    rt rtVar2 = new rt(i10, arrayList8, arrayList9, num, hp6Var, hp6Var2, hp6Var3);
                    MediaController.e2 = rtVar2;
                    gl.e3(rtVar2, 1000L);
                    break;
                }
            case 15:
                ArrayList arrayList10 = (ArrayList) obj4;
                ej6 ej6Var = (ej6) obj3;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                TLObject tLObject8 = (TLObject) obj5;
                ce7 ce7Var2 = (ce7) obj;
                v27 v27Var = ((r27) obj6).h;
                if (v27Var.k0 != 0 && i3 == v27Var.j0 && v27Var.E != null && v27Var.y != null) {
                    v27Var.W(ej6Var, arrayList10, false);
                    if (tL_error5 == null) {
                        TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject8;
                        ce7Var2.j4(tL_channels_channelParticipants.users, false);
                        ce7Var2.c4(tL_channels_channelParticipants.chats, false);
                        v27Var.y.isEmpty();
                        if (!tL_channels_channelParticipants.participants.isEmpty()) {
                            long e6 = pdc.h(v27Var.f).e();
                            for (int i11 = 0; i11 < tL_channels_channelParticipants.participants.size(); i11++) {
                                long B1 = y57.B1(tL_channels_channelParticipants.participants.get(i11).peer);
                                if (v27Var.E.h(B1) < 0 && ((B1 != 0 || v27Var.E.h(e6) < 0) && (v27Var.l0 || (B1 != e6 && B1 != 0)))) {
                                    if (B1 < 0) {
                                        TLRPC.Chat M03 = ce7Var2.M0(Long.valueOf(-B1));
                                        if (M03 == null) {
                                            break;
                                        } else {
                                            v27Var.y.add(M03);
                                        }
                                    } else {
                                        TLRPC.User X1 = ce7Var2.X1(Long.valueOf(B1));
                                        if (X1 == null) {
                                            break;
                                        } else {
                                            v27Var.y.add(X1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    v27Var.f();
                    v27Var.W.a(!v27Var.y.isEmpty());
                }
                v27Var.k0 = 0;
                break;
            case 16:
                ProfileActivity profileActivity = (ProfileActivity) obj6;
                View view = (View) obj4;
                String str17 = (String) obj3;
                boolean[] zArr3 = (boolean[]) obj5;
                String[] strArr2 = (String[]) obj2;
                String str18 = (String) obj;
                RectF rectF = ProfileActivity.Z6;
                if (profileActivity.getParentActivity() != null) {
                    gv5 K = gv5.K(profileActivity, view);
                    K.Z(profileActivity.a.Y0(view, false));
                    K.w = false;
                    K.b(R.drawable.msg_copy, sc6.M0(2131751724, null), new i75((Object) profileActivity, (Object) str17, i3, (byte) 26), false);
                    K.l(R.drawable.msg_translate, sc6.M0(2131743603, null), new sz6(profileActivity, strArr2, str18, str17, (byte) 28), zArr3[0]);
                    K.c0();
                    break;
                }
                break;
            case 17:
                StringBuilder sb2 = new StringBuilder();
                uv6.u(sb2, ce7.s1(i3).N2, "/", (String) obj3, "/c/");
                sb2.append(((TL_stars.TL_starGiftCollection) obj4).collection_id);
                String sb3 = sb2.toString();
                new uv8((pia) obj6, (Context) obj5, sb3, sb3, (kqb) obj2, (e) obj).show();
                break;
            case 18:
                eaa eaaVar = (eaa) obj6;
                TLObject tLObject9 = (TLObject) obj5;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj4;
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = (TLRPC.TL_inputMediaUploadedDocument) obj2;
                p9a p9aVar = (p9a) obj;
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
                    TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia = (TLRPC.TL_messages_sendMultiMedia) p9aVar.c;
                    if (i3 >= 0 && i3 < tL_messages_sendMultiMedia.multi_media.size()) {
                        tL_messages_sendMultiMedia.multi_media.get(i3).media = tL_inputMediaUploadedPhoto;
                    }
                    ArrayList arrayList11 = p9aVar.A;
                    if (arrayList11 != null && i3 >= 0 && i3 < arrayList11.size()) {
                        p9aVar.A.set(i3, tL_inputMediaUploadedPhoto);
                    }
                    p9aVar.j = null;
                    p9aVar.i = null;
                    HashMap hashMap = p9aVar.E;
                    if (hashMap != null) {
                        hashMap.remove(str19 + "_ct");
                    }
                    eaaVar.z0(p9aVar, tL_inputMediaUploadedPhoto, null, str19);
                    break;
                } else {
                    p9aVar.c();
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
                    ot6.d0(i3).M1(tL_messages_stickerSet, true);
                    if (!ot6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                        ot6.d0(i3).i2(null, tLObject10, 2, null, false, false);
                    }
                    gl.e3(new h0b(tLObject10, document2, (byte) 6), 250L);
                    break;
                } else if (tL_error6 != null) {
                    if (td4.r(tL_error6.text)) {
                        td4.n(i3).u(new Object[]{tL_stickers_addStickerToSet}, obj2);
                        break;
                    } else {
                        e31.e0(tL_error6);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rt(hd hdVar, m01 m01Var, TLObject tLObject, int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.e = hdVar;
        this.f = m01Var;
        this.c = tLObject;
        this.d = i;
        this.b = activity;
        this.h = tL_inputGroupCallSlug;
        this.n = tL_error;
    }

    public /* synthetic */ rt(hd hdVar, TLObject tLObject, int i, TLRPC.Document document, TLRPC.TL_error tL_error, Object obj, TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet) {
        this.a = (byte) 19;
        this.e = hdVar;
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

    public /* synthetic */ rt(ei6 ei6Var, String str, gi0 gi0Var, List list, String str2, String str3, int i) {
        this.a = (byte) 13;
        this.e = ei6Var;
        this.b = str;
        this.f = gi0Var;
        this.c = list;
        this.h = str2;
        this.n = str3;
        this.d = i;
    }

    public /* synthetic */ rt(r27 r27Var, int i, ArrayList arrayList, ej6 ej6Var, TLRPC.TL_error tL_error, TLObject tLObject, ce7 ce7Var) {
        this.a = (byte) 15;
        this.e = r27Var;
        this.d = i;
        this.f = arrayList;
        this.b = ej6Var;
        this.h = tL_error;
        this.c = tLObject;
        this.n = ce7Var;
    }

    public /* synthetic */ rt(ap7 ap7Var, TLObject tLObject, Object obj, TLObject tLObject2, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.e = ap7Var;
        this.c = tLObject;
        this.f = obj;
        this.h = tLObject2;
        this.n = obj2;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ rt(pia piaVar, int i, String str, TL_stars.TL_starGiftCollection tL_starGiftCollection, Context context, kqb kqbVar, e eVar) {
        this.a = (byte) 17;
        this.e = piaVar;
        this.d = i;
        this.b = str;
        this.f = tL_starGiftCollection;
        this.c = context;
        this.h = kqbVar;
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

    public /* synthetic */ rt(TLObject tLObject, hd hdVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, kqb kqbVar, ed5 ed5Var) {
        this.a = (byte) 2;
        this.c = tLObject;
        this.e = hdVar;
        this.f = context;
        this.d = i;
        this.b = exportgroupcallinvite;
        this.h = kqbVar;
        this.n = ed5Var;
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

    public /* synthetic */ rt(c cVar, nqc nqcVar, t05 t05Var, ArrayList arrayList, ArrayList arrayList2, int i, hqc hqcVar) {
        this.a = (byte) 4;
        this.e = cVar;
        this.f = nqcVar;
        this.c = t05Var;
        this.b = arrayList;
        this.h = arrayList2;
        this.d = i;
        this.n = hqcVar;
    }

    public /* synthetic */ rt(LaunchActivity launchActivity, TLObject tLObject, int i, dk3 dk3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 10;
        this.e = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.f = dk3Var;
        this.h = eVar;
        this.n = user;
        this.b = str;
    }

    public /* synthetic */ rt(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, hd hdVar, sh5 sh5Var, String str) {
        this.a = (byte) 12;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.h = hdVar;
        this.n = sh5Var;
        this.b = str;
    }

    public /* synthetic */ rt(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug, sh5 sh5Var, int i, String str) {
        this.a = (byte) 11;
        this.e = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.h = tL_inputInvoiceSlug;
        this.n = sh5Var;
        this.d = i;
        this.b = str;
    }

    public /* synthetic */ rt(ProfileActivity profileActivity, View view, String str, int i, boolean[] zArr, String[] strArr, String str2) {
        this.a = (byte) 16;
        this.e = profileActivity;
        this.f = view;
        this.b = str;
        this.d = i;
        this.c = zArr;
        this.h = strArr;
        this.n = str2;
    }
}
