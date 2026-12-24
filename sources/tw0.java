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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tw0(zv1 zv1Var, g16 g16Var, String str) {
        this.a = (byte) 27;
        this.b = zv1Var;
        this.d = g16Var;
        this.c = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x03e4, code lost:
    
        if (r10.equals("allowScroll") == false) goto L183;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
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
        byte b3 = 12;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        r6 = null;
        String url = null;
        mediaMetadataRetriever2 = null;
        boolean z2 = true;
        int i = 0;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                vw0 vw0Var = ((BotWebViewContainer$WebViewProxy) obj4).a;
                if (vw0Var != null) {
                    boolean z3 = vw0.R0;
                    if (vw0Var.p0 || vw0Var.c == null) {
                        return;
                    }
                    if (vw0Var.H0 != null && !TextUtils.equals(vw0Var.getOriginHost(), vw0Var.H0)) {
                        vw0Var.e("onWebEventReceived ignore " + str2);
                        return;
                    }
                    vw0Var.e("onWebEventReceived " + str2 + " " + str3);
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
                                qw0 qw0Var = vw0Var.a;
                                if (qw0Var != null) {
                                    if (equals) {
                                        qw0Var.s = true;
                                        qw0Var.x = argb;
                                    } else {
                                        qw0Var.w = true;
                                        qw0Var.y = argb;
                                    }
                                    int i2 = qw0.W;
                                    qw0Var.e();
                                }
                                vw0Var.c.o(argb, equals);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        case 2:
                            vw0Var.e("oauth_request " + str3);
                            if (vw0Var.a != null) {
                                String originHost = vw0Var.getOriginHost();
                                if (TextUtils.isEmpty(originHost)) {
                                    return;
                                }
                                try {
                                    String optString = new JSONObject(str3).optString("url");
                                    vw0Var.v("oauth_supported", vw0.x(1, "version"));
                                    if (TextUtils.isEmpty(optString)) {
                                        return;
                                    }
                                    TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = new TLMethod_messages_requestUrlAuth();
                                    tLMethod_messages_requestUrlAuth.url = optString;
                                    int i3 = tLMethod_messages_requestUrlAuth.flags;
                                    tLMethod_messages_requestUrlAuth.in_app_origin = originHost;
                                    tLMethod_messages_requestUrlAuth.flags = i3 | 12;
                                    ConnectionsManager.getInstance(vw0Var.N).sendRequest(tLMethod_messages_requestUrlAuth, new fv0((Object) vw0Var, (Object) tLMethod_messages_requestUrlAuth, (Object) optString, (Object) originHost, (byte) 1), 2);
                                    return;
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        case 3:
                            vw0Var.e("siteName " + str3);
                            qw0 qw0Var2 = vw0Var.a;
                            if (qw0Var2 != null) {
                                qw0Var2.r = str3;
                                qw0Var2.e();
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
                            if (vw0Var.getParent() instanceof o32) {
                                o32 o32Var = (o32) vw0Var.getParent();
                                o32Var.P = z;
                                o32Var.Q = z2;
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
                boolean z4 = ((TLObject) obj3) instanceof TLRPC.TL_boolTrue;
                by0 by0Var = ((wx0) obj4).d;
                if (!z4) {
                    new j41(by0Var.r0, by0Var.G).Z(tL_error).k(true);
                    return;
                }
                tx0 tx0Var = by0Var.E;
                tx0Var.getClass();
                tx0Var.v("emoji_status_access_requested", vw0.x("cancelled", "status"));
                return;
            case 2:
                ((e) obj3).presentFragment((zv1) obj2);
                ((dz0) obj4).c = false;
                return;
            case 3:
                dz0 dz0Var = (dz0) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                cz0 cz0Var = (cz0) obj2;
                while (i < arrayList.size()) {
                    if (((az0) arrayList.get(i)).a == cz0Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                dz0Var.invalidate();
                return;
            case 4:
                d11 d11Var = (d11) obj4;
                t01 t01Var = (t01) obj3;
                b11 b11Var = (b11) obj2;
                if (d11Var.d.get(Long.valueOf(t01Var.a)) == t01Var && t01Var.k.get(b11Var.a) == b11Var && b11Var.i == null && d11Var.c == 2) {
                    d11Var.r(t01Var, b11Var);
                    return;
                }
                return;
            case 5:
                m51 m51Var = (m51) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                TLObject tLObject = (TLObject) obj2;
                if (tL_error2 != null) {
                    m51Var.f.b(false);
                    j41.e0(tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_boolFalse) {
                    m51Var.f.b(false);
                    m0c.x(null, 2131743356, j41.b0(m51Var), null);
                    return;
                } else {
                    if (m51Var.F != null) {
                        m51Var.getMessagesController().h3(m51Var.getUserConfig().f(), 0, true, null);
                    }
                    m51Var.finishFragment();
                    return;
                }
            case 6:
                x51 x51Var = (x51) obj4;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj2;
                ArrayList arrayList2 = x51Var.b;
                if (!(((TLObject) obj3) instanceof TLRPC.TL_boolTrue)) {
                    zf4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(tL_businessChatLink)) {
                    arrayList2.remove(tL_businessChatLink);
                    xw7.f(x51Var.a).k(128, new Object[0]);
                }
                x51Var.f();
                return;
            case 7:
                x51 x51Var2 = (x51) obj4;
                TLMethod_account_deleteBusinessChatLink tLMethod_account_deleteBusinessChatLink = new TLMethod_account_deleteBusinessChatLink();
                tLMethod_account_deleteBusinessChatLink.slug = (String) obj3;
                ConnectionsManager.getInstance(x51Var2.a).sendRequest(tLMethod_account_deleteBusinessChatLink, new km(x51Var2, (TL_account.TL_businessChatLink) obj2, (byte) 8));
                return;
            case 8:
                i81 i81Var = (i81) obj4;
                ArrayList arrayList3 = (ArrayList) obj3;
                de deVar = (de) obj2;
                while (i < arrayList3.size()) {
                    ((l81) arrayList3.get(i)).a.delete();
                    i++;
                }
                bm.g3(new f41(i81Var, deVar, (byte) 5));
                return;
            case 9:
                k81 k81Var = (k81) obj4;
                Pair pair = (Pair) obj3;
                cqc cqcVar = (cqc) obj2;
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
                arrayList4.add(cqcVar);
                return;
            case 10:
                g91 g91Var = (g91) obj4;
                l81 l81Var = (l81) obj3;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj2;
                String str4 = "";
                try {
                    try {
                        try {
                            mediaMetadataRetriever = new MediaMetadataRetriever();
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            try {
                                mediaMetadataRetriever.setDataSource(g91Var.getContext(), Uri.fromFile(l81Var.a));
                                str = mediaMetadataRetriever.extractMetadata(7);
                            } catch (Exception e2) {
                                e = e2;
                                str = "";
                            }
                            try {
                                str4 = mediaMetadataRetriever.extractMetadata(2);
                                mediaMetadataRetriever.release();
                                obj = str;
                            } catch (Exception e3) {
                                e = e3;
                                mediaMetadataRetriever2 = mediaMetadataRetriever;
                                obj = str;
                                zf4.g(e, true);
                                if (mediaMetadataRetriever2 != null) {
                                    mediaMetadataRetriever2.release();
                                    obj = obj;
                                }
                                bm.g3(new di7((Object) g91Var, (Object) l81Var, (Object) tL_documentAttributeAudio, obj, (Object) str4, (byte) 11));
                                return;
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
                        obj = "";
                    }
                } catch (Throwable unused5) {
                }
                bm.g3(new di7((Object) g91Var, (Object) l81Var, (Object) tL_documentAttributeAudio, obj, (Object) str4, (byte) 11));
                return;
            case 11:
                ((q91) obj4).b.y.finishFragment();
                ((zv1) obj3).k8(((t91) obj2).h);
                return;
            case 12:
                ((ta1) obj4).g0((TLObject) obj2, (TLRPC.TL_error) obj3);
                return;
            case 13:
                bm.g(((String[]) obj4)[0]);
                new j41(((ry0) obj3).E, (k0c) obj2).i(wi6.M0(2131748590, null)).j();
                return;
            case 14:
                ((fg1) obj4).i0((de) obj3, (TLRPC.User) obj2);
                return;
            case 15:
                ((fh1) obj4).V0((TLObject) obj2, (TLRPC.TL_error) obj3);
                return;
            case 16:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj3;
                bm.g(connectedbotstarref.url);
                j41.b0((wh1) obj4).I(R.raw.copy, wi6.M0(2131754318, null), bm.W2(wi6.a0(null, null, 2131754319, fc.K0(connectedbotstarref.commission_permille), moc.r((TLRPC.User) obj2)))).j();
                return;
            case 17:
                ((wh1) obj4).G0((TLObject) obj3, (de) obj2);
                return;
            case 18:
                TLObject tLObject2 = (TLObject) obj3;
                o0c o0cVar = (o0c) obj2;
                HashMap hashMap3 = ((dj1) obj4).x;
                if (!(tLObject2 instanceof TLRPC.TL_wallPaper)) {
                    o0cVar.f = true;
                    return;
                }
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject2;
                String t = uf4.t(null, wallPaper.document);
                if (hashMap3.containsKey(t)) {
                    return;
                }
                hashMap3.put(t, o0cVar);
                uf4.I(o0cVar.F).a0(wallPaper.document, wallPaper, 1, 1);
                return;
            case 19:
                pj1 pj1Var = (pj1) obj4;
                TLObject tLObject3 = (TLObject) obj2;
                if (((TLRPC.TL_error) obj3) == null) {
                    pj1Var.d0 = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvites) tLObject3).invites.get(0);
                }
                pj1Var.c0 = false;
                oc6 oc6Var = pj1Var.Q;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = pj1Var.d0;
                oc6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
                return;
            case 20:
                ((pdb) obj4).showDialog(sk1.J((k0c) obj2, (Activity) obj3, false));
                return;
            case 21:
                sk1 sk1Var = (sk1) obj4;
                TLObject tLObject4 = (TLObject) obj3;
                Activity activity = (Activity) obj2;
                if (tLObject4 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    s11.u(activity, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject4).url);
                }
                bm.h3(new wj1(sk1Var, b2), 1000L);
                return;
            case 22:
                ((zv1) obj4).Q9((TLRPC.User) obj3, (TLRPC.EmojiStatus) obj2);
                return;
            case 23:
                fc7 fc7Var = (fc7) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                s02 s02Var = ((zv1) obj4).d4;
                if (s02Var != null) {
                    if (characterStyle instanceof flc) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof ls4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    s02Var.b(fc7Var, url);
                    return;
                }
                return;
            case 24:
                bm.g3(new ek1((mv0) obj2, ((zv1) obj4).getMessagesStorage().i0(((TLRPC.TL_contact) obj3).user_id), c));
                return;
            case 25:
                zv1 zv1Var = (zv1) obj4;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj3;
                dk.Q(zv1Var.getParentActivity(), suggestedPost != null ? suggestedPost.schedule_date : 0L, new cf(zv1Var, suggestedPost, (fc7) obj2, b3), zv1Var.getResourceProvider(), 0).i1();
                return;
            case 26:
                ((g5a) obj3).dismiss();
                ((zv1) obj4).presentFragment(ProfileActivity.d3(((TLRPC.User) obj2).id));
                return;
            case 27:
                zv1 zv1Var2 = (zv1) obj4;
                ((g16) obj2).v();
                jt7 jt7Var = new jt7(zv1Var2, zv1Var2.getParentActivity());
                jt7Var.D0((String) obj3, false);
                jt7Var.show();
                return;
            case 28:
                ((zv1) obj4).p8((ik) obj3, (Runnable) obj2);
                return;
            default:
                ((zv1) obj4).l9((TLObject) obj3, (TLRPC.User) obj2);
                return;
        }
    }

    public /* synthetic */ tw0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
