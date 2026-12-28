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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fx0(yv1 yv1Var, g16 g16Var, String str) {
        this.a = (byte) 29;
        this.b = yv1Var;
        this.d = g16Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        Throwable th;
        String str;
        byte b = this.a;
        hqb hqbVar = hqb.b;
        Object obj = 7;
        char c = 7;
        MediaMetadataRetriever mediaMetadataRetriever = null;
        r4 = null;
        String url = null;
        mediaMetadataRetriever = null;
        boolean z2 = true;
        int i = 0;
        Object obj2 = this.c;
        Object obj3 = this.d;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj2;
                String str3 = (String) obj3;
                hx0 hx0Var = ((BotWebViewContainer$WebViewProxy) obj4).a;
                if (hx0Var != null) {
                    boolean z3 = hx0.U0;
                    if (hx0Var.s0 || hx0Var.c == null) {
                        return;
                    }
                    if (hx0Var.K0 != null && !TextUtils.equals(hx0Var.getOriginHost(), hx0Var.K0)) {
                        hx0Var.e("onWebEventReceived ignore " + str2);
                        return;
                    }
                    hx0Var.e("onWebEventReceived " + str2 + " " + str3);
                    str2.getClass();
                    switch (str2) {
                        case "actionBarColor":
                        case "navigationBarColor":
                            try {
                                JSONArray b2 = twh.b(str3);
                                boolean equals = TextUtils.equals(str2, "actionBarColor");
                                int argb = Color.argb((int) Math.round(b2.optDouble(3, 1.0d) * 255.0d), (int) Math.round(b2.optDouble(0)), (int) Math.round(b2.optDouble(1)), (int) Math.round(b2.optDouble(2)));
                                cx0 cx0Var = hx0Var.a;
                                if (cx0Var != null) {
                                    if (equals) {
                                        cx0Var.s = true;
                                        cx0Var.x = argb;
                                    } else {
                                        cx0Var.w = true;
                                        cx0Var.y = argb;
                                    }
                                    int i2 = cx0.c0;
                                    cx0Var.e();
                                }
                                hx0Var.c.W(argb, equals);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        case "oauth_request":
                            hx0Var.e("oauth_request " + str3);
                            if (hx0Var.a != null) {
                                String originHost = hx0Var.getOriginHost();
                                if (TextUtils.isEmpty(originHost)) {
                                    return;
                                }
                                try {
                                    String optString = twh.c(str3).optString("url");
                                    hx0Var.v("oauth_supported", hx0.x(1, "version"));
                                    if (TextUtils.isEmpty(optString)) {
                                        return;
                                    }
                                    h2e h2eVar = new h2e();
                                    h2eVar.url = optString;
                                    int i3 = h2eVar.flags;
                                    h2eVar.in_app_origin = originHost;
                                    h2eVar.flags = i3 | 12;
                                    ConnectionsManager.getInstance(hx0Var.Q).sendRequest(h2eVar, new rv0((Object) hx0Var, (Object) h2eVar, (Object) optString, (Object) originHost, (byte) 1), 2);
                                    return;
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                    return;
                                }
                            }
                            return;
                        case "siteName":
                            hx0Var.e("siteName " + str3);
                            cx0 cx0Var2 = hx0Var.a;
                            if (cx0Var2 != null) {
                                cx0Var2.r = str3;
                                cx0Var2.e();
                                return;
                            }
                            return;
                        case "allowScroll":
                            try {
                                JSONArray b3 = twh.b(str3);
                                z = b3.optBoolean(0, true);
                                try {
                                    z2 = b3.optBoolean(1, true);
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                                z = true;
                            }
                            if (hx0Var.getParent() instanceof o32) {
                                o32 o32Var = (o32) hx0Var.getParent();
                                o32Var.S = z;
                                o32Var.T = z2;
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
                boolean d = emb.d(hqbVar, (TLObject) obj2);
                ny0 ny0Var = ((iy0) obj4).d;
                if (!d) {
                    new u41(ny0Var.u0, ny0Var.J).Z(tL_error).k(true);
                    return;
                }
                fy0 fy0Var = ny0Var.H;
                fy0Var.getClass();
                fy0Var.v("emoji_status_access_requested", hx0.x("cancelled", "status"));
                return;
            case 2:
                ((e) obj2).presentFragment((yv1) obj3);
                ((oz0) obj4).c = false;
                return;
            case 3:
                oz0 oz0Var = (oz0) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                nz0 nz0Var = (nz0) obj3;
                while (i < arrayList.size()) {
                    if (((lz0) arrayList.get(i)).a == nz0Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                oz0Var.invalidate();
                return;
            case 4:
                o11 o11Var = (o11) obj4;
                e11 e11Var = (e11) obj2;
                m11 m11Var = (m11) obj3;
                if (o11Var.d.get(Long.valueOf(e11Var.a)) == e11Var && e11Var.k.get(m11Var.a) == m11Var && m11Var.i == null && o11Var.c == 2) {
                    o11Var.r(e11Var, m11Var);
                    return;
                }
                return;
            case 5:
                x51 x51Var = (x51) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj3;
                if (tL_error2 != null) {
                    x51Var.f.b(false);
                    u41.e0(tL_error2);
                    return;
                } else if (emb.d(hqb.a, tLObject)) {
                    x51Var.f.b(false);
                    emb.w(null, 2131743328, u41.b0(x51Var), null);
                    return;
                } else {
                    if (x51Var.I != null) {
                        x51Var.getMessagesController().k3(x51Var.getUserConfig().f(), 0, true, null);
                    }
                    x51Var.finishFragment();
                    return;
                }
            case 6:
                i61 i61Var = (i61) obj4;
                wrb wrbVar = (wrb) obj3;
                ArrayList arrayList2 = i61Var.b;
                if (!emb.d(hqbVar, (TLObject) obj2)) {
                    tg4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(wrbVar)) {
                    arrayList2.remove(wrbVar);
                    yv7.f(i61Var.a).k(128, new Object[0]);
                }
                i61Var.f();
                return;
            case 7:
                i61 i61Var2 = (i61) obj4;
                ekd ekdVar = new ekd();
                ekdVar.slug = (String) obj2;
                ConnectionsManager.getInstance(i61Var2.a).sendRequest(ekdVar, new wm(i61Var2, (wrb) obj3, (byte) 8));
                return;
            case 8:
                s81 s81Var = (s81) obj4;
                ArrayList arrayList3 = (ArrayList) obj2;
                ze zeVar = (ze) obj3;
                while (i < arrayList3.size()) {
                    ((v81) arrayList3.get(i)).a.delete();
                    i++;
                }
                nm.h3(new z11(s81Var, zeVar, c));
                return;
            case 9:
                u81 u81Var = (u81) obj4;
                Pair pair = (Pair) obj2;
                d8f d8fVar = (d8f) obj3;
                HashMap hashMap = u81Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    u81Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = u81Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(d8fVar);
                return;
            case 10:
                p91 p91Var = (p91) obj4;
                v81 v81Var = (v81) obj2;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj3;
                String str4 = "";
                try {
                    try {
                        try {
                            MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                            try {
                                try {
                                    mediaMetadataRetriever2.setDataSource(p91Var.getContext(), Uri.fromFile(v81Var.a));
                                    str = mediaMetadataRetriever2.extractMetadata(7);
                                } catch (Exception e2) {
                                    e = e2;
                                    str = "";
                                }
                                try {
                                    str4 = mediaMetadataRetriever2.extractMetadata(2);
                                    mediaMetadataRetriever2.release();
                                    obj = str;
                                } catch (Exception e3) {
                                    e = e3;
                                    mediaMetadataRetriever = mediaMetadataRetriever2;
                                    obj = str;
                                    tg4.g(e, true);
                                    if (mediaMetadataRetriever != null) {
                                        mediaMetadataRetriever.release();
                                        obj = obj;
                                    }
                                    nm.h3(new sg7((Object) p91Var, (Object) v81Var, (Object) tL_documentAttributeAudio, obj, (Object) str4, (byte) 11));
                                    return;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                mediaMetadataRetriever = mediaMetadataRetriever2;
                                if (mediaMetadataRetriever == null) {
                                    throw th;
                                }
                                try {
                                    mediaMetadataRetriever.release();
                                    throw th;
                                } catch (Throwable unused4) {
                                    throw th;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        obj = "";
                    }
                } catch (Throwable unused5) {
                }
                nm.h3(new sg7((Object) p91Var, (Object) v81Var, (Object) tL_documentAttributeAudio, obj, (Object) str4, (byte) 11));
                return;
            case 11:
                ((y91) obj4).b.y.finishFragment();
                ((yv1) obj2).w8(((ba1) obj3).h);
                return;
            case 12:
                ((za1) obj4).o0((TLObject) obj3, (TLRPC.TL_error) obj2);
                return;
            case 13:
                nm.g(((String[]) obj4)[0]);
                new u41(((dz0) obj2).H, (wie) obj3).i(ki6.M0(2131748560, null)).j();
                return;
            case 14:
                ((mg1) obj4).q0((ze) obj2, (qzc) obj3);
                return;
            case 15:
                ((jh1) obj4).c1((TLObject) obj3, (TLRPC.TL_error) obj2);
                return;
            case 16:
                qxb qxbVar = (qxb) obj2;
                nm.g(qxbVar.url);
                u41.b0((ai1) obj4).I(R.raw.copy, ki6.M0(2131754318, null), nm.X2(ki6.a0(null, null, 2131754319, dc.R0(qxbVar.commission_permille), n6f.r((qzc) obj3)))).j();
                return;
            case 17:
                ((ai1) obj4).N0((TLObject) obj2, (ze) obj3);
                return;
            case 18:
                TLObject tLObject2 = (TLObject) obj2;
                zie zieVar = (zie) obj3;
                HashMap hashMap3 = ((hj1) obj4).x;
                if (!(tLObject2 instanceof w1d)) {
                    zieVar.f = true;
                    return;
                }
                s1d s1dVar = (s1d) tLObject2;
                String t = og4.t(null, s1dVar.document);
                if (hashMap3.containsKey(t)) {
                    return;
                }
                hashMap3.put(t, zieVar);
                og4.I(zieVar.I).a0(s1dVar.document, s1dVar, 1, 1);
                return;
            case 19:
                uj1 uj1Var = (uj1) obj4;
                TLObject tLObject3 = (TLObject) obj3;
                if (((TLRPC.TL_error) obj2) == null) {
                    uj1Var.g0 = ((tbd) tLObject3).invites.get(0);
                }
                uj1Var.f0 = false;
                fc6 fc6Var = uj1Var.T;
                xzb xzbVar = uj1Var.g0;
                fc6Var.setLink(xzbVar != null ? xzbVar.link : null);
                return;
            case 20:
                ((z9b) obj4).showDialog(yk1.J((wie) obj3, (Activity) obj2, false));
                return;
            case 21:
                yk1 yk1Var = (yk1) obj4;
                TLObject tLObject4 = (TLObject) obj2;
                Activity activity = (Activity) obj3;
                if (tLObject4 instanceof dgd) {
                    e21.u(activity, ((dgd) tLObject4).url);
                }
                nm.i3(new dk1(yk1Var, (byte) 5), 1000L);
                return;
            case 22:
                ((yv1) obj4).ca((qzc) obj2, (TLRPC.EmojiStatus) obj3);
                return;
            case 23:
                xa7 xa7Var = (xa7) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                w02 w02Var = ((yv1) obj4).g4;
                if (w02Var != null) {
                    if (characterStyle instanceof k3f) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof gt4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    w02Var.b(xa7Var, url);
                    return;
                }
                return;
            case 24:
                nm.h3(new nj1((yv0) obj3, ((yv1) obj4).getMessagesStorage().j0(((rxb) obj2).user_id), (byte) 9));
                return;
            case 25:
                yv1 yv1Var = (yv1) obj4;
                gsc gscVar = (gsc) obj2;
                qk.Q(yv1Var.getParentActivity(), gscVar != null ? gscVar.schedule_date : 0L, new ag((Object) yv1Var, (Object) gscVar, obj3, (byte) 13), yv1Var.getResourceProvider(), 0).P();
                return;
            case 26:
                ((yv1) obj4).x9((TLObject) obj2, (qzc) obj3);
                return;
            case 27:
                ((yv1) obj4).B8((uk) obj2, (Runnable) obj3);
                return;
            case 28:
                ((q2a) obj2).dismiss();
                ((yv1) obj4).presentFragment(ProfileActivity.m3(((qzc) obj3).id));
                return;
            default:
                yv1 yv1Var2 = (yv1) obj4;
                ((g16) obj3).v();
                ls7 ls7Var = new ls7(yv1Var2, yv1Var2.getParentActivity());
                ls7Var.D0((String) obj2, false);
                ls7Var.show();
                return;
        }
    }

    public /* synthetic */ fx0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
