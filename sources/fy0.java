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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fy0(rx1 rx1Var, y66 y66Var, String str) {
        this.a = (byte) 29;
        this.b = rx1Var;
        this.d = y66Var;
        this.c = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x03e1, code lost:
    
        if (r9.equals("allowScroll") == false) goto L182;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        MediaMetadataRetriever mediaMetadataRetriever;
        String str;
        byte b = this.a;
        Object obj = 7;
        char c = 7;
        byte b2 = 4;
        byte b3 = 8;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        r6 = null;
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
                hy0 hy0Var = ((BotWebViewContainer$WebViewProxy) obj4).a;
                if (hy0Var != null) {
                    boolean z3 = hy0.U0;
                    if (hy0Var.s0 || hy0Var.c == null) {
                        return;
                    }
                    if (hy0Var.K0 != null && !TextUtils.equals(hy0Var.getOriginHost(), hy0Var.K0)) {
                        hy0Var.e("onWebEventReceived ignore " + str2);
                        return;
                    }
                    hy0Var.e("onWebEventReceived " + str2 + " " + str3);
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
                                JSONArray b4 = d6h.b(str3);
                                boolean equals = TextUtils.equals(str2, "actionBarColor");
                                int argb = Color.argb((int) Math.round(b4.optDouble(3, 1.0d) * 255.0d), (int) Math.round(b4.optDouble(0)), (int) Math.round(b4.optDouble(1)), (int) Math.round(b4.optDouble(2)));
                                cy0 cy0Var = hy0Var.a;
                                if (cy0Var != null) {
                                    if (equals) {
                                        cy0Var.s = true;
                                        cy0Var.x = argb;
                                    } else {
                                        cy0Var.w = true;
                                        cy0Var.y = argb;
                                    }
                                    int i2 = cy0.c0;
                                    cy0Var.e();
                                }
                                hy0Var.c.o(argb, equals);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        case 2:
                            hy0Var.e("oauth_request " + str3);
                            if (hy0Var.a != null) {
                                String originHost = hy0Var.getOriginHost();
                                if (TextUtils.isEmpty(originHost)) {
                                    return;
                                }
                                try {
                                    String optString = d6h.c(str3).optString("url");
                                    hy0Var.v("oauth_supported", hy0.x(1, "version"));
                                    if (TextUtils.isEmpty(optString)) {
                                        return;
                                    }
                                    jad jadVar = new jad();
                                    jadVar.url = optString;
                                    int i3 = jadVar.flags;
                                    jadVar.in_app_origin = originHost;
                                    jadVar.flags = i3 | 12;
                                    ConnectionsManager.getInstance(hy0Var.Q).sendRequest(jadVar, new rw0((Object) hy0Var, (Object) jadVar, (Object) optString, (Object) originHost, (byte) 1), 2);
                                    return;
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        case 3:
                            hy0Var.e("siteName " + str3);
                            cy0 cy0Var2 = hy0Var.a;
                            if (cy0Var2 != null) {
                                cy0Var2.r = str3;
                                cy0Var2.e();
                                return;
                            }
                            return;
                        case 4:
                            try {
                                JSONArray b5 = d6h.b(str3);
                                z = b5.optBoolean(0, true);
                                try {
                                    z2 = b5.optBoolean(1, true);
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                                z = true;
                            }
                            if (hy0Var.getParent() instanceof m52) {
                                m52 m52Var = (m52) hy0Var.getParent();
                                m52Var.S = z;
                                m52Var.T = z2;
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
                nz0 nz0Var = ((iz0) obj4).d;
                if (!z4) {
                    new x51(nz0Var.u0, nz0Var.J).Z(tL_error).k(true);
                    return;
                }
                fz0 fz0Var = nz0Var.H;
                fz0Var.getClass();
                fz0Var.v("emoji_status_access_requested", hy0.x("cancelled", "status"));
                return;
            case 2:
                ((e) obj2).presentFragment((rx1) obj3);
                ((p01) obj4).c = false;
                return;
            case 3:
                p01 p01Var = (p01) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                o01 o01Var = (o01) obj3;
                while (i < arrayList.size()) {
                    if (((m01) arrayList.get(i)).a == o01Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                p01Var.invalidate();
                return;
            case 4:
                q21 q21Var = (q21) obj4;
                g21 g21Var = (g21) obj2;
                o21 o21Var = (o21) obj3;
                if (q21Var.d.get(Long.valueOf(g21Var.a)) == g21Var && g21Var.k.get(o21Var.a) == o21Var && o21Var.i == null && q21Var.c == 2) {
                    q21Var.r(g21Var, o21Var);
                    return;
                }
                return;
            case 5:
                a71 a71Var = (a71) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj3;
                if (tL_error2 != null) {
                    a71Var.f.b(false);
                    x51.e0(tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_boolFalse) {
                    a71Var.f.b(false);
                    ayb.v(null, 2131743328, x51.b0(a71Var), null);
                    return;
                } else {
                    if (a71Var.I != null) {
                        a71Var.getMessagesController().k3(a71Var.getUserConfig().f(), 0, true, null);
                    }
                    a71Var.finishFragment();
                    return;
                }
            case 6:
                l71 l71Var = (l71) obj4;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj3;
                ArrayList arrayList2 = l71Var.b;
                if (!(((TLObject) obj2) instanceof TLRPC.TL_boolTrue)) {
                    mk4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(tL_businessChatLink)) {
                    arrayList2.remove(tL_businessChatLink);
                    e38.f(l71Var.a).k(128, new Object[0]);
                }
                l71Var.f();
                return;
            case 7:
                l71 l71Var2 = (l71) obj4;
                urc urcVar = new urc();
                urcVar.slug = (String) obj2;
                ConnectionsManager.getInstance(l71Var2.a).sendRequest(urcVar, new jn(l71Var2, (TL_account.TL_businessChatLink) obj3, b3));
                return;
            case 8:
                x91 x91Var = (x91) obj4;
                ArrayList arrayList3 = (ArrayList) obj2;
                df dfVar = (df) obj3;
                while (i < arrayList3.size()) {
                    ((aa1) arrayList3.get(i)).a.delete();
                    i++;
                }
                an.h3(new b31(x91Var, dfVar, c));
                return;
            case 9:
                z91 z91Var = (z91) obj4;
                Pair pair = (Pair) obj2;
                qhe qheVar = (qhe) obj3;
                HashMap hashMap = z91Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    z91Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = z91Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(qheVar);
                return;
            case 10:
                ua1 ua1Var = (ua1) obj4;
                aa1 aa1Var = (aa1) obj2;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj3;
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
                                mediaMetadataRetriever.setDataSource(ua1Var.getContext(), Uri.fromFile(aa1Var.a));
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
                                mk4.g(e, true);
                                if (mediaMetadataRetriever2 != null) {
                                    mediaMetadataRetriever2.release();
                                    obj = obj;
                                }
                                an.h3(new yn7((Object) ua1Var, (Object) aa1Var, (Object) tL_documentAttributeAudio, obj, (Object) str4, (byte) 11));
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
                an.h3(new yn7((Object) ua1Var, (Object) aa1Var, (Object) tL_documentAttributeAudio, obj, (Object) str4, (byte) 11));
                return;
            case 11:
                ((db1) obj4).b.y.finishFragment();
                ((rx1) obj2).w8(((gb1) obj3).h);
                return;
            case 12:
                ((gc1) obj4).o0((TLObject) obj3, (TLRPC.TL_error) obj2);
                return;
            case 13:
                an.g(((String[]) obj4)[0]);
                new x51(((d01) obj2).H, (krd) obj3).i(qo6.M0(2131748560, null)).j();
                return;
            case 14:
                ((uh1) obj4).q0((df) obj2, (TLRPC.User) obj3);
                return;
            case 15:
                ((ui1) obj4).c1((TLObject) obj3, (TLRPC.TL_error) obj2);
                return;
            case 16:
                ((lj1) obj4).N0((TLObject) obj2, (df) obj3);
                return;
            case 17:
                j2c j2cVar = (j2c) obj2;
                an.g(j2cVar.url);
                x51.b0((lj1) obj4).I(R.raw.copy, qo6.M0(2131754318, null), an.X2(qo6.a0(null, null, 2131754319, fc.R0(j2cVar.commission_permille), zfe.r((TLRPC.User) obj3)))).j();
                return;
            case 18:
                TLObject tLObject2 = (TLObject) obj2;
                nrd nrdVar = (nrd) obj3;
                HashMap hashMap3 = ((sk1) obj4).x;
                if (!(tLObject2 instanceof TLRPC.TL_wallPaper)) {
                    nrdVar.f = true;
                    return;
                }
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject2;
                String t = hk4.t(null, wallPaper.document);
                if (hashMap3.containsKey(t)) {
                    return;
                }
                hashMap3.put(t, nrdVar);
                hk4.I(nrdVar.I).a0(wallPaper.document, wallPaper, 1, 1);
                return;
            case 19:
                fl1 fl1Var = (fl1) obj4;
                TLObject tLObject3 = (TLObject) obj3;
                if (((TLRPC.TL_error) obj2) == null) {
                    fl1Var.g0 = ((ulc) tLObject3).invites.get(0);
                }
                fl1Var.f0 = false;
                ji6 ji6Var = fl1Var.T;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = fl1Var.g0;
                ji6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
                return;
            case 20:
                ((elb) obj4).showDialog(jm1.J((krd) obj3, (Activity) obj2, false));
                return;
            case 21:
                jm1 jm1Var = (jm1) obj4;
                TLObject tLObject4 = (TLObject) obj2;
                Activity activity = (Activity) obj3;
                if (tLObject4 instanceof bpc) {
                    g31.u(activity, ((bpc) tLObject4).url);
                }
                an.i3(new ol1(jm1Var, b2), 1000L);
                return;
            case 22:
                ((rx1) obj4).ca((TLRPC.User) obj2, (TLRPC.EmojiStatus) obj3);
                return;
            case 23:
                vh7 vh7Var = (vh7) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                r22 r22Var = ((rx1) obj4).g4;
                if (r22Var != null) {
                    if (characterStyle instanceof sce) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof fx4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    r22Var.b(vh7Var, url);
                    return;
                }
                return;
            case 24:
                an.h3(new xk1((yw0) obj3, ((rx1) obj4).getMessagesStorage().j0(((TLRPC.TL_contact) obj2).user_id), b3));
                return;
            case 25:
                rx1 rx1Var = (rx1) obj4;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                dl.Q(rx1Var.getParentActivity(), suggestedPost != null ? suggestedPost.schedule_date : 0L, new dg((Object) rx1Var, (Object) suggestedPost, obj3, (byte) 13), rx1Var.getResourceProvider(), 0).c1();
                return;
            case 26:
                ((rx1) obj4).B8((hl) obj2, (Runnable) obj3);
                return;
            case 27:
                ((rx1) obj4).x9((TLObject) obj2, (TLRPC.User) obj3);
                return;
            case 28:
                ((ica) obj2).dismiss();
                ((rx1) obj4).presentFragment(ProfileActivity.m3(((TLRPC.User) obj3).id));
                return;
            default:
                rx1 rx1Var2 = (rx1) obj4;
                ((y66) obj3).v();
                rz7 rz7Var = new rz7(rx1Var2, rx1Var2.getParentActivity());
                rz7Var.D0((String) obj2, false);
                rz7Var.show();
                return;
        }
    }

    public /* synthetic */ fy0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
