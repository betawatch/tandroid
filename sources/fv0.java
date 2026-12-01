// default package

import android.app.Activity;
import android.graphics.Color;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fv0(rl1 rl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        this.a = (byte) 24;
        this.d = rl1Var;
        this.c = tL_premiumGiftOption;
        this.b = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x03d2, code lost:
    
        if (r9.equals("allowScroll") == false) goto L182;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        String str;
        String str2;
        byte b = this.a;
        byte b2 = 8;
        byte b3 = 4;
        MediaMetadataRetriever mediaMetadataRetriever = null;
        r5 = null;
        String url = null;
        mediaMetadataRetriever = null;
        boolean z2 = true;
        int i = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                try {
                    cw0 cw0Var = botWebViewContainer$BotWebViewProxy.a;
                    if (cw0Var != null) {
                        boolean z3 = cw0.R0;
                        cw0Var.C(botWebViewContainer$BotWebViewProxy, cw0Var.d(), str3, str4);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 1:
                String str5 = (String) obj2;
                String str6 = (String) obj;
                cw0 cw0Var2 = ((BotWebViewContainer$WebViewProxy) obj3).a;
                if (cw0Var2 != null) {
                    boolean z4 = cw0.R0;
                    if (cw0Var2.p0 || cw0Var2.c == null) {
                        return;
                    }
                    if (cw0Var2.H0 != null && !TextUtils.equals(cw0Var2.getOriginHost(), cw0Var2.H0)) {
                        cw0Var2.e("onWebEventReceived ignore " + str5);
                        return;
                    }
                    cw0Var2.e("onWebEventReceived " + str5 + " " + str6);
                    str5.getClass();
                    switch (str5.hashCode()) {
                        case -1695046810:
                            if (str5.equals("actionBarColor")) {
                                b3 = 0;
                                break;
                            }
                            b3 = -1;
                            break;
                        case -462720700:
                            if (str5.equals("navigationBarColor")) {
                                b3 = 1;
                                break;
                            }
                            b3 = -1;
                            break;
                        case 479731943:
                            if (str5.equals("oauth_request")) {
                                b3 = 2;
                                break;
                            }
                            b3 = -1;
                            break;
                        case 675009138:
                            if (str5.equals("siteName")) {
                                b3 = 3;
                                break;
                            }
                            b3 = -1;
                            break;
                        case 997530486:
                            break;
                        default:
                            b3 = -1;
                            break;
                    }
                    switch (b3) {
                        case 0:
                        case 1:
                            try {
                                JSONArray jSONArray = new JSONArray(str6);
                                boolean equals = TextUtils.equals(str5, "actionBarColor");
                                int argb = Color.argb((int) Math.round(jSONArray.optDouble(3, 1.0d) * 255.0d), (int) Math.round(jSONArray.optDouble(0)), (int) Math.round(jSONArray.optDouble(1)), (int) Math.round(jSONArray.optDouble(2)));
                                yv0 yv0Var = cw0Var2.a;
                                if (yv0Var != null) {
                                    if (equals) {
                                        yv0Var.s = true;
                                        yv0Var.x = argb;
                                    } else {
                                        yv0Var.w = true;
                                        yv0Var.y = argb;
                                    }
                                    int i2 = yv0.W;
                                    yv0Var.e();
                                }
                                cw0Var2.c.o(argb, equals);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        case 2:
                            cw0Var2.e("oauth_request " + str6);
                            if (cw0Var2.a != null) {
                                String originHost = cw0Var2.getOriginHost();
                                if (TextUtils.isEmpty(originHost)) {
                                    return;
                                }
                                try {
                                    String optString = new JSONObject(str6).optString("url");
                                    cw0Var2.v("oauth_supported", cw0.x(1, "version"));
                                    if (TextUtils.isEmpty(optString)) {
                                        return;
                                    }
                                    TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                                    tL_messages_requestUrlAuth.url = optString;
                                    int i3 = tL_messages_requestUrlAuth.flags;
                                    tL_messages_requestUrlAuth.in_app_origin = originHost;
                                    tL_messages_requestUrlAuth.flags = i3 | 12;
                                    ConnectionsManager.getInstance(cw0Var2.N).sendRequest(tL_messages_requestUrlAuth, new mu0((Object) cw0Var2, (Object) tL_messages_requestUrlAuth, (Object) optString, (Object) originHost, (byte) 1), 2);
                                    return;
                                } catch (Exception e2) {
                                    ae4.g(e2, true);
                                    return;
                                }
                            }
                            return;
                        case 3:
                            cw0Var2.e("siteName " + str6);
                            yv0 yv0Var2 = cw0Var2.a;
                            if (yv0Var2 != null) {
                                yv0Var2.r = str6;
                                yv0Var2.e();
                                return;
                            }
                            return;
                        case 4:
                            try {
                                JSONArray jSONArray2 = new JSONArray(str6);
                                z = jSONArray2.optBoolean(0, true);
                                try {
                                    z2 = jSONArray2.optBoolean(1, true);
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                                z = true;
                            }
                            if (cw0Var2.getParent() instanceof d32) {
                                d32 d32Var = (d32) cw0Var2.getParent();
                                d32Var.P = z;
                                d32Var.Q = z2;
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
                return;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                boolean z5 = ((TLObject) obj2) instanceof TLRPC.TL_boolTrue;
                ix0 ix0Var = ((dx0) obj3).d;
                if (!z5) {
                    new p31(ix0Var.r0, ix0Var.G).Z(tL_error).k(true);
                    return;
                }
                ax0 ax0Var = ix0Var.E;
                ax0Var.getClass();
                ax0Var.v("emoji_status_access_requested", cw0.x("cancelled", "status"));
                return;
            case 3:
                ((e) obj2).presentFragment((ov1) obj);
                ((ky0) obj3).c = false;
                return;
            case 4:
                ky0 ky0Var = (ky0) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                jy0 jy0Var = (jy0) obj;
                while (i < arrayList.size()) {
                    if (((hy0) arrayList.get(i)).a == jy0Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                ky0Var.invalidate();
                return;
            case 5:
                j01 j01Var = (j01) obj3;
                zz0 zz0Var = (zz0) obj2;
                h01 h01Var = (h01) obj;
                if (j01Var.d.get(Long.valueOf(zz0Var.a)) == zz0Var && zz0Var.k.get(h01Var.a) == h01Var && h01Var.i == null && j01Var.c == 2) {
                    j01Var.r(zz0Var, h01Var);
                    return;
                }
                return;
            case 6:
                s41 s41Var = (s41) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj;
                if (tL_error2 != null) {
                    s41Var.f.b(false);
                    p31.e0(tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_boolFalse) {
                    s41Var.f.b(false);
                    nsb.y(null, 2131743526, p31.b0(s41Var), null);
                    return;
                } else {
                    if (s41Var.F != null) {
                        s41Var.getMessagesController().f3(s41Var.getUserConfig().f(), 0, true, null);
                    }
                    s41Var.finishFragment();
                    return;
                }
            case 7:
                d51 d51Var = (d51) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                ArrayList arrayList2 = d51Var.b;
                if (!(((TLObject) obj2) instanceof TLRPC.TL_boolTrue)) {
                    ae4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(tL_businessChatLink)) {
                    arrayList2.remove(tL_businessChatLink);
                    nr7.f(d51Var.a).k(nr7.J1, new Object[0]);
                }
                d51Var.f();
                return;
            case 8:
                d51 d51Var2 = (d51) obj3;
                TL_account.deleteBusinessChatLink deletebusinesschatlink = new TL_account.deleteBusinessChatLink();
                deletebusinesschatlink.slug = (String) obj2;
                ConnectionsManager.getInstance(d51Var2.a).sendRequest(deletebusinesschatlink, new pl(d51Var2, (TL_account.TL_businessChatLink) obj, b2));
                return;
            case 9:
                l71 l71Var = (l71) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                hd hdVar = (hd) obj;
                while (i < arrayList3.size()) {
                    ((o71) arrayList3.get(i)).a.delete();
                    i++;
                }
                gl.d3(new l31(l71Var, hdVar, b3));
                return;
            case 10:
                n71 n71Var = (n71) obj3;
                Pair pair = (Pair) obj2;
                shc shcVar = (shc) obj;
                HashMap hashMap = n71Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    n71Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = n71Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(shcVar);
                return;
            case 11:
                i81 i81Var = (i81) obj3;
                o71 o71Var = (o71) obj2;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj;
                String str7 = "";
                try {
                    try {
                        MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                        try {
                            try {
                                mediaMetadataRetriever2.setDataSource(i81Var.getContext(), Uri.fromFile(o71Var.a));
                                str2 = mediaMetadataRetriever2.extractMetadata(7);
                                try {
                                    str7 = mediaMetadataRetriever2.extractMetadata(2);
                                    try {
                                        mediaMetadataRetriever2.release();
                                    } catch (Throwable unused4) {
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    str = str2;
                                    mediaMetadataRetriever = mediaMetadataRetriever2;
                                    ae4.g(e, true);
                                    if (mediaMetadataRetriever != null) {
                                        try {
                                            mediaMetadataRetriever.release();
                                        } catch (Throwable unused5) {
                                        }
                                    }
                                    str2 = str;
                                    gl.d3(new wd7((Object) i81Var, (Object) o71Var, (Object) tL_documentAttributeAudio, (Object) str2, (Object) str7, (byte) 11));
                                    return;
                                }
                            } catch (Throwable th) {
                                th = th;
                                mediaMetadataRetriever = mediaMetadataRetriever2;
                                if (mediaMetadataRetriever != null) {
                                    try {
                                        mediaMetadataRetriever.release();
                                    } catch (Throwable unused6) {
                                    }
                                }
                                throw th;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            str = "";
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e5) {
                    e = e5;
                    str = "";
                }
                gl.d3(new wd7((Object) i81Var, (Object) o71Var, (Object) tL_documentAttributeAudio, (Object) str2, (Object) str7, (byte) 11));
                return;
            case 12:
                ((s81) obj3).b.y.finishFragment();
                ((ov1) obj2).k8(((v81) obj).h);
                return;
            case 13:
                ((w91) obj3).f0((TLObject) obj, (TLRPC.TL_error) obj2);
                return;
            case 14:
                gl.g(((String[]) obj3)[0]);
                new p31(((yx0) obj2).E, (ysb) obj).i(ve6.M0(2131748667, null)).j();
                return;
            case 15:
                ((jf1) obj3).h0((hd) obj2, (TLRPC.User) obj);
                return;
            case 16:
                ((kg1) obj3).T0((TLObject) obj, (TLRPC.TL_error) obj2);
                return;
            case 17:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj2;
                gl.g(connectedbotstarref.url);
                p31.b0((bh1) obj3).I(R.raw.copy, ve6.M0(2131754318, null), gl.T2(ve6.a0(null, null, 2131754319, bc.I0(connectedbotstarref.commission_permille), ogc.r((TLRPC.User) obj)))).j();
                return;
            case 18:
                ((bh1) obj3).E0((TLObject) obj2, (hd) obj);
                return;
            case 19:
                TLObject tLObject2 = (TLObject) obj2;
                btb btbVar = (btb) obj;
                HashMap hashMap3 = ((ii1) obj3).x;
                if (!(tLObject2 instanceof TLRPC.TL_wallPaper)) {
                    btbVar.f = true;
                    return;
                }
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject2;
                String s = vd4.s(null, wallPaper.document);
                if (hashMap3.containsKey(s)) {
                    return;
                }
                hashMap3.put(s, btbVar);
                vd4.H(btbVar.F).Z(wallPaper.document, wallPaper, 1, 1);
                return;
            case 20:
                ui1 ui1Var = (ui1) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (((TLRPC.TL_error) obj2) == null) {
                    ui1Var.e0 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvites) tLObject3).invites.get(0);
                }
                ui1Var.d0 = false;
                m86 m86Var = ui1Var.R;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = ui1Var.e0;
                m86Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
                return;
            case 21:
                ((v6b) obj3).showDialog(wj1.J((ysb) obj, (Activity) obj2, false));
                return;
            case 22:
                wj1 wj1Var = (wj1) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                Activity activity = (Activity) obj;
                if (tLObject4 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    y01.u(activity, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject4).url);
                }
                gl.e3(new bj1(wj1Var, b3), 1000L);
                return;
            case 23:
                rl1 rl1Var = (rl1) obj3;
                cwc.K0(rl1Var.getContext(), rl1Var.I, (TL_wallet.walletTransaction) obj2, null, null, null, (kl1) obj, rl1Var.h1);
                return;
            case 24:
                rl1 rl1Var2 = (rl1) obj3;
                rl1Var2.g1.g0(rl1Var2, (TLRPC.TL_premiumGiftOption) obj, (String) obj2);
                return;
            case 25:
                ((ov1) obj3).Q9((TLRPC.User) obj2, (TLRPC.EmojiStatus) obj);
                return;
            case 26:
                a87 a87Var = (a87) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj;
                g02 g02Var = ((ov1) obj3).c4;
                if (g02Var != null) {
                    if (characterStyle instanceof mdc) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof nq4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    g02Var.b(a87Var, url);
                    return;
                }
                return;
            case 27:
                gl.d3(new xj1((tu0) obj, ((ov1) obj3).getMessagesStorage().i0(((TLRPC.TL_contact) obj2).user_id), b2));
                return;
            case 28:
                ov1 ov1Var = (ov1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                ij.Q(ov1Var.getParentActivity(), suggestedPost != null ? suggestedPost.schedule_date : 0L, new he((Object) ov1Var, (Object) suggestedPost, obj, (byte) 13), ov1Var.getResourceProvider(), 0).W0();
                return;
            default:
                ((ov1) obj3).p8((nj) obj2, (Runnable) obj);
                return;
        }
    }

    public /* synthetic */ fv0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
