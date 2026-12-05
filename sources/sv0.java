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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sv0(em1 em1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        this.a = (byte) 24;
        this.d = em1Var;
        this.c = tL_premiumGiftOption;
        this.b = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x03d3, code lost:
    
        if (r8.equals("allowScroll") == false) goto L183;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        String str;
        String str2;
        MediaMetadataRetriever mediaMetadataRetriever;
        String extractMetadata;
        byte b = this.a;
        byte b2 = 4;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        r4 = null;
        String url = null;
        mediaMetadataRetriever2 = null;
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
                    pw0 pw0Var = botWebViewContainer$BotWebViewProxy.a;
                    if (pw0Var != null) {
                        boolean z3 = pw0.R0;
                        pw0Var.C(botWebViewContainer$BotWebViewProxy, pw0Var.d(), str3, str4);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 1:
                String str5 = (String) obj2;
                String str6 = (String) obj;
                pw0 pw0Var2 = ((BotWebViewContainer$WebViewProxy) obj3).a;
                if (pw0Var2 != null) {
                    boolean z4 = pw0.R0;
                    if (pw0Var2.p0 || pw0Var2.c == null) {
                        return;
                    }
                    if (pw0Var2.H0 != null && !TextUtils.equals(pw0Var2.getOriginHost(), pw0Var2.H0)) {
                        pw0Var2.e("onWebEventReceived ignore " + str5);
                        return;
                    }
                    pw0Var2.e("onWebEventReceived " + str5 + " " + str6);
                    str5.getClass();
                    switch (str5.hashCode()) {
                        case -1695046810:
                            if (str5.equals("actionBarColor")) {
                                b2 = 0;
                                break;
                            }
                            b2 = -1;
                            break;
                        case -462720700:
                            if (str5.equals("navigationBarColor")) {
                                b2 = 1;
                                break;
                            }
                            b2 = -1;
                            break;
                        case 479731943:
                            if (str5.equals("oauth_request")) {
                                b2 = 2;
                                break;
                            }
                            b2 = -1;
                            break;
                        case 675009138:
                            if (str5.equals("siteName")) {
                                b2 = 3;
                                break;
                            }
                            b2 = -1;
                            break;
                        case 997530486:
                            break;
                        default:
                            b2 = -1;
                            break;
                    }
                    switch (b2) {
                        case 0:
                        case 1:
                            try {
                                JSONArray jSONArray = new JSONArray(str6);
                                boolean equals = TextUtils.equals(str5, "actionBarColor");
                                int argb = Color.argb((int) Math.round(jSONArray.optDouble(3, 1.0d) * 255.0d), (int) Math.round(jSONArray.optDouble(0)), (int) Math.round(jSONArray.optDouble(1)), (int) Math.round(jSONArray.optDouble(2)));
                                lw0 lw0Var = pw0Var2.a;
                                if (lw0Var != null) {
                                    if (equals) {
                                        lw0Var.s = true;
                                        lw0Var.x = argb;
                                    } else {
                                        lw0Var.w = true;
                                        lw0Var.y = argb;
                                    }
                                    int i2 = lw0.W;
                                    lw0Var.e();
                                }
                                pw0Var2.c.o(argb, equals);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        case 2:
                            pw0Var2.e("oauth_request " + str6);
                            if (pw0Var2.a != null) {
                                String originHost = pw0Var2.getOriginHost();
                                if (TextUtils.isEmpty(originHost)) {
                                    return;
                                }
                                try {
                                    String optString = new JSONObject(str6).optString("url");
                                    pw0Var2.v("oauth_supported", pw0.x(1, "version"));
                                    if (TextUtils.isEmpty(optString)) {
                                        return;
                                    }
                                    TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                                    tL_messages_requestUrlAuth.url = optString;
                                    int i3 = tL_messages_requestUrlAuth.flags;
                                    tL_messages_requestUrlAuth.in_app_origin = originHost;
                                    tL_messages_requestUrlAuth.flags = i3 | 12;
                                    ConnectionsManager.getInstance(pw0Var2.N).sendRequest(tL_messages_requestUrlAuth, new zu0((Object) pw0Var2, (Object) tL_messages_requestUrlAuth, (Object) optString, (Object) originHost, (byte) 1), 2);
                                    return;
                                } catch (Exception e2) {
                                    ef4.g(e2, true);
                                    return;
                                }
                            }
                            return;
                        case 3:
                            pw0Var2.e("siteName " + str6);
                            lw0 lw0Var2 = pw0Var2.a;
                            if (lw0Var2 != null) {
                                lw0Var2.r = str6;
                                lw0Var2.e();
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
                            if (pw0Var2.getParent() instanceof q32) {
                                q32 q32Var = (q32) pw0Var2.getParent();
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
                vx0 vx0Var = ((qx0) obj3).d;
                if (!z5) {
                    new c41(vx0Var.r0, vx0Var.G).Z(tL_error).k(true);
                    return;
                }
                nx0 nx0Var = vx0Var.E;
                nx0Var.getClass();
                nx0Var.v("emoji_status_access_requested", pw0.x("cancelled", "status"));
                return;
            case 3:
                ((e) obj2).presentFragment((bw1) obj);
                ((xy0) obj3).c = false;
                return;
            case 4:
                xy0 xy0Var = (xy0) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                wy0 wy0Var = (wy0) obj;
                while (i < arrayList.size()) {
                    if (((uy0) arrayList.get(i)).a == wy0Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                xy0Var.invalidate();
                return;
            case 5:
                w01 w01Var = (w01) obj3;
                m01 m01Var = (m01) obj2;
                u01 u01Var = (u01) obj;
                if (w01Var.d.get(Long.valueOf(m01Var.a)) == m01Var && m01Var.k.get(u01Var.a) == u01Var && u01Var.i == null && w01Var.c == 2) {
                    w01Var.r(m01Var, u01Var);
                    return;
                }
                return;
            case 6:
                f51 f51Var = (f51) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj;
                if (tL_error2 != null) {
                    f51Var.f.b(false);
                    c41.e0(tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_boolFalse) {
                    f51Var.f.b(false);
                    wub.y(null, 2131743475, c41.b0(f51Var), null);
                    return;
                } else {
                    if (f51Var.F != null) {
                        f51Var.getMessagesController().f3(f51Var.getUserConfig().f(), 0, true, null);
                    }
                    f51Var.finishFragment();
                    return;
                }
            case 7:
                q51 q51Var = (q51) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                ArrayList arrayList2 = q51Var.b;
                if (!(((TLObject) obj2) instanceof TLRPC.TL_boolTrue)) {
                    ef4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(tL_businessChatLink)) {
                    arrayList2.remove(tL_businessChatLink);
                    rt7.f(q51Var.a).k(128, new Object[0]);
                }
                q51Var.f();
                return;
            case 8:
                q51 q51Var2 = (q51) obj3;
                TL_account.deleteBusinessChatLink deletebusinesschatlink = new TL_account.deleteBusinessChatLink();
                deletebusinesschatlink.slug = (String) obj2;
                ConnectionsManager.getInstance(q51Var2.a).sendRequest(deletebusinesschatlink, new yl(q51Var2, (TL_account.TL_businessChatLink) obj, (byte) 8));
                return;
            case 9:
                y71 y71Var = (y71) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                qd qdVar = (qd) obj;
                while (i < arrayList3.size()) {
                    ((b81) arrayList3.get(i)).a.delete();
                    i++;
                }
                pl.e3(new y31(y71Var, qdVar, b2));
                return;
            case 10:
                a81 a81Var = (a81) obj3;
                Pair pair = (Pair) obj2;
                fkc fkcVar = (fkc) obj;
                HashMap hashMap = a81Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    a81Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = a81Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(fkcVar);
                return;
            case 11:
                v81 v81Var = (v81) obj3;
                b81 b81Var = (b81) obj2;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj;
                String str7 = "";
                try {
                    try {
                        mediaMetadataRetriever = new MediaMetadataRetriever();
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        try {
                            mediaMetadataRetriever.setDataSource(v81Var.getContext(), Uri.fromFile(b81Var.a));
                            extractMetadata = mediaMetadataRetriever.extractMetadata(7);
                        } catch (Exception e3) {
                            e = e3;
                            str = "";
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        mediaMetadataRetriever2 = mediaMetadataRetriever;
                        if (mediaMetadataRetriever2 != null) {
                            try {
                                mediaMetadataRetriever2.release();
                            } catch (Throwable unused4) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    str = "";
                }
                try {
                    str7 = mediaMetadataRetriever.extractMetadata(2);
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Throwable unused5) {
                    }
                    str2 = extractMetadata;
                } catch (Exception e5) {
                    e = e5;
                    str = extractMetadata;
                    mediaMetadataRetriever2 = mediaMetadataRetriever;
                    ef4.g(e, true);
                    if (mediaMetadataRetriever2 != null) {
                        try {
                            mediaMetadataRetriever2.release();
                        } catch (Throwable unused6) {
                        }
                    }
                    str2 = str;
                    pl.e3(new ze7((Object) v81Var, (Object) b81Var, (Object) tL_documentAttributeAudio, (Object) str2, (Object) str7, (byte) 11));
                    return;
                }
                pl.e3(new ze7((Object) v81Var, (Object) b81Var, (Object) tL_documentAttributeAudio, (Object) str2, (Object) str7, (byte) 11));
                return;
            case 12:
                ((f91) obj3).b.y.finishFragment();
                ((bw1) obj2).l8(((i91) obj).h);
                return;
            case 13:
                ((ja1) obj3).g0((TLObject) obj, (TLRPC.TL_error) obj2);
                return;
            case 14:
                pl.g(((String[]) obj3)[0]);
                new c41(((ly0) obj2).E, (hvb) obj).i(ag6.M0(2131748664, null)).j();
                return;
            case 15:
                ((wf1) obj3).i0((qd) obj2, (TLRPC.User) obj);
                return;
            case 16:
                ((xg1) obj3).U0((TLObject) obj, (TLRPC.TL_error) obj2);
                return;
            case 17:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj2;
                pl.g(connectedbotstarref.url);
                c41.b0((oh1) obj3).I(R.raw.copy, ag6.M0(2131754318, null), pl.U2(ag6.a0(null, null, 2131754319, cc.J0(connectedbotstarref.commission_permille), bjc.r((TLRPC.User) obj)))).j();
                return;
            case 18:
                ((oh1) obj3).F0((TLObject) obj2, (qd) obj);
                return;
            case 19:
                TLObject tLObject2 = (TLObject) obj2;
                kvb kvbVar = (kvb) obj;
                HashMap hashMap3 = ((vi1) obj3).x;
                if (!(tLObject2 instanceof TLRPC.TL_wallPaper)) {
                    kvbVar.f = true;
                    return;
                }
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject2;
                String s = ze4.s(null, wallPaper.document);
                if (hashMap3.containsKey(s)) {
                    return;
                }
                hashMap3.put(s, kvbVar);
                ze4.H(kvbVar.F).Z(wallPaper.document, wallPaper, 1, 1);
                return;
            case 20:
                hj1 hj1Var = (hj1) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (((TLRPC.TL_error) obj2) == null) {
                    hj1Var.e0 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvites) tLObject3).invites.get(0);
                }
                hj1Var.d0 = false;
                r96 r96Var = hj1Var.R;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = hj1Var.e0;
                r96Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
                return;
            case 21:
                ((c9b) obj3).showDialog(jk1.J((hvb) obj, (Activity) obj2, false));
                return;
            case 22:
                jk1 jk1Var = (jk1) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                Activity activity = (Activity) obj;
                if (tLObject4 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    l11.u(activity, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject4).url);
                }
                pl.f3(new oj1(jk1Var, b2), 1000L);
                return;
            case 23:
                em1 em1Var = (em1) obj3;
                pyc.L0(em1Var.getContext(), em1Var.I, (TL_wallet.walletTransaction) obj2, null, null, null, (xl1) obj, em1Var.h1);
                return;
            case 24:
                em1 em1Var2 = (em1) obj3;
                em1Var2.g1.f0(em1Var2, (TLRPC.TL_premiumGiftOption) obj, (String) obj2);
                return;
            case 25:
                ((bw1) obj3).R9((TLRPC.User) obj2, (TLRPC.EmojiStatus) obj);
                return;
            case 26:
                e97 e97Var = (e97) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj;
                t02 t02Var = ((bw1) obj3).c4;
                if (t02Var != null) {
                    if (characterStyle instanceof yfc) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof pr4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    t02Var.b(e97Var, url);
                    return;
                }
                return;
            case 27:
                pl.e3(new kk1((gv0) obj, ((bw1) obj3).getMessagesStorage().i0(((TLRPC.TL_contact) obj2).user_id), (byte) 6));
                return;
            case 28:
                bw1 bw1Var = (bw1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                rj.Q(bw1Var.getParentActivity(), suggestedPost != null ? suggestedPost.schedule_date : 0L, new qe((Object) bw1Var, (Object) suggestedPost, obj, (byte) 13), bw1Var.getResourceProvider(), 0).W0();
                return;
            default:
                ((bw1) obj3).q8((wj) obj2, (Runnable) obj);
                return;
        }
    }

    public /* synthetic */ sv0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
