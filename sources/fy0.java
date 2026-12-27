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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fy0(qx1 qx1Var, w66 w66Var, String str) {
        this.a = (byte) 29;
        this.b = qx1Var;
        this.d = w66Var;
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
                                JSONArray b4 = p4h.b(str3);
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
                                    String optString = p4h.c(str3).optString("url");
                                    hy0Var.v("oauth_supported", hy0.x(1, "version"));
                                    if (TextUtils.isEmpty(optString)) {
                                        return;
                                    }
                                    z8d z8dVar = new z8d();
                                    z8dVar.url = optString;
                                    int i3 = z8dVar.flags;
                                    z8dVar.in_app_origin = originHost;
                                    z8dVar.flags = i3 | 12;
                                    ConnectionsManager.getInstance(hy0Var.Q).sendRequest(z8dVar, new rw0((Object) hy0Var, (Object) z8dVar, (Object) optString, (Object) originHost, (byte) 1), 2);
                                    return;
                                } catch (Exception e) {
                                    lk4.g(e, true);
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
                                JSONArray b5 = p4h.b(str3);
                                z = b5.optBoolean(0, true);
                                try {
                                    z2 = b5.optBoolean(1, true);
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                                z = true;
                            }
                            if (hy0Var.getParent() instanceof l52) {
                                l52 l52Var = (l52) hy0Var.getParent();
                                l52Var.S = z;
                                l52Var.T = z2;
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
                    new w51(nz0Var.u0, nz0Var.J).Z(tL_error).k(true);
                    return;
                }
                fz0 fz0Var = nz0Var.H;
                fz0Var.getClass();
                fz0Var.v("emoji_status_access_requested", hy0.x("cancelled", "status"));
                return;
            case 2:
                ((e) obj2).presentFragment((qx1) obj3);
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
                p21 p21Var = (p21) obj4;
                f21 f21Var = (f21) obj2;
                n21 n21Var = (n21) obj3;
                if (p21Var.d.get(Long.valueOf(f21Var.a)) == f21Var && f21Var.k.get(n21Var.a) == n21Var && n21Var.i == null && p21Var.c == 2) {
                    p21Var.r(f21Var, n21Var);
                    return;
                }
                return;
            case 5:
                z61 z61Var = (z61) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj3;
                if (tL_error2 != null) {
                    z61Var.f.b(false);
                    w51.e0(tL_error2);
                    return;
                } else if (tLObject instanceof TLRPC.TL_boolFalse) {
                    z61Var.f.b(false);
                    uwb.v(null, 2131743328, w51.b0(z61Var), null);
                    return;
                } else {
                    if (z61Var.I != null) {
                        z61Var.getMessagesController().k3(z61Var.getUserConfig().f(), 0, true, null);
                    }
                    z61Var.finishFragment();
                    return;
                }
            case 6:
                k71 k71Var = (k71) obj4;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj3;
                ArrayList arrayList2 = k71Var.b;
                if (!(((TLObject) obj2) instanceof TLRPC.TL_boolTrue)) {
                    lk4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(tL_businessChatLink)) {
                    arrayList2.remove(tL_businessChatLink);
                    q28.f(k71Var.a).k(128, new Object[0]);
                }
                k71Var.f();
                return;
            case 7:
                k71 k71Var2 = (k71) obj4;
                mqc mqcVar = new mqc();
                mqcVar.slug = (String) obj2;
                ConnectionsManager.getInstance(k71Var2.a).sendRequest(mqcVar, new jn(k71Var2, (TL_account.TL_businessChatLink) obj3, b3));
                return;
            case 8:
                w91 w91Var = (w91) obj4;
                ArrayList arrayList3 = (ArrayList) obj2;
                df dfVar = (df) obj3;
                while (i < arrayList3.size()) {
                    ((z91) arrayList3.get(i)).a.delete();
                    i++;
                }
                an.h3(new a31(w91Var, dfVar, c));
                return;
            case 9:
                y91 y91Var = (y91) obj4;
                Pair pair = (Pair) obj2;
                ege egeVar = (ege) obj3;
                HashMap hashMap = y91Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    y91Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = y91Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(egeVar);
                return;
            case 10:
                ta1 ta1Var = (ta1) obj4;
                z91 z91Var = (z91) obj2;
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
                                mediaMetadataRetriever.setDataSource(ta1Var.getContext(), Uri.fromFile(z91Var.a));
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
                                lk4.g(e, true);
                                if (mediaMetadataRetriever2 != null) {
                                    mediaMetadataRetriever2.release();
                                    obj = obj;
                                }
                                an.h3(new jn7((Object) ta1Var, (Object) z91Var, (Object) tL_documentAttributeAudio, obj, (Object) str4, (byte) 11));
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
                an.h3(new jn7((Object) ta1Var, (Object) z91Var, (Object) tL_documentAttributeAudio, obj, (Object) str4, (byte) 11));
                return;
            case 11:
                ((cb1) obj4).b.y.finishFragment();
                ((qx1) obj2).w8(((fb1) obj3).h);
                return;
            case 12:
                ((fc1) obj4).o0((TLObject) obj3, (TLRPC.TL_error) obj2);
                return;
            case 13:
                an.g(((String[]) obj4)[0]);
                new w51(((d01) obj2).H, (bqd) obj3).i(oo6.M0(2131748560, null)).j();
                return;
            case 14:
                ((th1) obj4).q0((df) obj2, (TLRPC.User) obj3);
                return;
            case 15:
                ((ti1) obj4).c1((TLObject) obj3, (TLRPC.TL_error) obj2);
                return;
            case 16:
                ((kj1) obj4).N0((TLObject) obj2, (df) obj3);
                return;
            case 17:
                c1c c1cVar = (c1c) obj2;
                an.g(c1cVar.url);
                w51.b0((kj1) obj4).I(R.raw.copy, oo6.M0(2131754318, null), an.X2(oo6.a0(null, null, 2131754319, fc.R0(c1cVar.commission_permille), nee.r((TLRPC.User) obj3)))).j();
                return;
            case 18:
                TLObject tLObject2 = (TLObject) obj2;
                eqd eqdVar = (eqd) obj3;
                HashMap hashMap3 = ((rk1) obj4).x;
                if (!(tLObject2 instanceof TLRPC.TL_wallPaper)) {
                    eqdVar.f = true;
                    return;
                }
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject2;
                String t = gk4.t(null, wallPaper.document);
                if (hashMap3.containsKey(t)) {
                    return;
                }
                hashMap3.put(t, eqdVar);
                gk4.I(eqdVar.I).a0(wallPaper.document, wallPaper, 1, 1);
                return;
            case 19:
                el1 el1Var = (el1) obj4;
                TLObject tLObject3 = (TLObject) obj3;
                if (((TLRPC.TL_error) obj2) == null) {
                    el1Var.g0 = ((mkc) tLObject3).invites.get(0);
                }
                el1Var.f0 = false;
                hi6 hi6Var = el1Var.T;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = el1Var.g0;
                hi6Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
                return;
            case 20:
                ((fkb) obj4).showDialog(im1.J((bqd) obj3, (Activity) obj2, false));
                return;
            case 21:
                im1 im1Var = (im1) obj4;
                TLObject tLObject4 = (TLObject) obj2;
                Activity activity = (Activity) obj3;
                if (tLObject4 instanceof tnc) {
                    f31.u(activity, ((tnc) tLObject4).url);
                }
                an.i3(new nl1(im1Var, b2), 1000L);
                return;
            case 22:
                ((qx1) obj4).ca((TLRPC.User) obj2, (TLRPC.EmojiStatus) obj3);
                return;
            case 23:
                hh7 hh7Var = (hh7) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                q22 q22Var = ((qx1) obj4).g4;
                if (q22Var != null) {
                    if (characterStyle instanceof gbe) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof ex4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    q22Var.b(hh7Var, url);
                    return;
                }
                return;
            case 24:
                an.h3(new wk1((yw0) obj3, ((qx1) obj4).getMessagesStorage().j0(((TLRPC.TL_contact) obj2).user_id), b3));
                return;
            case 25:
                qx1 qx1Var = (qx1) obj4;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                dl.Q(qx1Var.getParentActivity(), suggestedPost != null ? suggestedPost.schedule_date : 0L, new dg((Object) qx1Var, (Object) suggestedPost, obj3, (byte) 13), qx1Var.getResourceProvider(), 0).b1();
                return;
            case 26:
                ((qx1) obj4).B8((hl) obj2, (Runnable) obj3);
                return;
            case 27:
                ((qx1) obj4).x9((TLObject) obj2, (TLRPC.User) obj3);
                return;
            case 28:
                ((jba) obj2).dismiss();
                ((qx1) obj4).presentFragment(ProfileActivity.m3(((TLRPC.User) obj3).id));
                return;
            default:
                qx1 qx1Var2 = (qx1) obj4;
                ((w66) obj3).v();
                dz7 dz7Var = new dz7(qx1Var2, qx1Var2.getParentActivity());
                dz7Var.D0((String) obj2, false);
                dz7Var.show();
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
