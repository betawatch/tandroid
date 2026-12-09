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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cw0(pm1 pm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        this.a = (byte) 24;
        this.d = pm1Var;
        this.c = tL_premiumGiftOption;
        this.b = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x03d1, code lost:
    
        if (r9.equals("allowScroll") == false) goto L180;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        MediaMetadataRetriever mediaMetadataRetriever;
        String str;
        byte b = this.a;
        byte b2 = 4;
        Object obj = 7;
        char c = 7;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        r5 = null;
        String url = null;
        mediaMetadataRetriever2 = null;
        boolean z2 = true;
        int i = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                try {
                    zw0 zw0Var = botWebViewContainer$BotWebViewProxy.a;
                    if (zw0Var != null) {
                        boolean z3 = zw0.R0;
                        zw0Var.C(botWebViewContainer$BotWebViewProxy, zw0Var.d(), str2, str3);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 1:
                String str4 = (String) obj3;
                String str5 = (String) obj2;
                zw0 zw0Var2 = ((BotWebViewContainer$WebViewProxy) obj4).a;
                if (zw0Var2 != null) {
                    boolean z4 = zw0.R0;
                    if (zw0Var2.p0 || zw0Var2.c == null) {
                        return;
                    }
                    if (zw0Var2.H0 != null && !TextUtils.equals(zw0Var2.getOriginHost(), zw0Var2.H0)) {
                        zw0Var2.e("onWebEventReceived ignore " + str4);
                        return;
                    }
                    zw0Var2.e("onWebEventReceived " + str4 + " " + str5);
                    str4.getClass();
                    switch (str4.hashCode()) {
                        case -1695046810:
                            if (str4.equals("actionBarColor")) {
                                b2 = 0;
                                break;
                            }
                            b2 = -1;
                            break;
                        case -462720700:
                            if (str4.equals("navigationBarColor")) {
                                b2 = 1;
                                break;
                            }
                            b2 = -1;
                            break;
                        case 479731943:
                            if (str4.equals("oauth_request")) {
                                b2 = 2;
                                break;
                            }
                            b2 = -1;
                            break;
                        case 675009138:
                            if (str4.equals("siteName")) {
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
                                JSONArray jSONArray = new JSONArray(str5);
                                boolean equals = TextUtils.equals(str4, "actionBarColor");
                                int argb = Color.argb((int) Math.round(jSONArray.optDouble(3, 1.0d) * 255.0d), (int) Math.round(jSONArray.optDouble(0)), (int) Math.round(jSONArray.optDouble(1)), (int) Math.round(jSONArray.optDouble(2)));
                                vw0 vw0Var = zw0Var2.a;
                                if (vw0Var != null) {
                                    if (equals) {
                                        vw0Var.s = true;
                                        vw0Var.x = argb;
                                    } else {
                                        vw0Var.w = true;
                                        vw0Var.y = argb;
                                    }
                                    int i2 = vw0.W;
                                    vw0Var.e();
                                }
                                zw0Var2.c.o(argb, equals);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        case 2:
                            zw0Var2.e("oauth_request " + str5);
                            if (zw0Var2.a != null) {
                                String originHost = zw0Var2.getOriginHost();
                                if (TextUtils.isEmpty(originHost)) {
                                    return;
                                }
                                try {
                                    String optString = new JSONObject(str5).optString("url");
                                    zw0Var2.v("oauth_supported", zw0.x(1, "version"));
                                    if (TextUtils.isEmpty(optString)) {
                                        return;
                                    }
                                    TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                                    tL_messages_requestUrlAuth.url = optString;
                                    int i3 = tL_messages_requestUrlAuth.flags;
                                    tL_messages_requestUrlAuth.in_app_origin = originHost;
                                    tL_messages_requestUrlAuth.flags = i3 | 12;
                                    ConnectionsManager.getInstance(zw0Var2.N).sendRequest(tL_messages_requestUrlAuth, new jv0((Object) zw0Var2, (Object) tL_messages_requestUrlAuth, (Object) optString, (Object) originHost, (byte) 1), 2);
                                    return;
                                } catch (Exception e2) {
                                    mf4.g(e2, true);
                                    return;
                                }
                            }
                            return;
                        case 3:
                            zw0Var2.e("siteName " + str5);
                            vw0 vw0Var2 = zw0Var2.a;
                            if (vw0Var2 != null) {
                                vw0Var2.r = str5;
                                vw0Var2.e();
                                return;
                            }
                            return;
                        case 4:
                            try {
                                JSONArray jSONArray2 = new JSONArray(str5);
                                z = jSONArray2.optBoolean(0, true);
                                try {
                                    z2 = jSONArray2.optBoolean(1, true);
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                                z = true;
                            }
                            if (zw0Var2.getParent() instanceof z32) {
                                z32 z32Var = (z32) zw0Var2.getParent();
                                z32Var.P = z;
                                z32Var.Q = z2;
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
                fy0 fy0Var = ((ay0) obj4).d;
                if (!z5) {
                    new m41(fy0Var.r0, fy0Var.G).Z(tL_error).k(true);
                    return;
                }
                xx0 xx0Var = fy0Var.E;
                xx0Var.getClass();
                xx0Var.v("emoji_status_access_requested", zw0.x("cancelled", "status"));
                return;
            case 3:
                ((e) obj3).presentFragment((kw1) obj2);
                ((hz0) obj4).c = false;
                return;
            case 4:
                hz0 hz0Var = (hz0) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                gz0 gz0Var = (gz0) obj2;
                while (i < arrayList.size()) {
                    if (((ez0) arrayList.get(i)).a == gz0Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                hz0Var.invalidate();
                return;
            case 5:
                g11 g11Var = (g11) obj4;
                w01 w01Var = (w01) obj3;
                e11 e11Var = (e11) obj2;
                if (g11Var.d.get(Long.valueOf(w01Var.a)) == w01Var && w01Var.k.get(e11Var.a) == e11Var && e11Var.i == null && g11Var.c == 2) {
                    g11Var.r(w01Var, e11Var);
                    return;
                }
                return;
            case 6:
                p51 p51Var = (p51) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                TLObject tLObject = (TLObject) obj2;
                if (tL_error2 != null) {
                    p51Var.f.b(false);
                    m41.e0(tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_boolFalse) {
                    p51Var.f.b(false);
                    kwb.x(null, 2131743467, m41.b0(p51Var), null);
                    return;
                } else {
                    if (p51Var.F != null) {
                        p51Var.getMessagesController().f3(p51Var.getUserConfig().f(), 0, true, null);
                    }
                    p51Var.finishFragment();
                    return;
                }
            case 7:
                a61 a61Var = (a61) obj4;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj2;
                ArrayList arrayList2 = a61Var.b;
                if (!(((TLObject) obj3) instanceof TLRPC.TL_boolTrue)) {
                    mf4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(tL_businessChatLink)) {
                    arrayList2.remove(tL_businessChatLink);
                    dv7.f(a61Var.a).k(128, new Object[0]);
                }
                a61Var.f();
                return;
            case 8:
                a61 a61Var2 = (a61) obj4;
                TL_account.deleteBusinessChatLink deletebusinesschatlink = new TL_account.deleteBusinessChatLink();
                deletebusinesschatlink.slug = (String) obj3;
                ConnectionsManager.getInstance(a61Var2.a).sendRequest(deletebusinesschatlink, new km(a61Var2, (TL_account.TL_businessChatLink) obj2, (byte) 8));
                return;
            case 9:
                i81 i81Var = (i81) obj4;
                ArrayList arrayList3 = (ArrayList) obj3;
                de deVar = (de) obj2;
                while (i < arrayList3.size()) {
                    ((l81) arrayList3.get(i)).a.delete();
                    i++;
                }
                bm.f3(new i41(i81Var, deVar, (byte) 5));
                return;
            case 10:
                k81 k81Var = (k81) obj4;
                Pair pair = (Pair) obj3;
                glc glcVar = (glc) obj2;
                HashMap hashMap = k81Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    k81Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = k81Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(glcVar);
                return;
            case 11:
                g91 g91Var = (g91) obj4;
                l81 l81Var = (l81) obj3;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj2;
                String str6 = "";
                try {
                    try {
                        try {
                            mediaMetadataRetriever = new MediaMetadataRetriever();
                        } catch (Exception e3) {
                            e = e3;
                            obj = "";
                        }
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Throwable unused4) {
                }
                try {
                    try {
                        mediaMetadataRetriever.setDataSource(g91Var.getContext(), Uri.fromFile(l81Var.a));
                        str = mediaMetadataRetriever.extractMetadata(7);
                    } catch (Exception e4) {
                        e = e4;
                        str = "";
                    }
                    try {
                        str6 = mediaMetadataRetriever.extractMetadata(2);
                        mediaMetadataRetriever.release();
                        obj = str;
                    } catch (Exception e5) {
                        e = e5;
                        mediaMetadataRetriever2 = mediaMetadataRetriever;
                        obj = str;
                        mf4.g(e, true);
                        if (mediaMetadataRetriever2 != null) {
                            mediaMetadataRetriever2.release();
                            obj = obj;
                        }
                        bm.f3(new ig7((Object) g91Var, (Object) l81Var, (Object) tL_documentAttributeAudio, obj, (Object) str6, (byte) 11));
                        return;
                    }
                    bm.f3(new ig7((Object) g91Var, (Object) l81Var, (Object) tL_documentAttributeAudio, obj, (Object) str6, (byte) 11));
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    mediaMetadataRetriever2 = mediaMetadataRetriever;
                    if (mediaMetadataRetriever2 != null) {
                        try {
                            mediaMetadataRetriever2.release();
                        } catch (Throwable unused5) {
                        }
                    }
                    throw th;
                }
            case 12:
                ((q91) obj4).b.y.finishFragment();
                ((kw1) obj3).l8(((t91) obj2).h);
                return;
            case 13:
                ((ta1) obj4).g0((TLObject) obj2, (TLRPC.TL_error) obj3);
                return;
            case 14:
                bm.g(((String[]) obj4)[0]);
                new m41(((vy0) obj3).E, (iwb) obj2).i(kh6.M0(2131748656, null)).j();
                return;
            case 15:
                ((gg1) obj4).i0((de) obj3, (TLRPC.User) obj2);
                return;
            case 16:
                ((hh1) obj4).U0((TLObject) obj2, (TLRPC.TL_error) obj3);
                return;
            case 17:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj3;
                bm.g(connectedbotstarref.url);
                m41.b0((yh1) obj4).I(R.raw.copy, kh6.M0(2131754318, null), bm.V2(kh6.a0(null, null, 2131754319, fc.J0(connectedbotstarref.commission_permille), bkc.r((TLRPC.User) obj2)))).j();
                return;
            case 18:
                ((yh1) obj4).F0((TLObject) obj3, (de) obj2);
                return;
            case 19:
                TLObject tLObject2 = (TLObject) obj3;
                mwb mwbVar = (mwb) obj2;
                HashMap hashMap3 = ((fj1) obj4).x;
                if (!(tLObject2 instanceof TLRPC.TL_wallPaper)) {
                    mwbVar.f = true;
                    return;
                }
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject2;
                String s = hf4.s(null, wallPaper.document);
                if (hashMap3.containsKey(s)) {
                    return;
                }
                hashMap3.put(s, mwbVar);
                hf4.H(mwbVar.F).Z(wallPaper.document, wallPaper, 1, 1);
                return;
            case 20:
                rj1 rj1Var = (rj1) obj4;
                TLObject tLObject3 = (TLObject) obj2;
                if (((TLRPC.TL_error) obj3) == null) {
                    rj1Var.e0 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvites) tLObject3).invites.get(0);
                }
                rj1Var.d0 = false;
                cb6 cb6Var = rj1Var.R;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = rj1Var.e0;
                cb6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
                return;
            case 21:
                ((hab) obj4).showDialog(vk1.J((iwb) obj2, (Activity) obj3, false));
                return;
            case 22:
                vk1 vk1Var = (vk1) obj4;
                TLObject tLObject4 = (TLObject) obj3;
                Activity activity = (Activity) obj2;
                if (tLObject4 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    v11.u(activity, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject4).url);
                }
                bm.g3(new zj1(vk1Var, b2), 1000L);
                return;
            case 23:
                pm1 pm1Var = (pm1) obj4;
                ozc.L0(pm1Var.getContext(), pm1Var.H, (TL_wallet.walletTransaction) obj3, null, null, null, (im1) obj2, pm1Var.g1);
                return;
            case 24:
                pm1 pm1Var2 = (pm1) obj4;
                pm1Var2.f1.a0(pm1Var2, (TLRPC.TL_premiumGiftOption) obj2, (String) obj3);
                return;
            case 25:
                ((kw1) obj4).R9((TLRPC.User) obj3, (TLRPC.EmojiStatus) obj2);
                return;
            case 26:
                pa7 pa7Var = (pa7) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                c12 c12Var = ((kw1) obj4).c4;
                if (c12Var != null) {
                    if (characterStyle instanceof zgc) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof xr4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    c12Var.b(pa7Var, url);
                    return;
                }
                return;
            case 27:
                bm.f3(new hk1((qv0) obj2, ((kw1) obj4).getMessagesStorage().i0(((TLRPC.TL_contact) obj3).user_id), c));
                return;
            case 28:
                kw1 kw1Var = (kw1) obj4;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj3;
                dk.Q(kw1Var.getParentActivity(), suggestedPost != null ? suggestedPost.schedule_date : 0L, new cf((Object) kw1Var, (Object) suggestedPost, obj2, (byte) 13), kw1Var.getResourceProvider(), 0).P0();
                return;
            default:
                ((kw1) obj4).q8((ik) obj3, (Runnable) obj2);
                return;
        }
    }

    public /* synthetic */ cw0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
