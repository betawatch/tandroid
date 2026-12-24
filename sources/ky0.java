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
import org.telegram.tlgen.TLMethod_account_deleteBusinessChatLink;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ky0(yx1 yx1Var, g76 g76Var, String str) {
        this.a = (byte) 29;
        this.b = yx1Var;
        this.d = g76Var;
        this.c = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x03e0, code lost:
    
        if (r7.equals("allowScroll") == false) goto L183;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        Throwable th;
        MediaMetadataRetriever mediaMetadataRetriever;
        String str;
        byte b = this.a;
        byte b2 = 4;
        Object obj = 7;
        char c = 7;
        char c2 = 7;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        r4 = null;
        String url = null;
        mediaMetadataRetriever2 = null;
        boolean z2 = true;
        int i = 0;
        Object obj2 = this.c;
        Object obj3 = this.d;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj2;
                String str3 = (String) obj3;
                my0 my0Var = ((BotWebViewContainer$WebViewProxy) obj4).a;
                if (my0Var != null) {
                    boolean z3 = my0.U0;
                    if (my0Var.s0 || my0Var.c == null) {
                        return;
                    }
                    if (my0Var.K0 != null && !TextUtils.equals(my0Var.getOriginHost(), my0Var.K0)) {
                        my0Var.e("onWebEventReceived ignore " + str2);
                        return;
                    }
                    my0Var.e("onWebEventReceived " + str2 + " " + str3);
                    str2.getClass();
                    switch (str2.hashCode()) {
                        case -1695046810:
                            if (str2.equals("actionBarColor")) {
                                b2 = 0;
                                break;
                            }
                            b2 = -1;
                            break;
                        case -462720700:
                            if (str2.equals("navigationBarColor")) {
                                b2 = 1;
                                break;
                            }
                            b2 = -1;
                            break;
                        case 479731943:
                            if (str2.equals("oauth_request")) {
                                b2 = 2;
                                break;
                            }
                            b2 = -1;
                            break;
                        case 675009138:
                            if (str2.equals("siteName")) {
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
                                JSONArray jSONArray = new JSONArray(str3);
                                boolean equals = TextUtils.equals(str2, "actionBarColor");
                                int argb = Color.argb((int) Math.round(jSONArray.optDouble(3, 1.0d) * 255.0d), (int) Math.round(jSONArray.optDouble(0)), (int) Math.round(jSONArray.optDouble(1)), (int) Math.round(jSONArray.optDouble(2)));
                                hy0 hy0Var = my0Var.a;
                                if (hy0Var != null) {
                                    if (equals) {
                                        hy0Var.s = true;
                                        hy0Var.x = argb;
                                    } else {
                                        hy0Var.w = true;
                                        hy0Var.y = argb;
                                    }
                                    int i2 = hy0.c0;
                                    hy0Var.e();
                                }
                                my0Var.c.o(argb, equals);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        case 2:
                            my0Var.e("oauth_request " + str3);
                            if (my0Var.a != null) {
                                String originHost = my0Var.getOriginHost();
                                if (TextUtils.isEmpty(originHost)) {
                                    return;
                                }
                                try {
                                    String optString = new JSONObject(str3).optString("url");
                                    my0Var.v("oauth_supported", my0.x(1, "version"));
                                    if (TextUtils.isEmpty(optString)) {
                                        return;
                                    }
                                    TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = new TLMethod_messages_requestUrlAuth();
                                    tLMethod_messages_requestUrlAuth.url = optString;
                                    int i3 = tLMethod_messages_requestUrlAuth.flags;
                                    tLMethod_messages_requestUrlAuth.in_app_origin = originHost;
                                    tLMethod_messages_requestUrlAuth.flags = i3 | 12;
                                    ConnectionsManager.getInstance(my0Var.Q).sendRequest(tLMethod_messages_requestUrlAuth, new ww0((Object) my0Var, (Object) tLMethod_messages_requestUrlAuth, (Object) optString, (Object) originHost, (byte) 1), 2);
                                    return;
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        case 3:
                            my0Var.e("siteName " + str3);
                            hy0 hy0Var2 = my0Var.a;
                            if (hy0Var2 != null) {
                                hy0Var2.r = str3;
                                hy0Var2.e();
                                return;
                            }
                            return;
                        case 4:
                            try {
                                JSONArray jSONArray2 = new JSONArray(str3);
                                z = jSONArray2.optBoolean(0, true);
                                try {
                                    z2 = jSONArray2.optBoolean(1, true);
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                                z = true;
                            }
                            if (my0Var.getParent() instanceof t52) {
                                t52 t52Var = (t52) my0Var.getParent();
                                t52Var.S = z;
                                t52Var.T = z2;
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                boolean z4 = ((TLObject) obj2) instanceof TLRPC.TL_boolTrue;
                sz0 sz0Var = ((nz0) obj4).d;
                if (!z4) {
                    new d61(sz0Var.u0, sz0Var.J).Z(tL_error).k(true);
                    return;
                }
                kz0 kz0Var = sz0Var.H;
                kz0Var.getClass();
                kz0Var.v("emoji_status_access_requested", my0.x("cancelled", "status"));
                return;
            case 2:
                ((e) obj2).presentFragment((yx1) obj3);
                ((v01) obj4).c = false;
                return;
            case 3:
                v01 v01Var = (v01) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                u01 u01Var = (u01) obj3;
                while (i < arrayList.size()) {
                    if (((s01) arrayList.get(i)).a == u01Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                v01Var.invalidate();
                return;
            case 4:
                w21 w21Var = (w21) obj4;
                m21 m21Var = (m21) obj2;
                u21 u21Var = (u21) obj3;
                if (w21Var.d.get(Long.valueOf(m21Var.a)) == m21Var && m21Var.k.get(u21Var.a) == u21Var && u21Var.i == null && w21Var.c == 2) {
                    w21Var.r(m21Var, u21Var);
                    return;
                }
                return;
            case 5:
                g71 g71Var = (g71) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj3;
                if (tL_error2 != null) {
                    g71Var.f.b(false);
                    d61.e0(tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_boolFalse) {
                    g71Var.f.b(false);
                    xyb.v(null, 2131743325, d61.b0(g71Var), null);
                    return;
                } else {
                    if (g71Var.I != null) {
                        g71Var.getMessagesController().j3(g71Var.getUserConfig().f(), 0, true, null);
                    }
                    g71Var.finishFragment();
                    return;
                }
            case 6:
                r71 r71Var = (r71) obj4;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj3;
                ArrayList arrayList2 = r71Var.b;
                if (!(((TLObject) obj2) instanceof TLRPC.TL_boolTrue)) {
                    tk4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(tL_businessChatLink)) {
                    arrayList2.remove(tL_businessChatLink);
                    j38.f(r71Var.a).k(128, new Object[0]);
                }
                r71Var.f();
                return;
            case 7:
                r71 r71Var2 = (r71) obj4;
                TLMethod_account_deleteBusinessChatLink tLMethod_account_deleteBusinessChatLink = new TLMethod_account_deleteBusinessChatLink();
                tLMethod_account_deleteBusinessChatLink.slug = (String) obj2;
                ConnectionsManager.getInstance(r71Var2.a).sendRequest(tLMethod_account_deleteBusinessChatLink, new ln(r71Var2, (TL_account.TL_businessChatLink) obj3, (byte) 8));
                return;
            case 8:
                da1 da1Var = (da1) obj4;
                ArrayList arrayList3 = (ArrayList) obj2;
                ef efVar = (ef) obj3;
                while (i < arrayList3.size()) {
                    ((ga1) arrayList3.get(i)).a.delete();
                    i++;
                }
                cn.g3(new h31(da1Var, efVar, c));
                return;
            case 9:
                fa1 fa1Var = (fa1) obj4;
                Pair pair = (Pair) obj2;
                kyc kycVar = (kyc) obj3;
                HashMap hashMap = fa1Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    fa1Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = fa1Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(kycVar);
                return;
            case 10:
                ab1 ab1Var = (ab1) obj4;
                ga1 ga1Var = (ga1) obj2;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj3;
                String str4 = "";
                try {
                    try {
                        try {
                            mediaMetadataRetriever = new MediaMetadataRetriever();
                            try {
                                try {
                                    mediaMetadataRetriever.setDataSource(ab1Var.getContext(), Uri.fromFile(ga1Var.a));
                                    str = mediaMetadataRetriever.extractMetadata(7);
                                } catch (Exception e2) {
                                    e = e2;
                                    str = "";
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                mediaMetadataRetriever2 = mediaMetadataRetriever;
                                if (mediaMetadataRetriever2 == null) {
                                    throw th;
                                }
                                try {
                                    mediaMetadataRetriever2.release();
                                    throw th;
                                } catch (Throwable unused4) {
                                    throw th;
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            obj = "";
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable unused5) {
                }
                try {
                    str4 = mediaMetadataRetriever.extractMetadata(2);
                    mediaMetadataRetriever.release();
                    obj = str;
                } catch (Exception e4) {
                    e = e4;
                    mediaMetadataRetriever2 = mediaMetadataRetriever;
                    obj = str;
                    tk4.g(e, true);
                    if (mediaMetadataRetriever2 != null) {
                        mediaMetadataRetriever2.release();
                        obj = obj;
                    }
                    cn.g3(new fo7((Object) ab1Var, (Object) ga1Var, (Object) tL_documentAttributeAudio, obj, (Object) str4, (byte) 11));
                    return;
                }
                cn.g3(new fo7((Object) ab1Var, (Object) ga1Var, (Object) tL_documentAttributeAudio, obj, (Object) str4, (byte) 11));
                return;
            case 11:
                ((jb1) obj4).b.y.finishFragment();
                ((yx1) obj2).s8(((mb1) obj3).h);
                return;
            case 12:
                ((mc1) obj4).n0((TLObject) obj3, (TLRPC.TL_error) obj2);
                return;
            case 13:
                cn.g(((String[]) obj4)[0]);
                new d61(((i01) obj2).H, (h8c) obj3).i(xo6.M0(2131748557, null)).j();
                return;
            case 14:
                ((ai1) obj4).p0((ef) obj2, (TLRPC.User) obj3);
                return;
            case 15:
                ((aj1) obj4).c1((TLObject) obj3, (TLRPC.TL_error) obj2);
                return;
            case 16:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj2;
                cn.g(connectedbotstarref.url);
                d61.b0((rj1) obj4).I(R.raw.copy, xo6.M0(2131754318, null), cn.W2(xo6.a0(null, null, 2131754319, fc.R0(connectedbotstarref.commission_permille), uwc.r((TLRPC.User) obj3)))).j();
                return;
            case 17:
                ((rj1) obj4).N0((TLObject) obj2, (ef) obj3);
                return;
            case 18:
                TLObject tLObject2 = (TLObject) obj2;
                k8c k8cVar = (k8c) obj3;
                HashMap hashMap3 = ((yk1) obj4).x;
                if (!(tLObject2 instanceof TLRPC.TL_wallPaper)) {
                    k8cVar.f = true;
                    return;
                }
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject2;
                String t = ok4.t(null, wallPaper.document);
                if (hashMap3.containsKey(t)) {
                    return;
                }
                hashMap3.put(t, k8cVar);
                ok4.I(k8cVar.I).a0(wallPaper.document, wallPaper, 1, 1);
                return;
            case 19:
                ll1 ll1Var = (ll1) obj4;
                TLObject tLObject3 = (TLObject) obj3;
                if (((TLRPC.TL_error) obj2) == null) {
                    ll1Var.g0 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvites) tLObject3).invites.get(0);
                }
                ll1Var.f0 = false;
                pi6 pi6Var = ll1Var.T;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = ll1Var.g0;
                pi6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
                return;
            case 20:
                ((llb) obj4).showDialog(pm1.J((h8c) obj3, (Activity) obj2, false));
                return;
            case 21:
                pm1 pm1Var = (pm1) obj4;
                TLObject tLObject4 = (TLObject) obj2;
                Activity activity = (Activity) obj3;
                if (tLObject4 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    m31.u(activity, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject4).url);
                }
                cn.h3(new ul1(pm1Var, b2), 1000L);
                return;
            case 22:
                ((yx1) obj4).Y9((TLRPC.User) obj2, (TLRPC.EmojiStatus) obj3);
                return;
            case 23:
                fi7 fi7Var = (fi7) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                y22 y22Var = ((yx1) obj4).g4;
                if (y22Var != null) {
                    if (characterStyle instanceof otc) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof lx4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    y22Var.b(fi7Var, url);
                    return;
                }
                return;
            case 24:
                cn.g3(new dl1((dx0) obj3, ((yx1) obj4).getMessagesStorage().i0(((TLRPC.TL_contact) obj2).user_id), c2));
                return;
            case 25:
                yx1 yx1Var = (yx1) obj4;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                el.Q(yx1Var.getParentActivity(), suggestedPost != null ? suggestedPost.schedule_date : 0L, new eg((Object) yx1Var, (Object) suggestedPost, obj3, (byte) 13), yx1Var.getResourceProvider(), 0).w1();
                return;
            case 26:
                ((yx1) obj4).x8((jl) obj2, (Runnable) obj3);
                return;
            case 27:
                ((yx1) obj4).t9((TLObject) obj2, (TLRPC.User) obj3);
                return;
            case 28:
                ((qca) obj2).dismiss();
                ((yx1) obj4).presentFragment(ProfileActivity.m3(((TLRPC.User) obj3).id));
                return;
            default:
                yx1 yx1Var2 = (yx1) obj4;
                ((g76) obj3).v();
                vz7 vz7Var = new vz7(yx1Var2, yx1Var2.getParentActivity());
                vz7Var.D0((String) obj2, false);
                vz7Var.show();
                return;
        }
    }

    public /* synthetic */ ky0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
