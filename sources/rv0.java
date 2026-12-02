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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rv0(em1 em1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        this.a = (byte) 24;
        this.d = em1Var;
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
                    ow0 ow0Var = botWebViewContainer$BotWebViewProxy.a;
                    if (ow0Var != null) {
                        boolean z3 = ow0.R0;
                        ow0Var.C(botWebViewContainer$BotWebViewProxy, ow0Var.d(), str3, str4);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 1:
                String str5 = (String) obj2;
                String str6 = (String) obj;
                ow0 ow0Var2 = ((BotWebViewContainer$WebViewProxy) obj3).a;
                if (ow0Var2 != null) {
                    boolean z4 = ow0.R0;
                    if (ow0Var2.p0 || ow0Var2.c == null) {
                        return;
                    }
                    if (ow0Var2.H0 != null && !TextUtils.equals(ow0Var2.getOriginHost(), ow0Var2.H0)) {
                        ow0Var2.e("onWebEventReceived ignore " + str5);
                        return;
                    }
                    ow0Var2.e("onWebEventReceived " + str5 + " " + str6);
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
                                kw0 kw0Var = ow0Var2.a;
                                if (kw0Var != null) {
                                    if (equals) {
                                        kw0Var.s = true;
                                        kw0Var.x = argb;
                                    } else {
                                        kw0Var.w = true;
                                        kw0Var.y = argb;
                                    }
                                    int i2 = kw0.W;
                                    kw0Var.e();
                                }
                                ow0Var2.c.o(argb, equals);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        case 2:
                            ow0Var2.e("oauth_request " + str6);
                            if (ow0Var2.a != null) {
                                String originHost = ow0Var2.getOriginHost();
                                if (TextUtils.isEmpty(originHost)) {
                                    return;
                                }
                                try {
                                    String optString = new JSONObject(str6).optString("url");
                                    ow0Var2.v("oauth_supported", ow0.x(1, "version"));
                                    if (TextUtils.isEmpty(optString)) {
                                        return;
                                    }
                                    TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                                    tL_messages_requestUrlAuth.url = optString;
                                    int i3 = tL_messages_requestUrlAuth.flags;
                                    tL_messages_requestUrlAuth.in_app_origin = originHost;
                                    tL_messages_requestUrlAuth.flags = i3 | 12;
                                    ConnectionsManager.getInstance(ow0Var2.N).sendRequest(tL_messages_requestUrlAuth, new yu0((Object) ow0Var2, (Object) tL_messages_requestUrlAuth, (Object) optString, (Object) originHost, (byte) 1), 2);
                                    return;
                                } catch (Exception e2) {
                                    ve4.g(e2, true);
                                    return;
                                }
                            }
                            return;
                        case 3:
                            ow0Var2.e("siteName " + str6);
                            kw0 kw0Var2 = ow0Var2.a;
                            if (kw0Var2 != null) {
                                kw0Var2.r = str6;
                                kw0Var2.e();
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
                            if (ow0Var2.getParent() instanceof q32) {
                                q32 q32Var = (q32) ow0Var2.getParent();
                                q32Var.P = z;
                                q32Var.Q = z2;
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
                ux0 ux0Var = ((px0) obj3).d;
                if (!z5) {
                    new b41(ux0Var.r0, ux0Var.G).Z(tL_error).k(true);
                    return;
                }
                mx0 mx0Var = ux0Var.E;
                mx0Var.getClass();
                mx0Var.v("emoji_status_access_requested", ow0.x("cancelled", "status"));
                return;
            case 3:
                ((e) obj2).presentFragment((bw1) obj);
                ((wy0) obj3).c = false;
                return;
            case 4:
                wy0 wy0Var = (wy0) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                vy0 vy0Var = (vy0) obj;
                while (i < arrayList.size()) {
                    if (((ty0) arrayList.get(i)).a == vy0Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                wy0Var.invalidate();
                return;
            case 5:
                v01 v01Var = (v01) obj3;
                l01 l01Var = (l01) obj2;
                t01 t01Var = (t01) obj;
                if (v01Var.d.get(Long.valueOf(l01Var.a)) == l01Var && l01Var.k.get(t01Var.a) == t01Var && t01Var.i == null && v01Var.c == 2) {
                    v01Var.r(l01Var, t01Var);
                    return;
                }
                return;
            case 6:
                e51 e51Var = (e51) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj;
                if (tL_error2 != null) {
                    e51Var.f.b(false);
                    b41.e0(tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_boolFalse) {
                    e51Var.f.b(false);
                    utb.x(null, 2131743520, b41.b0(e51Var), null);
                    return;
                } else {
                    if (e51Var.F != null) {
                        e51Var.getMessagesController().e3(e51Var.getUserConfig().f(), 0, true, null);
                    }
                    e51Var.finishFragment();
                    return;
                }
            case 7:
                p51 p51Var = (p51) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                ArrayList arrayList2 = p51Var.b;
                if (!(((TLObject) obj2) instanceof TLRPC.TL_boolTrue)) {
                    ve4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(tL_businessChatLink)) {
                    arrayList2.remove(tL_businessChatLink);
                    es7.f(p51Var.a).k(es7.J1, new Object[0]);
                }
                p51Var.f();
                return;
            case 8:
                p51 p51Var2 = (p51) obj3;
                TL_account.deleteBusinessChatLink deletebusinesschatlink = new TL_account.deleteBusinessChatLink();
                deletebusinesschatlink.slug = (String) obj2;
                ConnectionsManager.getInstance(p51Var2.a).sendRequest(deletebusinesschatlink, new xl(p51Var2, (TL_account.TL_businessChatLink) obj, b2));
                return;
            case 9:
                x71 x71Var = (x71) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                pd pdVar = (pd) obj;
                while (i < arrayList3.size()) {
                    ((a81) arrayList3.get(i)).a.delete();
                    i++;
                }
                ol.d3(new x31(x71Var, pdVar, b3));
                return;
            case 10:
                z71 z71Var = (z71) obj3;
                Pair pair = (Pair) obj2;
                qic qicVar = (qic) obj;
                HashMap hashMap = z71Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    z71Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = z71Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(qicVar);
                return;
            case 11:
                u81 u81Var = (u81) obj3;
                a81 a81Var = (a81) obj2;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj;
                String str7 = "";
                try {
                    try {
                        MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                        try {
                            try {
                                mediaMetadataRetriever2.setDataSource(u81Var.getContext(), Uri.fromFile(a81Var.a));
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
                                    ve4.g(e, true);
                                    if (mediaMetadataRetriever != null) {
                                        try {
                                            mediaMetadataRetriever.release();
                                        } catch (Throwable unused5) {
                                        }
                                    }
                                    str2 = str;
                                    ol.d3(new pe7((Object) u81Var, (Object) a81Var, (Object) tL_documentAttributeAudio, (Object) str2, (Object) str7, (byte) 11));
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
                ol.d3(new pe7((Object) u81Var, (Object) a81Var, (Object) tL_documentAttributeAudio, (Object) str2, (Object) str7, (byte) 11));
                return;
            case 12:
                ((e91) obj3).b.y.finishFragment();
                ((bw1) obj2).l8(((h91) obj).h);
                return;
            case 13:
                ((ia1) obj3).g0((TLObject) obj, (TLRPC.TL_error) obj2);
                return;
            case 14:
                ol.g(((String[]) obj3)[0]);
                new b41(((ky0) obj2).E, (stb) obj).i(pf6.M0(2131748664, null)).j();
                return;
            case 15:
                ((wf1) obj3).i0((pd) obj2, (TLRPC.User) obj);
                return;
            case 16:
                ((xg1) obj3).U0((TLObject) obj, (TLRPC.TL_error) obj2);
                return;
            case 17:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj2;
                ol.g(connectedbotstarref.url);
                b41.b0((oh1) obj3).I(R.raw.copy, pf6.M0(2131754318, null), ol.T2(pf6.a0(null, null, 2131754319, cc.J0(connectedbotstarref.commission_permille), mhc.r((TLRPC.User) obj)))).j();
                return;
            case 18:
                ((oh1) obj3).F0((TLObject) obj2, (pd) obj);
                return;
            case 19:
                TLObject tLObject2 = (TLObject) obj2;
                wtb wtbVar = (wtb) obj;
                HashMap hashMap3 = ((vi1) obj3).x;
                if (!(tLObject2 instanceof TLRPC.TL_wallPaper)) {
                    wtbVar.f = true;
                    return;
                }
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject2;
                String s = qe4.s(null, wallPaper.document);
                if (hashMap3.containsKey(s)) {
                    return;
                }
                hashMap3.put(s, wtbVar);
                qe4.H(wtbVar.F).Z(wallPaper.document, wallPaper, 1, 1);
                return;
            case 20:
                hj1 hj1Var = (hj1) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (((TLRPC.TL_error) obj2) == null) {
                    hj1Var.e0 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvites) tLObject3).invites.get(0);
                }
                hj1Var.d0 = false;
                g96 g96Var = hj1Var.R;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = hj1Var.e0;
                g96Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
                return;
            case 21:
                ((p7b) obj3).showDialog(jk1.J((stb) obj, (Activity) obj2, false));
                return;
            case 22:
                jk1 jk1Var = (jk1) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                Activity activity = (Activity) obj;
                if (tLObject4 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    k11.u(activity, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject4).url);
                }
                ol.e3(new oj1(jk1Var, b3), 1000L);
                return;
            case 23:
                em1 em1Var = (em1) obj3;
                ywc.L0(em1Var.getContext(), em1Var.I, (TL_wallet.walletTransaction) obj2, null, null, null, (xl1) obj, em1Var.h1);
                return;
            case 24:
                em1 em1Var2 = (em1) obj3;
                em1Var2.g1.f0(em1Var2, (TLRPC.TL_premiumGiftOption) obj, (String) obj2);
                return;
            case 25:
                ((bw1) obj3).R9((TLRPC.User) obj2, (TLRPC.EmojiStatus) obj);
                return;
            case 26:
                t87 t87Var = (t87) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj;
                t02 t02Var = ((bw1) obj3).c4;
                if (t02Var != null) {
                    if (characterStyle instanceof jec) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof gr4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    t02Var.b(t87Var, url);
                    return;
                }
                return;
            case 27:
                ol.d3(new kk1((fv0) obj, ((bw1) obj3).getMessagesStorage().i0(((TLRPC.TL_contact) obj2).user_id), b2));
                return;
            case 28:
                bw1 bw1Var = (bw1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                qj.Q(bw1Var.getParentActivity(), suggestedPost != null ? suggestedPost.schedule_date : 0L, new pe((Object) bw1Var, (Object) suggestedPost, obj, (byte) 13), bw1Var.getResourceProvider(), 0).W0();
                return;
            default:
                ((bw1) obj3).q8((vj) obj2, (Runnable) obj);
                return;
        }
    }

    public /* synthetic */ rv0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
