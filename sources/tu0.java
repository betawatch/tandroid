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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tu0(fl1 fl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        this.a = (byte) 24;
        this.d = fl1Var;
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
                    rv0 rv0Var = botWebViewContainer$BotWebViewProxy.a;
                    if (rv0Var != null) {
                        boolean z3 = rv0.R0;
                        rv0Var.C(botWebViewContainer$BotWebViewProxy, rv0Var.d(), str3, str4);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 1:
                String str5 = (String) obj2;
                String str6 = (String) obj;
                rv0 rv0Var2 = ((BotWebViewContainer$WebViewProxy) obj3).a;
                if (rv0Var2 != null) {
                    boolean z4 = rv0.R0;
                    if (rv0Var2.p0 || rv0Var2.c == null) {
                        return;
                    }
                    if (rv0Var2.H0 != null && !TextUtils.equals(rv0Var2.getOriginHost(), rv0Var2.H0)) {
                        rv0Var2.e("onWebEventReceived ignore " + str5);
                        return;
                    }
                    rv0Var2.e("onWebEventReceived " + str5 + " " + str6);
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
                                nv0 nv0Var = rv0Var2.a;
                                if (nv0Var != null) {
                                    if (equals) {
                                        nv0Var.s = true;
                                        nv0Var.x = argb;
                                    } else {
                                        nv0Var.w = true;
                                        nv0Var.y = argb;
                                    }
                                    int i2 = nv0.W;
                                    nv0Var.e();
                                }
                                rv0Var2.c.o(argb, equals);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        case 2:
                            rv0Var2.e("oauth_request " + str6);
                            if (rv0Var2.a != null) {
                                String originHost = rv0Var2.getOriginHost();
                                if (TextUtils.isEmpty(originHost)) {
                                    return;
                                }
                                try {
                                    String optString = new JSONObject(str6).optString("url");
                                    rv0Var2.v("oauth_supported", rv0.x(1, "version"));
                                    if (TextUtils.isEmpty(optString)) {
                                        return;
                                    }
                                    TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                                    tL_messages_requestUrlAuth.url = optString;
                                    int i3 = tL_messages_requestUrlAuth.flags;
                                    tL_messages_requestUrlAuth.in_app_origin = originHost;
                                    tL_messages_requestUrlAuth.flags = i3 | 12;
                                    ConnectionsManager.getInstance(rv0Var2.N).sendRequest(tL_messages_requestUrlAuth, new au0((Object) rv0Var2, (Object) tL_messages_requestUrlAuth, (Object) optString, (Object) originHost, (byte) 1), 2);
                                    return;
                                } catch (Exception e2) {
                                    ed4.g(e2, true);
                                    return;
                                }
                            }
                            return;
                        case 3:
                            rv0Var2.e("siteName " + str6);
                            nv0 nv0Var2 = rv0Var2.a;
                            if (nv0Var2 != null) {
                                nv0Var2.r = str6;
                                nv0Var2.e();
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
                            if (rv0Var2.getParent() instanceof n22) {
                                n22 n22Var = (n22) rv0Var2.getParent();
                                n22Var.P = z;
                                n22Var.Q = z2;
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
                xw0 xw0Var = ((sw0) obj3).d;
                if (!z5) {
                    new e31(xw0Var.r0, xw0Var.G).Z(tL_error).k(true);
                    return;
                }
                pw0 pw0Var = xw0Var.E;
                pw0Var.getClass();
                pw0Var.v("emoji_status_access_requested", rv0.x("cancelled", "status"));
                return;
            case 3:
                ((e) obj2).presentFragment((cv1) obj);
                ((zx0) obj3).c = false;
                return;
            case 4:
                zx0 zx0Var = (zx0) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                yx0 yx0Var = (yx0) obj;
                while (i < arrayList.size()) {
                    if (((wx0) arrayList.get(i)).a == yx0Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                zx0Var.invalidate();
                return;
            case 5:
                yz0 yz0Var = (yz0) obj3;
                oz0 oz0Var = (oz0) obj2;
                wz0 wz0Var = (wz0) obj;
                if (yz0Var.d.get(Long.valueOf(oz0Var.a)) == oz0Var && oz0Var.k.get(wz0Var.a) == wz0Var && wz0Var.i == null && yz0Var.c == 2) {
                    yz0Var.r(oz0Var, wz0Var);
                    return;
                }
                return;
            case 6:
                h41 h41Var = (h41) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj;
                if (tL_error2 != null) {
                    h41Var.f.b(false);
                    e31.e0(tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_boolFalse) {
                    h41Var.f.b(false);
                    irb.y(null, 2131743526, e31.b0(h41Var), null);
                    return;
                } else {
                    if (h41Var.F != null) {
                        h41Var.getMessagesController().f3(h41Var.getUserConfig().f(), 0, true, null);
                    }
                    h41Var.finishFragment();
                    return;
                }
            case 7:
                s41 s41Var = (s41) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                ArrayList arrayList2 = s41Var.b;
                if (!(((TLObject) obj2) instanceof TLRPC.TL_boolTrue)) {
                    ed4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(tL_businessChatLink)) {
                    arrayList2.remove(tL_businessChatLink);
                    lq7.f(s41Var.a).k(lq7.J1, new Object[0]);
                }
                s41Var.f();
                return;
            case 8:
                s41 s41Var2 = (s41) obj3;
                TL_account.deleteBusinessChatLink deletebusinesschatlink = new TL_account.deleteBusinessChatLink();
                deletebusinesschatlink.slug = (String) obj2;
                ConnectionsManager.getInstance(s41Var2.a).sendRequest(deletebusinesschatlink, new ql(s41Var2, (TL_account.TL_businessChatLink) obj, b2));
                return;
            case 9:
                a71 a71Var = (a71) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                id idVar = (id) obj;
                while (i < arrayList3.size()) {
                    ((d71) arrayList3.get(i)).a.delete();
                    i++;
                }
                hl.d3(new a31(a71Var, idVar, b3));
                return;
            case 10:
                c71 c71Var = (c71) obj3;
                Pair pair = (Pair) obj2;
                ngc ngcVar = (ngc) obj;
                HashMap hashMap = c71Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    c71Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = c71Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(ngcVar);
                return;
            case 11:
                x71 x71Var = (x71) obj3;
                d71 d71Var = (d71) obj2;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj;
                String str7 = "";
                try {
                    try {
                        MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                        try {
                            try {
                                mediaMetadataRetriever2.setDataSource(x71Var.getContext(), Uri.fromFile(d71Var.a));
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
                                    ed4.g(e, true);
                                    if (mediaMetadataRetriever != null) {
                                        try {
                                            mediaMetadataRetriever.release();
                                        } catch (Throwable unused5) {
                                        }
                                    }
                                    str2 = str;
                                    hl.d3(new vc7((Object) x71Var, (Object) d71Var, (Object) tL_documentAttributeAudio, (Object) str2, (Object) str7, (byte) 11));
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
                hl.d3(new vc7((Object) x71Var, (Object) d71Var, (Object) tL_documentAttributeAudio, (Object) str2, (Object) str7, (byte) 11));
                return;
            case 12:
                ((g81) obj3).b.y.finishFragment();
                ((cv1) obj2).k8(((j81) obj).h);
                return;
            case 13:
                ((k91) obj3).f0((TLObject) obj, (TLRPC.TL_error) obj2);
                return;
            case 14:
                hl.g(((String[]) obj3)[0]);
                new e31(((nx0) obj2).F, (trb) obj).i(xd6.M0(2131748667, null)).j();
                return;
            case 15:
                ((xe1) obj3).h0((id) obj2, (TLRPC.User) obj);
                return;
            case 16:
                ((yf1) obj3).T0((TLObject) obj, (TLRPC.TL_error) obj2);
                return;
            case 17:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj2;
                hl.g(connectedbotstarref.url);
                e31.b0((pg1) obj3).I(R.raw.copy, xd6.M0(2131754318, null), hl.T2(xd6.a0(null, null, 2131754319, cc.I0(connectedbotstarref.commission_permille), jfc.r((TLRPC.User) obj)))).j();
                return;
            case 18:
                ((pg1) obj3).E0((TLObject) obj2, (id) obj);
                return;
            case 19:
                TLObject tLObject2 = (TLObject) obj2;
                wrb wrbVar = (wrb) obj;
                HashMap hashMap3 = ((wh1) obj3).x;
                if (!(tLObject2 instanceof TLRPC.TL_wallPaper)) {
                    wrbVar.f = true;
                    return;
                }
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject2;
                String s = zc4.s(null, wallPaper.document);
                if (hashMap3.containsKey(s)) {
                    return;
                }
                hashMap3.put(s, wrbVar);
                zc4.H(wrbVar.F).Y(wallPaper.document, wallPaper, 1, 1);
                return;
            case 20:
                ii1 ii1Var = (ii1) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (((TLRPC.TL_error) obj2) == null) {
                    ii1Var.e0 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvites) tLObject3).invites.get(0);
                }
                ii1Var.d0 = false;
                p76 p76Var = ii1Var.R;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = ii1Var.e0;
                p76Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
                return;
            case 21:
                ((q5b) obj3).showDialog(kj1.J((trb) obj, (Activity) obj2, false));
                return;
            case 22:
                kj1 kj1Var = (kj1) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                Activity activity = (Activity) obj;
                if (tLObject4 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    n01.u(activity, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject4).url);
                }
                hl.e3(new pi1(kj1Var, b3), 1000L);
                return;
            case 23:
                fl1 fl1Var = (fl1) obj3;
                zuc.K0(fl1Var.getContext(), fl1Var.I, (TL_wallet.walletTransaction) obj2, null, null, null, (yk1) obj, fl1Var.h1);
                return;
            case 24:
                fl1 fl1Var2 = (fl1) obj3;
                fl1Var2.g1.f0(fl1Var2, (TLRPC.TL_premiumGiftOption) obj, (String) obj2);
                return;
            case 25:
                ((cv1) obj3).Q9((TLRPC.User) obj2, (TLRPC.EmojiStatus) obj);
                return;
            case 26:
                a77 a77Var = (a77) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj;
                vz1 vz1Var = ((cv1) obj3).c4;
                if (vz1Var != null) {
                    if (characterStyle instanceof hcc) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof qp4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    vz1Var.b(a77Var, url);
                    return;
                }
                return;
            case 27:
                hl.d3(new lj1((hu0) obj, ((cv1) obj3).getMessagesStorage().i0(((TLRPC.TL_contact) obj2).user_id), b2));
                return;
            case 28:
                cv1 cv1Var = (cv1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                jj.Q(cv1Var.getParentActivity(), suggestedPost != null ? suggestedPost.schedule_date : 0L, new ie((Object) cv1Var, (Object) suggestedPost, obj, (byte) 13), cv1Var.getResourceProvider(), 0).p1();
                return;
            default:
                ((cv1) obj3).p8((oj) obj2, (Runnable) obj);
                return;
        }
    }

    public /* synthetic */ tu0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
