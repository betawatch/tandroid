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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jy0(wx1 wx1Var, d76 d76Var, String str) {
        this.a = (byte) 29;
        this.b = wx1Var;
        this.d = d76Var;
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
                ly0 ly0Var = ((BotWebViewContainer$WebViewProxy) obj4).a;
                if (ly0Var != null) {
                    boolean z3 = ly0.U0;
                    if (ly0Var.s0 || ly0Var.c == null) {
                        return;
                    }
                    if (ly0Var.K0 != null && !TextUtils.equals(ly0Var.getOriginHost(), ly0Var.K0)) {
                        ly0Var.e("onWebEventReceived ignore " + str2);
                        return;
                    }
                    ly0Var.e("onWebEventReceived " + str2 + " " + str3);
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
                                gy0 gy0Var = ly0Var.a;
                                if (gy0Var != null) {
                                    if (equals) {
                                        gy0Var.s = true;
                                        gy0Var.x = argb;
                                    } else {
                                        gy0Var.w = true;
                                        gy0Var.y = argb;
                                    }
                                    int i2 = gy0.c0;
                                    gy0Var.e();
                                }
                                ly0Var.c.o(argb, equals);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        case 2:
                            ly0Var.e("oauth_request " + str3);
                            if (ly0Var.a != null) {
                                String originHost = ly0Var.getOriginHost();
                                if (TextUtils.isEmpty(originHost)) {
                                    return;
                                }
                                try {
                                    String optString = new JSONObject(str3).optString("url");
                                    ly0Var.v("oauth_supported", ly0.x(1, "version"));
                                    if (TextUtils.isEmpty(optString)) {
                                        return;
                                    }
                                    TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = new TLMethod_messages_requestUrlAuth();
                                    tLMethod_messages_requestUrlAuth.url = optString;
                                    int i3 = tLMethod_messages_requestUrlAuth.flags;
                                    tLMethod_messages_requestUrlAuth.in_app_origin = originHost;
                                    tLMethod_messages_requestUrlAuth.flags = i3 | 12;
                                    ConnectionsManager.getInstance(ly0Var.Q).sendRequest(tLMethod_messages_requestUrlAuth, new vw0((Object) ly0Var, (Object) tLMethod_messages_requestUrlAuth, (Object) optString, (Object) originHost, (byte) 1), 2);
                                    return;
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        case 3:
                            ly0Var.e("siteName " + str3);
                            gy0 gy0Var2 = ly0Var.a;
                            if (gy0Var2 != null) {
                                gy0Var2.r = str3;
                                gy0Var2.e();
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
                            if (ly0Var.getParent() instanceof r52) {
                                r52 r52Var = (r52) ly0Var.getParent();
                                r52Var.S = z;
                                r52Var.T = z2;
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
                rz0 rz0Var = ((mz0) obj4).d;
                if (!z4) {
                    new b61(rz0Var.u0, rz0Var.J).Z(tL_error).k(true);
                    return;
                }
                jz0 jz0Var = rz0Var.H;
                jz0Var.getClass();
                jz0Var.v("emoji_status_access_requested", ly0.x("cancelled", "status"));
                return;
            case 2:
                ((e) obj2).presentFragment((wx1) obj3);
                ((u01) obj4).c = false;
                return;
            case 3:
                u01 u01Var = (u01) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                t01 t01Var = (t01) obj3;
                while (i < arrayList.size()) {
                    if (((r01) arrayList.get(i)).a == t01Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                u01Var.invalidate();
                return;
            case 4:
                u21 u21Var = (u21) obj4;
                k21 k21Var = (k21) obj2;
                s21 s21Var = (s21) obj3;
                if (u21Var.d.get(Long.valueOf(k21Var.a)) == k21Var && k21Var.k.get(s21Var.a) == s21Var && s21Var.i == null && u21Var.c == 2) {
                    u21Var.r(k21Var, s21Var);
                    return;
                }
                return;
            case 5:
                e71 e71Var = (e71) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj3;
                if (tL_error2 != null) {
                    e71Var.f.b(false);
                    b61.e0(tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_boolFalse) {
                    e71Var.f.b(false);
                    bxb.v(null, 2131743328, b61.b0(e71Var), null);
                    return;
                } else {
                    if (e71Var.I != null) {
                        e71Var.getMessagesController().k3(e71Var.getUserConfig().f(), 0, true, null);
                    }
                    e71Var.finishFragment();
                    return;
                }
            case 6:
                p71 p71Var = (p71) obj4;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj3;
                ArrayList arrayList2 = p71Var.b;
                if (!(((TLObject) obj2) instanceof TLRPC.TL_boolTrue)) {
                    rk4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(tL_businessChatLink)) {
                    arrayList2.remove(tL_businessChatLink);
                    v28.f(p71Var.a).k(128, new Object[0]);
                }
                p71Var.f();
                return;
            case 7:
                p71 p71Var2 = (p71) obj4;
                TLMethod_account_deleteBusinessChatLink tLMethod_account_deleteBusinessChatLink = new TLMethod_account_deleteBusinessChatLink();
                tLMethod_account_deleteBusinessChatLink.slug = (String) obj2;
                ConnectionsManager.getInstance(p71Var2.a).sendRequest(tLMethod_account_deleteBusinessChatLink, new ln(p71Var2, (TL_account.TL_businessChatLink) obj3, (byte) 8));
                return;
            case 8:
                ba1 ba1Var = (ba1) obj4;
                ArrayList arrayList3 = (ArrayList) obj2;
                ef efVar = (ef) obj3;
                while (i < arrayList3.size()) {
                    ((ea1) arrayList3.get(i)).a.delete();
                    i++;
                }
                cn.g3(new f31(ba1Var, efVar, c));
                return;
            case 9:
                da1 da1Var = (da1) obj4;
                Pair pair = (Pair) obj2;
                cxc cxcVar = (cxc) obj3;
                HashMap hashMap = da1Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    da1Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = da1Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(cxcVar);
                return;
            case 10:
                ya1 ya1Var = (ya1) obj4;
                ea1 ea1Var = (ea1) obj2;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj3;
                String str4 = "";
                try {
                    try {
                        try {
                            mediaMetadataRetriever = new MediaMetadataRetriever();
                            try {
                                try {
                                    mediaMetadataRetriever.setDataSource(ya1Var.getContext(), Uri.fromFile(ea1Var.a));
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
                    rk4.g(e, true);
                    if (mediaMetadataRetriever2 != null) {
                        mediaMetadataRetriever2.release();
                        obj = obj;
                    }
                    cn.g3(new rn7((Object) ya1Var, (Object) ea1Var, (Object) tL_documentAttributeAudio, obj, (Object) str4, (byte) 11));
                    return;
                }
                cn.g3(new rn7((Object) ya1Var, (Object) ea1Var, (Object) tL_documentAttributeAudio, obj, (Object) str4, (byte) 11));
                return;
            case 11:
                ((hb1) obj4).b.y.finishFragment();
                ((wx1) obj2).t8(((kb1) obj3).h);
                return;
            case 12:
                ((kc1) obj4).n0((TLObject) obj3, (TLRPC.TL_error) obj2);
                return;
            case 13:
                cn.g(((String[]) obj4)[0]);
                new b61(((h01) obj2).H, (z6c) obj3).i(uo6.M0(2131748560, null)).j();
                return;
            case 14:
                ((yh1) obj4).p0((ef) obj2, (TLRPC.User) obj3);
                return;
            case 15:
                ((yi1) obj4).c1((TLObject) obj3, (TLRPC.TL_error) obj2);
                return;
            case 16:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj2;
                cn.g(connectedbotstarref.url);
                b61.b0((pj1) obj4).I(R.raw.copy, uo6.M0(2131754318, null), cn.W2(uo6.a0(null, null, 2131754319, fc.R0(connectedbotstarref.commission_permille), lvc.r((TLRPC.User) obj3)))).j();
                return;
            case 17:
                ((pj1) obj4).N0((TLObject) obj2, (ef) obj3);
                return;
            case 18:
                TLObject tLObject2 = (TLObject) obj2;
                c7c c7cVar = (c7c) obj3;
                HashMap hashMap3 = ((wk1) obj4).x;
                if (!(tLObject2 instanceof TLRPC.TL_wallPaper)) {
                    c7cVar.f = true;
                    return;
                }
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject2;
                String t = mk4.t(null, wallPaper.document);
                if (hashMap3.containsKey(t)) {
                    return;
                }
                hashMap3.put(t, c7cVar);
                mk4.I(c7cVar.I).a0(wallPaper.document, wallPaper, 1, 1);
                return;
            case 19:
                jl1 jl1Var = (jl1) obj4;
                TLObject tLObject3 = (TLObject) obj3;
                if (((TLRPC.TL_error) obj2) == null) {
                    jl1Var.g0 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvites) tLObject3).invites.get(0);
                }
                jl1Var.f0 = false;
                ni6 ni6Var = jl1Var.T;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = jl1Var.g0;
                ni6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
                return;
            case 20:
                ((mkb) obj4).showDialog(nm1.J((z6c) obj3, (Activity) obj2, false));
                return;
            case 21:
                nm1 nm1Var = (nm1) obj4;
                TLObject tLObject4 = (TLObject) obj2;
                Activity activity = (Activity) obj3;
                if (tLObject4 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    k31.u(activity, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject4).url);
                }
                cn.h3(new sl1(nm1Var, b2), 1000L);
                return;
            case 22:
                ((wx1) obj4).Z9((TLRPC.User) obj2, (TLRPC.EmojiStatus) obj3);
                return;
            case 23:
                qh7 qh7Var = (qh7) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                w22 w22Var = ((wx1) obj4).g4;
                if (w22Var != null) {
                    if (characterStyle instanceof fsc) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof jx4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    w22Var.b(qh7Var, url);
                    return;
                }
                return;
            case 24:
                cn.g3(new bl1((cx0) obj3, ((wx1) obj4).getMessagesStorage().i0(((TLRPC.TL_contact) obj2).user_id), c2));
                return;
            case 25:
                wx1 wx1Var = (wx1) obj4;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                el.Q(wx1Var.getParentActivity(), suggestedPost != null ? suggestedPost.schedule_date : 0L, new eg((Object) wx1Var, (Object) suggestedPost, obj3, (byte) 13), wx1Var.getResourceProvider(), 0).v1();
                return;
            case 26:
                ((wx1) obj4).y8((jl) obj2, (Runnable) obj3);
                return;
            case 27:
                ((wx1) obj4).u9((TLObject) obj2, (TLRPC.User) obj3);
                return;
            case 28:
                ((qba) obj2).dismiss();
                ((wx1) obj4).presentFragment(ProfileActivity.m3(((TLRPC.User) obj3).id));
                return;
            default:
                wx1 wx1Var2 = (wx1) obj4;
                ((d76) obj3).v();
                hz7 hz7Var = new hz7(wx1Var2, wx1Var2.getParentActivity());
                hz7Var.D0((String) obj2, false);
                hz7Var.show();
                return;
        }
    }

    public /* synthetic */ jy0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
