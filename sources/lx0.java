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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lx0(zw1 zw1Var, y56 y56Var, String str) {
        this.a = (byte) 29;
        this.b = zw1Var;
        this.d = y56Var;
        this.c = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x03e3, code lost:
    
        if (r7.equals("allowScroll") == false) goto L185;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        String str;
        Throwable th;
        String str2;
        MediaMetadataRetriever mediaMetadataRetriever;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 6;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        r4 = null;
        String url = null;
        mediaMetadataRetriever2 = null;
        boolean z2 = true;
        int i = 0;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                String str3 = (String) obj;
                String str4 = (String) obj2;
                nx0 nx0Var = ((BotWebViewContainer$WebViewProxy) obj3).a;
                if (nx0Var != null) {
                    boolean z3 = nx0.U0;
                    if (nx0Var.s0 || nx0Var.c == null) {
                        return;
                    }
                    if (nx0Var.K0 != null && !TextUtils.equals(nx0Var.getOriginHost(), nx0Var.K0)) {
                        nx0Var.e("onWebEventReceived ignore " + str3);
                        return;
                    }
                    nx0Var.e("onWebEventReceived " + str3 + " " + str4);
                    str3.getClass();
                    switch (str3.hashCode()) {
                        case -1695046810:
                            if (str3.equals("actionBarColor")) {
                                b2 = 0;
                                break;
                            }
                            b2 = -1;
                            break;
                        case -462720700:
                            if (str3.equals("navigationBarColor")) {
                                b2 = 1;
                                break;
                            }
                            b2 = -1;
                            break;
                        case 479731943:
                            if (str3.equals("oauth_request")) {
                                b2 = 2;
                                break;
                            }
                            b2 = -1;
                            break;
                        case 675009138:
                            if (str3.equals("siteName")) {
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
                                JSONArray jSONArray = new JSONArray(str4);
                                boolean equals = TextUtils.equals(str3, "actionBarColor");
                                int argb = Color.argb((int) Math.round(jSONArray.optDouble(3, 1.0d) * 255.0d), (int) Math.round(jSONArray.optDouble(0)), (int) Math.round(jSONArray.optDouble(1)), (int) Math.round(jSONArray.optDouble(2)));
                                ix0 ix0Var = nx0Var.a;
                                if (ix0Var != null) {
                                    if (equals) {
                                        ix0Var.s = true;
                                        ix0Var.x = argb;
                                    } else {
                                        ix0Var.w = true;
                                        ix0Var.y = argb;
                                    }
                                    int i2 = ix0.c0;
                                    ix0Var.e();
                                }
                                nx0Var.c.o(argb, equals);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        case 2:
                            nx0Var.e("oauth_request " + str4);
                            if (nx0Var.a != null) {
                                String originHost = nx0Var.getOriginHost();
                                if (TextUtils.isEmpty(originHost)) {
                                    return;
                                }
                                try {
                                    String optString = new JSONObject(str4).optString("url");
                                    nx0Var.v("oauth_supported", nx0.x(1, "version"));
                                    if (TextUtils.isEmpty(optString)) {
                                        return;
                                    }
                                    TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                                    tL_messages_requestUrlAuth.url = optString;
                                    int i3 = tL_messages_requestUrlAuth.flags;
                                    tL_messages_requestUrlAuth.in_app_origin = originHost;
                                    tL_messages_requestUrlAuth.flags = i3 | 12;
                                    ConnectionsManager.getInstance(nx0Var.Q).sendRequest(tL_messages_requestUrlAuth, new xv0((Object) nx0Var, (Object) tL_messages_requestUrlAuth, (Object) optString, (Object) originHost, (byte) 1), 2);
                                    return;
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        case 3:
                            nx0Var.e("siteName " + str4);
                            ix0 ix0Var2 = nx0Var.a;
                            if (ix0Var2 != null) {
                                ix0Var2.r = str4;
                                ix0Var2.e();
                                return;
                            }
                            return;
                        case 4:
                            try {
                                JSONArray jSONArray2 = new JSONArray(str4);
                                z = jSONArray2.optBoolean(0, true);
                                try {
                                    z2 = jSONArray2.optBoolean(1, true);
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                                z = true;
                            }
                            if (nx0Var.getParent() instanceof w42) {
                                w42 w42Var = (w42) nx0Var.getParent();
                                w42Var.S = z;
                                w42Var.T = z2;
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean z4 = ((TLObject) obj) instanceof TLRPC.TL_boolTrue;
                ty0 ty0Var = ((oy0) obj3).d;
                if (!z4) {
                    new d51(ty0Var.u0, ty0Var.J).Z(tL_error).k(true);
                    return;
                }
                ly0 ly0Var = ty0Var.H;
                ly0Var.getClass();
                ly0Var.v("emoji_status_access_requested", nx0.x("cancelled", "status"));
                return;
            case 2:
                ((e) obj).presentFragment((zw1) obj2);
                ((vz0) obj3).c = false;
                return;
            case 3:
                vz0 vz0Var = (vz0) obj3;
                ArrayList arrayList = (ArrayList) obj;
                uz0 uz0Var = (uz0) obj2;
                while (i < arrayList.size()) {
                    if (((sz0) arrayList.get(i)).a == uz0Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                vz0Var.invalidate();
                return;
            case 4:
                w11 w11Var = (w11) obj3;
                m11 m11Var = (m11) obj;
                u11 u11Var = (u11) obj2;
                if (w11Var.d.get(Long.valueOf(m11Var.a)) == m11Var && m11Var.k.get(u11Var.a) == u11Var && u11Var.i == null && w11Var.c == 2) {
                    w11Var.r(m11Var, u11Var);
                    return;
                }
                return;
            case 5:
                g61 g61Var = (g61) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj2;
                if (tL_error2 != null) {
                    g61Var.f.b(false);
                    d51.e0(tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_boolFalse) {
                    g61Var.f.b(false);
                    cyb.v(null, 2131743401, d51.b0(g61Var), null);
                    return;
                } else {
                    if (g61Var.I != null) {
                        g61Var.getMessagesController().f3(g61Var.getUserConfig().f(), 0, true, null);
                    }
                    g61Var.finishFragment();
                    return;
                }
            case 6:
                r61 r61Var = (r61) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj2;
                ArrayList arrayList2 = r61Var.b;
                if (!(((TLObject) obj) instanceof TLRPC.TL_boolTrue)) {
                    pj4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(tL_businessChatLink)) {
                    arrayList2.remove(tL_businessChatLink);
                    v18.f(r61Var.a).k(128, new Object[0]);
                }
                r61Var.f();
                return;
            case 7:
                r61 r61Var2 = (r61) obj3;
                TL_account.deleteBusinessChatLink deletebusinesschatlink = new TL_account.deleteBusinessChatLink();
                deletebusinesschatlink.slug = (String) obj;
                ConnectionsManager.getInstance(r61Var2.a).sendRequest(deletebusinesschatlink, new lm(r61Var2, (TL_account.TL_businessChatLink) obj2, (byte) 8));
                return;
            case 8:
                c91 c91Var = (c91) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ee eeVar = (ee) obj2;
                while (i < arrayList3.size()) {
                    ((f91) arrayList3.get(i)).a.delete();
                    i++;
                }
                cm.f3(new m21(c91Var, eeVar, b3));
                return;
            case 9:
                e91 e91Var = (e91) obj3;
                Pair pair = (Pair) obj;
                yvc yvcVar = (yvc) obj2;
                HashMap hashMap = e91Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    e91Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = e91Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(yvcVar);
                return;
            case 10:
                aa1 aa1Var = (aa1) obj3;
                f91 f91Var = (f91) obj;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj2;
                String str5 = "";
                try {
                    try {
                        mediaMetadataRetriever = new MediaMetadataRetriever();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        try {
                            mediaMetadataRetriever.setDataSource(aa1Var.getContext(), Uri.fromFile(f91Var.a));
                            str2 = mediaMetadataRetriever.extractMetadata(7);
                        } catch (Exception e2) {
                            e = e2;
                            str = "";
                        }
                        try {
                            str5 = mediaMetadataRetriever.extractMetadata(2);
                            try {
                                mediaMetadataRetriever.release();
                            } catch (Throwable unused4) {
                            }
                        } catch (Exception e3) {
                            e = e3;
                            str = str2;
                            mediaMetadataRetriever2 = mediaMetadataRetriever;
                            pj4.g(e, true);
                            if (mediaMetadataRetriever2 != null) {
                                try {
                                    mediaMetadataRetriever2.release();
                                } catch (Throwable unused5) {
                                }
                            }
                            str2 = str;
                            cm.f3(new nm7((Object) aa1Var, (Object) f91Var, (Object) tL_documentAttributeAudio, (Object) str2, (Object) str5, (byte) 11));
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        mediaMetadataRetriever2 = mediaMetadataRetriever;
                        if (mediaMetadataRetriever2 == null) {
                            throw th;
                        }
                        try {
                            mediaMetadataRetriever2.release();
                            throw th;
                        } catch (Throwable unused6) {
                            throw th;
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    str = "";
                }
                cm.f3(new nm7((Object) aa1Var, (Object) f91Var, (Object) tL_documentAttributeAudio, (Object) str2, (Object) str5, (byte) 11));
                return;
            case 11:
                ((ka1) obj3).b.y.finishFragment();
                ((zw1) obj).p8(((na1) obj2).h);
                return;
            case 12:
                ((nb1) obj3).n0((TLObject) obj2, (TLRPC.TL_error) obj);
                return;
            case 13:
                cm.g(((String[]) obj3)[0]);
                new d51(((jz0) obj).H, (f6c) obj2).i(on6.M0(2131748603, null)).j();
                return;
            case 14:
                ((ch1) obj3).p0((ee) obj, (TLRPC.User) obj2);
                return;
            case 15:
                ((ci1) obj3).c1((TLObject) obj2, (TLRPC.TL_error) obj);
                return;
            case 16:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                cm.g(connectedbotstarref.url);
                d51.b0((ti1) obj3).I(R.raw.copy, on6.M0(2131754318, null), cm.V2(on6.a0(null, null, 2131754319, fc.R0(connectedbotstarref.commission_permille), muc.r((TLRPC.User) obj2)))).j();
                return;
            case 17:
                ((ti1) obj3).N0((TLObject) obj, (ee) obj2);
                return;
            case 18:
                TLObject tLObject2 = (TLObject) obj;
                i6c i6cVar = (i6c) obj2;
                HashMap hashMap3 = ((ak1) obj3).x;
                if (!(tLObject2 instanceof TLRPC.TL_wallPaper)) {
                    i6cVar.f = true;
                    return;
                }
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject2;
                String s = kj4.s(null, wallPaper.document);
                if (hashMap3.containsKey(s)) {
                    return;
                }
                hashMap3.put(s, i6cVar);
                kj4.H(i6cVar.I).Z(wallPaper.document, wallPaper, 1, 1);
                return;
            case 19:
                mk1 mk1Var = (mk1) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                if (((TLRPC.TL_error) obj) == null) {
                    mk1Var.g0 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvites) tLObject3).invites.get(0);
                }
                mk1Var.f0 = false;
                gh6 gh6Var = mk1Var.T;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = mk1Var.g0;
                gh6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
                return;
            case 20:
                ((njb) obj3).showDialog(rl1.J((f6c) obj2, (Activity) obj, false));
                return;
            case 21:
                rl1 rl1Var = (rl1) obj3;
                TLObject tLObject4 = (TLObject) obj;
                Activity activity = (Activity) obj2;
                if (tLObject4 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    l21.u(activity, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject4).url);
                }
                cm.g3(new vk1(rl1Var, b2), 1000L);
                return;
            case 22:
                ((zw1) obj3).V9((TLRPC.User) obj, (TLRPC.EmojiStatus) obj2);
                return;
            case 23:
                ug7 ug7Var = (ug7) obj;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                b22 b22Var = ((zw1) obj3).f4;
                if (b22Var != null) {
                    if (characterStyle instanceof grc) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof hw4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    b22Var.b(ug7Var, url);
                    return;
                }
                return;
            case 24:
                cm.f3(new bl1((ew0) obj2, ((zw1) obj3).getMessagesStorage().i0(((TLRPC.TL_contact) obj).user_id), b3));
                return;
            case 25:
                zw1 zw1Var = (zw1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj;
                ek.Q(zw1Var.getParentActivity(), suggestedPost != null ? suggestedPost.schedule_date : 0L, new df((Object) zw1Var, (Object) suggestedPost, obj2, (byte) 13), zw1Var.getResourceProvider(), 0).m1();
                return;
            case 26:
                ((zw1) obj3).u8((jk) obj, (Runnable) obj2);
                return;
            case 27:
                ((zw1) obj3).q9((TLObject) obj, (TLRPC.User) obj2);
                return;
            case 28:
                ((cba) obj).dismiss();
                ((zw1) obj3).presentFragment(ProfileActivity.i3(((TLRPC.User) obj2).id));
                return;
            default:
                zw1 zw1Var2 = (zw1) obj3;
                ((y56) obj2).v();
                jy7 jy7Var = new jy7(zw1Var2, zw1Var2.getParentActivity());
                jy7Var.C0((String) obj, false);
                jy7Var.show();
                return;
        }
    }

    public /* synthetic */ lx0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
