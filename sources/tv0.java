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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tv0(dm1 dm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        this.a = (byte) 24;
        this.d = dm1Var;
        this.c = tL_premiumGiftOption;
        this.b = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x03d5, code lost:
    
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
                    qw0 qw0Var = botWebViewContainer$BotWebViewProxy.a;
                    if (qw0Var != null) {
                        boolean z3 = qw0.R0;
                        qw0Var.C(botWebViewContainer$BotWebViewProxy, qw0Var.d(), str3, str4);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 1:
                String str5 = (String) obj2;
                String str6 = (String) obj;
                qw0 qw0Var2 = ((BotWebViewContainer$WebViewProxy) obj3).a;
                if (qw0Var2 != null) {
                    boolean z4 = qw0.R0;
                    if (qw0Var2.p0 || qw0Var2.c == null) {
                        return;
                    }
                    if (qw0Var2.H0 != null && !TextUtils.equals(qw0Var2.getOriginHost(), qw0Var2.H0)) {
                        qw0Var2.e("onWebEventReceived ignore " + str5);
                        return;
                    }
                    qw0Var2.e("onWebEventReceived " + str5 + " " + str6);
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
                                mw0 mw0Var = qw0Var2.a;
                                if (mw0Var != null) {
                                    if (equals) {
                                        mw0Var.s = true;
                                        mw0Var.x = argb;
                                    } else {
                                        mw0Var.w = true;
                                        mw0Var.y = argb;
                                    }
                                    int i2 = mw0.W;
                                    mw0Var.e();
                                }
                                qw0Var2.c.o(argb, equals);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        case 2:
                            qw0Var2.e("oauth_request " + str6);
                            if (qw0Var2.a != null) {
                                String originHost = qw0Var2.getOriginHost();
                                if (TextUtils.isEmpty(originHost)) {
                                    return;
                                }
                                try {
                                    String optString = new JSONObject(str6).optString("url");
                                    qw0Var2.v("oauth_supported", qw0.x(1, "version"));
                                    if (TextUtils.isEmpty(optString)) {
                                        return;
                                    }
                                    TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                                    tL_messages_requestUrlAuth.url = optString;
                                    int i3 = tL_messages_requestUrlAuth.flags;
                                    tL_messages_requestUrlAuth.in_app_origin = originHost;
                                    tL_messages_requestUrlAuth.flags = i3 | 12;
                                    ConnectionsManager.getInstance(qw0Var2.N).sendRequest(tL_messages_requestUrlAuth, new av0((Object) qw0Var2, (Object) tL_messages_requestUrlAuth, (Object) optString, (Object) originHost, (byte) 1), 2);
                                    return;
                                } catch (Exception e2) {
                                    fd4.g(e2, true);
                                    return;
                                }
                            }
                            return;
                        case 3:
                            qw0Var2.e("siteName " + str6);
                            mw0 mw0Var2 = qw0Var2.a;
                            if (mw0Var2 != null) {
                                mw0Var2.r = str6;
                                mw0Var2.e();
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
                            if (qw0Var2.getParent() instanceof j32) {
                                j32 j32Var = (j32) qw0Var2.getParent();
                                j32Var.P = z;
                                j32Var.Q = z2;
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
                wx0 wx0Var = ((rx0) obj3).d;
                if (!z5) {
                    new d41(wx0Var.r0, wx0Var.G).Z(tL_error).k(true);
                    return;
                }
                ox0 ox0Var = wx0Var.E;
                ox0Var.getClass();
                ox0Var.v("emoji_status_access_requested", qw0.x("cancelled", "status"));
                return;
            case 3:
                ((e) obj2).presentFragment((zv1) obj);
                ((yy0) obj3).c = false;
                return;
            case 4:
                yy0 yy0Var = (yy0) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                xy0 xy0Var = (xy0) obj;
                while (i < arrayList.size()) {
                    if (((vy0) arrayList.get(i)).a == xy0Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                yy0Var.invalidate();
                return;
            case 5:
                x01 x01Var = (x01) obj3;
                n01 n01Var = (n01) obj2;
                v01 v01Var = (v01) obj;
                if (x01Var.d.get(Long.valueOf(n01Var.a)) == n01Var && n01Var.k.get(v01Var.a) == v01Var && v01Var.i == null && x01Var.c == 2) {
                    x01Var.r(n01Var, v01Var);
                    return;
                }
                return;
            case 6:
                g51 g51Var = (g51) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj;
                if (tL_error2 != null) {
                    g51Var.f.b(false);
                    d41.e0(tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_boolFalse) {
                    g51Var.f.b(false);
                    yqb.x(null, 2131743502, d41.b0(g51Var), null);
                    return;
                } else {
                    if (g51Var.F != null) {
                        g51Var.getMessagesController().g3(g51Var.getUserConfig().f(), 0, true, null);
                    }
                    g51Var.finishFragment();
                    return;
                }
            case 7:
                r51 r51Var = (r51) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                ArrayList arrayList2 = r51Var.b;
                if (!(((TLObject) obj2) instanceof TLRPC.TL_boolTrue)) {
                    fd4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(tL_businessChatLink)) {
                    arrayList2.remove(tL_businessChatLink);
                    op7.f(r51Var.a).k(op7.J1, new Object[0]);
                }
                r51Var.f();
                return;
            case 8:
                r51 r51Var2 = (r51) obj3;
                TL_account.deleteBusinessChatLink deletebusinesschatlink = new TL_account.deleteBusinessChatLink();
                deletebusinesschatlink.slug = (String) obj2;
                ConnectionsManager.getInstance(r51Var2.a).sendRequest(deletebusinesschatlink, new qm(r51Var2, (TL_account.TL_businessChatLink) obj, (byte) 8));
                return;
            case 9:
                z71 z71Var = (z71) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                ie ieVar = (ie) obj;
                while (i < arrayList3.size()) {
                    ((c81) arrayList3.get(i)).a.delete();
                    i++;
                }
                hm.c3(new z31(z71Var, ieVar, (byte) 5));
                return;
            case 10:
                b81 b81Var = (b81) obj3;
                Pair pair = (Pair) obj2;
                rfc rfcVar = (rfc) obj;
                HashMap hashMap = b81Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    b81Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = b81Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(rfcVar);
                return;
            case 11:
                x81 x81Var = (x81) obj3;
                c81 c81Var = (c81) obj2;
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
                            mediaMetadataRetriever.setDataSource(x81Var.getContext(), Uri.fromFile(c81Var.a));
                            extractMetadata = mediaMetadataRetriever.extractMetadata(7);
                        } catch (Exception e3) {
                            e = e3;
                            str = "";
                        }
                        try {
                            str7 = mediaMetadataRetriever.extractMetadata(2);
                            try {
                                mediaMetadataRetriever.release();
                            } catch (Throwable unused4) {
                            }
                            str2 = extractMetadata;
                        } catch (Exception e4) {
                            e = e4;
                            str = extractMetadata;
                            mediaMetadataRetriever2 = mediaMetadataRetriever;
                            fd4.g(e, true);
                            if (mediaMetadataRetriever2 != null) {
                                try {
                                    mediaMetadataRetriever2.release();
                                } catch (Throwable unused5) {
                                }
                            }
                            str2 = str;
                            hm.c3(new pc7((Object) x81Var, (Object) c81Var, (Object) tL_documentAttributeAudio, (Object) str2, (Object) str7, (byte) 11));
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        mediaMetadataRetriever2 = mediaMetadataRetriever;
                        if (mediaMetadataRetriever2 != null) {
                            try {
                                mediaMetadataRetriever2.release();
                            } catch (Throwable unused6) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                    str = "";
                }
                hm.c3(new pc7((Object) x81Var, (Object) c81Var, (Object) tL_documentAttributeAudio, (Object) str2, (Object) str7, (byte) 11));
                return;
            case 12:
                ((h91) obj3).b.y.finishFragment();
                ((zv1) obj2).m8(((k91) obj).h);
                return;
            case 13:
                ((ka1) obj3).g0((TLObject) obj, (TLRPC.TL_error) obj2);
                return;
            case 14:
                hm.g(((String[]) obj3)[0]);
                new d41(((my0) obj2).F, (wqb) obj).i(nd6.M0(2131748643, null)).j();
                return;
            case 15:
                ((vf1) obj3).i0((ie) obj2, (TLRPC.User) obj);
                return;
            case 16:
                ((wg1) obj3).U0((TLObject) obj, (TLRPC.TL_error) obj2);
                return;
            case 17:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj2;
                hm.g(connectedbotstarref.url);
                d41.b0((nh1) obj3).I(R.raw.copy, nd6.M0(2131754326, null), hm.S2(nd6.a0(null, null, 2131754327, cc.J0(connectedbotstarref.commission_permille), nec.r((TLRPC.User) obj)))).j();
                return;
            case 18:
                ((nh1) obj3).F0((TLObject) obj2, (ie) obj);
                return;
            case 19:
                TLObject tLObject2 = (TLObject) obj2;
                arb arbVar = (arb) obj;
                HashMap hashMap3 = ((ui1) obj3).x;
                if (!(tLObject2 instanceof TLRPC.TL_wallPaper)) {
                    arbVar.f = true;
                    return;
                }
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject2;
                String r = ad4.r(null, wallPaper.document);
                if (hashMap3.containsKey(r)) {
                    return;
                }
                hashMap3.put(r, arbVar);
                ad4.G(arbVar.F).X(wallPaper.document, wallPaper, 1, 1);
                return;
            case 20:
                gj1 gj1Var = (gj1) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (((TLRPC.TL_error) obj2) == null) {
                    gj1Var.e0 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvites) tLObject3).invites.get(0);
                }
                gj1Var.d0 = false;
                g76 g76Var = gj1Var.R;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = gj1Var.e0;
                g76Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
                return;
            case 21:
                ((q4b) obj3).showDialog(jk1.J((wqb) obj, (Activity) obj2, false));
                return;
            case 22:
                jk1 jk1Var = (jk1) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                Activity activity = (Activity) obj;
                if (tLObject4 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    m11.u(activity, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject4).url);
                }
                hm.d3(new nj1(jk1Var, b2), 1000L);
                return;
            case 23:
                dm1 dm1Var = (dm1) obj3;
                ytc.I0(dm1Var.getContext(), dm1Var.I, (TL_wallet.walletTransaction) obj2, null, null, null, (wl1) obj, dm1Var.h1);
                return;
            case 24:
                dm1 dm1Var2 = (dm1) obj3;
                dm1Var2.g1.f0(dm1Var2, (TLRPC.TL_premiumGiftOption) obj, (String) obj2);
                return;
            case 25:
                ((zv1) obj3).S9((TLRPC.User) obj2, (TLRPC.EmojiStatus) obj);
                return;
            case 26:
                s67 s67Var = (s67) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj;
                r02 r02Var = ((zv1) obj3).c4;
                if (r02Var != null) {
                    if (characterStyle instanceof lbc) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof qp4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    r02Var.b(s67Var, url);
                    return;
                }
                return;
            case 27:
                hm.c3(new vj1((hv0) obj, ((zv1) obj3).getMessagesStorage().i0(((TLRPC.TL_contact) obj2).user_id), (byte) 9));
                return;
            case 28:
                zv1 zv1Var = (zv1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                jk.Q(zv1Var.getParentActivity(), suggestedPost != null ? suggestedPost.schedule_date : 0L, new jf((Object) zv1Var, (Object) suggestedPost, obj, (byte) 13), zv1Var.getResourceProvider(), 0).p1();
                return;
            default:
                ((zv1) obj3).r8((ok) obj2, (Runnable) obj);
                return;
        }
    }

    public /* synthetic */ tv0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
