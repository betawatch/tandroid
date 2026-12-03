// default package

import android.app.Activity;
import android.content.Context;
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
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sv0(fm1 fm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        this.a = (byte) 24;
        this.d = fm1Var;
        this.c = tL_premiumGiftOption;
        this.b = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x03da, code lost:
    
        if (r10.equals("allowScroll") == false) goto L181;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.media.MediaMetadataRetriever] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        String str;
        MediaMetadataRetriever mediaMetadataRetriever;
        String str2;
        Context context;
        byte b = this.a;
        Object obj = 7;
        char c = 7;
        byte b2 = 12;
        byte b3 = 4;
        ?? r6 = 0;
        r6 = null;
        String url = null;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        boolean z2 = true;
        int i = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) obj4;
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                try {
                    pw0 pw0Var = botWebViewContainer$BotWebViewProxy.a;
                    if (pw0Var != null) {
                        boolean z3 = pw0.R0;
                        pw0Var.C(botWebViewContainer$BotWebViewProxy, pw0Var.d(), str3, str4);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 1:
                String str5 = (String) obj3;
                String str6 = (String) obj2;
                pw0 pw0Var2 = ((BotWebViewContainer$WebViewProxy) obj4).a;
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
                                    ve4.g(e2, true);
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
                            if (pw0Var2.getParent() instanceof r32) {
                                r32 r32Var = (r32) pw0Var2.getParent();
                                r32Var.P = z;
                                r32Var.Q = z2;
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
                return;
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z5 = ((TLObject) obj3) instanceof TLRPC.TL_boolTrue;
                vx0 vx0Var = ((qx0) obj4).d;
                if (!z5) {
                    new c41(vx0Var.r0, vx0Var.G).Z(tL_error).k(true);
                    return;
                }
                nx0 nx0Var = vx0Var.E;
                nx0Var.getClass();
                nx0Var.v("emoji_status_access_requested", pw0.x("cancelled", "status"));
                return;
            case 3:
                ((e) obj3).presentFragment((cw1) obj2);
                ((xy0) obj4).c = false;
                return;
            case 4:
                xy0 xy0Var = (xy0) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                wy0 wy0Var = (wy0) obj2;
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
                w01 w01Var = (w01) obj4;
                m01 m01Var = (m01) obj3;
                u01 u01Var = (u01) obj2;
                if (w01Var.d.get(Long.valueOf(m01Var.a)) == m01Var && m01Var.k.get(u01Var.a) == u01Var && u01Var.i == null && w01Var.c == 2) {
                    w01Var.r(m01Var, u01Var);
                    return;
                }
                return;
            case 6:
                f51 f51Var = (f51) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                TLObject tLObject = (TLObject) obj2;
                if (tL_error2 != null) {
                    f51Var.f.b(false);
                    c41.e0(tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_boolFalse) {
                    f51Var.f.b(false);
                    zzb.x(null, 2131743518, c41.b0(f51Var), null);
                    return;
                } else {
                    if (f51Var.F != null) {
                        f51Var.getMessagesController().f3(f51Var.getUserConfig().f(), 0, true, null);
                    }
                    f51Var.finishFragment();
                    return;
                }
            case 7:
                q51 q51Var = (q51) obj4;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj2;
                ArrayList arrayList2 = q51Var.b;
                if (!(((TLObject) obj3) instanceof TLRPC.TL_boolTrue)) {
                    ve4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(tL_businessChatLink)) {
                    arrayList2.remove(tL_businessChatLink);
                    es7.f(q51Var.a).k(es7.J1, new Object[0]);
                }
                q51Var.f();
                return;
            case 8:
                q51 q51Var2 = (q51) obj4;
                TL_account.deleteBusinessChatLink deletebusinesschatlink = new TL_account.deleteBusinessChatLink();
                deletebusinesschatlink.slug = (String) obj3;
                ConnectionsManager.getInstance(q51Var2.a).sendRequest(deletebusinesschatlink, new yl(q51Var2, (TL_account.TL_businessChatLink) obj2, (byte) 8));
                return;
            case 9:
                y71 y71Var = (y71) obj4;
                ArrayList arrayList3 = (ArrayList) obj3;
                qd qdVar = (qd) obj2;
                while (i < arrayList3.size()) {
                    ((b81) arrayList3.get(i)).a.delete();
                    i++;
                }
                pl.e3(new y31(y71Var, qdVar, b3));
                return;
            case 10:
                a81 a81Var = (a81) obj4;
                Pair pair = (Pair) obj3;
                qic qicVar = (qic) obj2;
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
                arrayList4.add(qicVar);
                return;
            case 11:
                v81 v81Var = (v81) obj4;
                b81 b81Var = (b81) obj3;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj2;
                String str7 = "";
                try {
                    try {
                        try {
                            mediaMetadataRetriever = new MediaMetadataRetriever();
                            try {
                                try {
                                    Uri fromFile = Uri.fromFile(b81Var.a);
                                    context = v81Var.getContext();
                                    mediaMetadataRetriever.setDataSource(context, fromFile);
                                    str2 = mediaMetadataRetriever.extractMetadata(7);
                                } catch (Throwable th) {
                                    th = th;
                                    r6 = mediaMetadataRetriever;
                                    if (r6 != 0) {
                                        try {
                                            r6.release();
                                        } catch (Throwable unused4) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                str2 = "";
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        str = "";
                    }
                } catch (Throwable unused5) {
                }
                try {
                    str7 = mediaMetadataRetriever.extractMetadata(2);
                    mediaMetadataRetriever.release();
                    obj = str2;
                    r6 = context;
                } catch (Exception e5) {
                    e = e5;
                    mediaMetadataRetriever2 = mediaMetadataRetriever;
                    str = str2;
                    ve4.g(e, true);
                    obj = str;
                    r6 = mediaMetadataRetriever2;
                    if (mediaMetadataRetriever2 != null) {
                        mediaMetadataRetriever2.release();
                        obj = str;
                        r6 = mediaMetadataRetriever2;
                    }
                    pl.e3(new pe7((Object) v81Var, (Object) b81Var, (Object) tL_documentAttributeAudio, obj, (Object) str7, (byte) 11));
                    return;
                }
                pl.e3(new pe7((Object) v81Var, (Object) b81Var, (Object) tL_documentAttributeAudio, obj, (Object) str7, (byte) 11));
                return;
            case 12:
                ((f91) obj4).b.y.finishFragment();
                ((cw1) obj3).l8(((i91) obj2).h);
                return;
            case 13:
                ((ja1) obj4).g0((TLObject) obj2, (TLRPC.TL_error) obj3);
                return;
            case 14:
                pl.g(((String[]) obj4)[0]);
                new c41(((ly0) obj3).E, (stb) obj2).i(qf6.M0(2131748664, null)).j();
                return;
            case 15:
                ((xf1) obj4).i0((qd) obj3, (TLRPC.User) obj2);
                return;
            case 16:
                ((yg1) obj4).U0((TLObject) obj2, (TLRPC.TL_error) obj3);
                return;
            case 17:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj3;
                pl.g(connectedbotstarref.url);
                c41.b0((ph1) obj4).I(R.raw.copy, qf6.M0(2131754318, null), pl.U2(qf6.a0(null, null, 2131754319, cc.J0(connectedbotstarref.commission_permille), mhc.r((TLRPC.User) obj2)))).j();
                return;
            case 18:
                ((ph1) obj4).F0((TLObject) obj3, (qd) obj2);
                return;
            case 19:
                TLObject tLObject2 = (TLObject) obj3;
                vtb vtbVar = (vtb) obj2;
                HashMap hashMap3 = ((wi1) obj4).x;
                if (!(tLObject2 instanceof TLRPC.TL_wallPaper)) {
                    vtbVar.f = true;
                    return;
                }
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject2;
                String s = qe4.s(null, wallPaper.document);
                if (hashMap3.containsKey(s)) {
                    return;
                }
                hashMap3.put(s, vtbVar);
                qe4.H(vtbVar.F).Z(wallPaper.document, wallPaper, 1, 1);
                return;
            case 20:
                ij1 ij1Var = (ij1) obj4;
                TLObject tLObject3 = (TLObject) obj2;
                if (((TLRPC.TL_error) obj3) == null) {
                    ij1Var.e0 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvites) tLObject3).invites.get(0);
                }
                ij1Var.d0 = false;
                h96 h96Var = ij1Var.R;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = ij1Var.e0;
                h96Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
                return;
            case 21:
                ((p7b) obj4).showDialog(kk1.J((stb) obj2, (Activity) obj3, false));
                return;
            case 22:
                kk1 kk1Var = (kk1) obj4;
                TLObject tLObject4 = (TLObject) obj3;
                Activity activity = (Activity) obj2;
                if (tLObject4 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    l11.u(activity, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject4).url);
                }
                pl.f3(new pj1(kk1Var, b3), 1000L);
                return;
            case 23:
                fm1 fm1Var = (fm1) obj4;
                ywc.L0(fm1Var.getContext(), fm1Var.I, (TL_wallet.walletTransaction) obj3, null, null, null, (yl1) obj2, fm1Var.h1);
                return;
            case 24:
                fm1 fm1Var2 = (fm1) obj4;
                fm1Var2.g1.f0(fm1Var2, (TLRPC.TL_premiumGiftOption) obj2, (String) obj3);
                return;
            case 25:
                ((cw1) obj4).R9((TLRPC.User) obj3, (TLRPC.EmojiStatus) obj2);
                return;
            case 26:
                u87 u87Var = (u87) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                u02 u02Var = ((cw1) obj4).c4;
                if (u02Var != null) {
                    if (characterStyle instanceof jec) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof hr4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    u02Var.b(u87Var, url);
                    return;
                }
                return;
            case 27:
                pl.e3(new lk1((gv0) obj2, ((cw1) obj4).getMessagesStorage().i0(((TLRPC.TL_contact) obj3).user_id), c));
                return;
            case 28:
                cw1 cw1Var = (cw1) obj4;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj3;
                rj.Q(cw1Var.getParentActivity(), suggestedPost != null ? suggestedPost.schedule_date : 0L, new qe(cw1Var, suggestedPost, (u87) obj2, b2), cw1Var.getResourceProvider(), 0).W0();
                return;
            default:
                ((wz9) obj3).dismiss();
                ((cw1) obj4).presentFragment(ProfileActivity.Q2(((TLRPC.User) obj2).id));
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
