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
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class kw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kw0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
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
        psb psbVar = psb.b;
        Object obj = 7;
        char c = 7;
        MediaMetadataRetriever mediaMetadataRetriever = null;
        r4 = null;
        String url = null;
        mediaMetadataRetriever = null;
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
                    hx0 hx0Var = botWebViewContainer$BotWebViewProxy.a;
                    if (hx0Var != null) {
                        boolean z3 = hx0.U0;
                        hx0Var.C(botWebViewContainer$BotWebViewProxy, hx0Var.d(), str2, str3);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 1:
                String str4 = (String) obj3;
                String str5 = (String) obj2;
                hx0 hx0Var2 = ((BotWebViewContainer$WebViewProxy) obj4).a;
                if (hx0Var2 != null) {
                    boolean z4 = hx0.U0;
                    if (hx0Var2.s0 || hx0Var2.c == null) {
                        return;
                    }
                    if (hx0Var2.K0 != null && !TextUtils.equals(hx0Var2.getOriginHost(), hx0Var2.K0)) {
                        hx0Var2.e("onWebEventReceived ignore " + str4);
                        return;
                    }
                    hx0Var2.e("onWebEventReceived " + str4 + " " + str5);
                    str4.getClass();
                    switch (str4) {
                        case "actionBarColor":
                        case "navigationBarColor":
                            try {
                                JSONArray b2 = j0i.b(str5);
                                boolean equals = TextUtils.equals(str4, "actionBarColor");
                                int argb = Color.argb((int) Math.round(b2.optDouble(3, 1.0d) * 255.0d), (int) Math.round(b2.optDouble(0)), (int) Math.round(b2.optDouble(1)), (int) Math.round(b2.optDouble(2)));
                                dx0 dx0Var = hx0Var2.a;
                                if (dx0Var != null) {
                                    if (equals) {
                                        dx0Var.s = true;
                                        dx0Var.x = argb;
                                    } else {
                                        dx0Var.w = true;
                                        dx0Var.y = argb;
                                    }
                                    int i2 = dx0.c0;
                                    dx0Var.e();
                                }
                                hx0Var2.c.X(argb, equals);
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        case "oauth_request":
                            hx0Var2.e("oauth_request " + str5);
                            if (hx0Var2.a != null) {
                                String originHost = hx0Var2.getOriginHost();
                                if (TextUtils.isEmpty(originHost)) {
                                    return;
                                }
                                try {
                                    String optString = j0i.c(str5).optString("url");
                                    hx0Var2.v("oauth_supported", hx0.x(1, "version"));
                                    if (TextUtils.isEmpty(optString)) {
                                        return;
                                    }
                                    e5e e5eVar = new e5e();
                                    e5eVar.url = optString;
                                    int i3 = e5eVar.flags;
                                    e5eVar.in_app_origin = originHost;
                                    e5eVar.flags = i3 | 12;
                                    ConnectionsManager.getInstance(hx0Var2.Q).sendRequest(e5eVar, new rv0((Object) hx0Var2, (Object) e5eVar, (Object) optString, (Object) originHost, (byte) 1), 2);
                                    return;
                                } catch (Exception e2) {
                                    ug4.g(e2, true);
                                    return;
                                }
                            }
                            return;
                        case "siteName":
                            hx0Var2.e("siteName " + str5);
                            dx0 dx0Var2 = hx0Var2.a;
                            if (dx0Var2 != null) {
                                dx0Var2.r = str5;
                                dx0Var2.e();
                                return;
                            }
                            return;
                        case "allowScroll":
                            try {
                                JSONArray b3 = j0i.b(str5);
                                z = b3.optBoolean(0, true);
                                try {
                                    z2 = b3.optBoolean(1, true);
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                                z = true;
                            }
                            if (hx0Var2.getParent() instanceof p32) {
                                p32 p32Var = (p32) hx0Var2.getParent();
                                p32Var.S = z;
                                p32Var.T = z2;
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
                boolean d = mob.d(psbVar, (TLObject) obj3);
                ny0 ny0Var = ((iy0) obj4).d;
                if (!d) {
                    new v41(ny0Var.u0, ny0Var.J).Z(tL_error).k(true);
                    return;
                }
                fy0 fy0Var = ny0Var.H;
                fy0Var.getClass();
                fy0Var.v("emoji_status_access_requested", hx0.x("cancelled", "status"));
                return;
            case 3:
                ((e) obj3).presentFragment((yv1) obj2);
                ((oz0) obj4).c = false;
                return;
            case 4:
                oz0 oz0Var = (oz0) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                nz0 nz0Var = (nz0) obj2;
                while (i < arrayList.size()) {
                    if (((lz0) arrayList.get(i)).a == nz0Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                oz0Var.invalidate();
                return;
            case 5:
                p11 p11Var = (p11) obj4;
                f11 f11Var = (f11) obj3;
                n11 n11Var = (n11) obj2;
                if (p11Var.d.get(Long.valueOf(f11Var.a)) == f11Var && f11Var.k.get(n11Var.a) == n11Var && n11Var.i == null && p11Var.c == 2) {
                    p11Var.r(f11Var, n11Var);
                    return;
                }
                return;
            case 6:
                y51 y51Var = (y51) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                TLObject tLObject = (TLObject) obj2;
                if (tL_error2 != null) {
                    y51Var.f.b(false);
                    v41.e0(tL_error2);
                    return;
                } else if (mob.d(psb.a, tLObject)) {
                    y51Var.f.b(false);
                    mob.w(null, 2131743294, v41.b0(y51Var), null);
                    return;
                } else {
                    if (y51Var.I != null) {
                        y51Var.getMessagesController().i3(y51Var.getUserConfig().f(), 0, true, null);
                    }
                    y51Var.finishFragment();
                    return;
                }
            case 7:
                j61 j61Var = (j61) obj4;
                eub eubVar = (eub) obj2;
                ArrayList arrayList2 = j61Var.b;
                if (!mob.d(psbVar, (TLObject) obj3)) {
                    ug4.g(new RuntimeException("Unexpected response from server!"), true);
                    return;
                }
                if (arrayList2.contains(eubVar)) {
                    arrayList2.remove(eubVar);
                    ex7.f(j61Var.a).k(128, new Object[0]);
                }
                j61Var.f();
                return;
            case 8:
                j61 j61Var2 = (j61) obj4;
                zmd zmdVar = new zmd();
                zmdVar.slug = (String) obj3;
                ConnectionsManager.getInstance(j61Var2.a).sendRequest(zmdVar, new wm(j61Var2, (eub) obj2, (byte) 8));
                return;
            case 9:
                t81 t81Var = (t81) obj4;
                ArrayList arrayList3 = (ArrayList) obj3;
                ze zeVar = (ze) obj2;
                while (i < arrayList3.size()) {
                    ((w81) arrayList3.get(i)).a.delete();
                    i++;
                }
                nm.h3(new a21(t81Var, zeVar, c));
                return;
            case 10:
                v81 v81Var = (v81) obj4;
                Pair pair = (Pair) obj3;
                ubf ubfVar = (ubf) obj2;
                HashMap hashMap = v81Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    v81Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = v81Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(ubfVar);
                return;
            case 11:
                q91 q91Var = (q91) obj4;
                w81 w81Var = (w81) obj3;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj2;
                String str6 = "";
                try {
                    try {
                        try {
                            MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                            try {
                                try {
                                    mediaMetadataRetriever2.setDataSource(q91Var.getContext(), Uri.fromFile(w81Var.a));
                                    str = mediaMetadataRetriever2.extractMetadata(7);
                                    try {
                                        str6 = mediaMetadataRetriever2.extractMetadata(2);
                                        mediaMetadataRetriever2.release();
                                        obj = str;
                                    } catch (Exception e3) {
                                        e = e3;
                                        mediaMetadataRetriever = mediaMetadataRetriever2;
                                        obj = str;
                                        ug4.g(e, true);
                                        if (mediaMetadataRetriever != null) {
                                            mediaMetadataRetriever.release();
                                            obj = obj;
                                        }
                                        nm.h3(new yh7((Object) q91Var, (Object) w81Var, (Object) tL_documentAttributeAudio, obj, (Object) str6, (byte) 11));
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
                            } catch (Exception e4) {
                                e = e4;
                                str = "";
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        obj = "";
                    }
                } catch (Throwable unused5) {
                }
                nm.h3(new yh7((Object) q91Var, (Object) w81Var, (Object) tL_documentAttributeAudio, obj, (Object) str6, (byte) 11));
                return;
            case 12:
                ((z91) obj4).b.y.finishFragment();
                ((yv1) obj3).w8(((ca1) obj2).h);
                return;
            case 13:
                ((ab1) obj4).o0((TLObject) obj2, (TLRPC.TL_error) obj3);
                return;
            case 14:
                nm.g(((String[]) obj4)[0]);
                new v41(((dz0) obj3).H, (ule) obj2).i(fj6.M0(2131748557, null)).j();
                return;
            case 15:
                ((ng1) obj4).q0((ze) obj3, (k2d) obj2);
                return;
            case 16:
                ((kh1) obj4).c1((TLObject) obj2, (TLRPC.TL_error) obj3);
                return;
            case 17:
                yzb yzbVar = (yzb) obj3;
                nm.g(yzbVar.url);
                v41.b0((bi1) obj4).I(R.raw.copy, fj6.M0(2131754318, null), nm.X2(fj6.a0(null, null, 2131754319, dc.R0(yzbVar.commission_permille), faf.r((k2d) obj2)))).j();
                return;
            case 18:
                ((bi1) obj4).N0((TLObject) obj3, (ze) obj2);
                return;
            case 19:
                TLObject tLObject2 = (TLObject) obj3;
                xle xleVar = (xle) obj2;
                HashMap hashMap3 = ((ij1) obj4).x;
                if (!(tLObject2 instanceof q4d)) {
                    xleVar.f = true;
                    return;
                }
                m4d m4dVar = (m4d) tLObject2;
                String t = pg4.t(null, m4dVar.document);
                if (hashMap3.containsKey(t)) {
                    return;
                }
                hashMap3.put(t, xleVar);
                pg4.I(xleVar.I).a0(m4dVar.document, m4dVar, 1, 1);
                return;
            case 20:
                vj1 vj1Var = (vj1) obj4;
                TLObject tLObject3 = (TLObject) obj2;
                if (((TLRPC.TL_error) obj3) == null) {
                    vj1Var.g0 = ((ned) tLObject3).invites.get(0);
                }
                vj1Var.f0 = false;
                jc6 jc6Var = vj1Var.T;
                o2c o2cVar = vj1Var.g0;
                jc6Var.setLink(o2cVar != null ? o2cVar.link : null);
                return;
            case 21:
                ((sbb) obj4).showDialog(zk1.J((ule) obj2, (Activity) obj3, false));
                return;
            case 22:
                zk1 zk1Var = (zk1) obj4;
                TLObject tLObject4 = (TLObject) obj3;
                Activity activity = (Activity) obj2;
                if (tLObject4 instanceof xid) {
                    f21.u(activity, ((xid) tLObject4).url);
                }
                nm.i3(new ek1(zk1Var, (byte) 5), 1000L);
                return;
            case 23:
                ((yv1) obj4).ca((k2d) obj3, (TLRPC.EmojiStatus) obj2);
                return;
            case 24:
                dc7 dc7Var = (dc7) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                x02 x02Var = ((yv1) obj4).g4;
                if (x02Var != null) {
                    if (characterStyle instanceof c7f) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof ht4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    x02Var.b(dc7Var, url);
                    return;
                }
                return;
            case 25:
                nm.h3(new oj1((yv0) obj2, ((yv1) obj4).getMessagesStorage().k0(((zzb) obj3).user_id), (byte) 9));
                return;
            case 26:
                yv1 yv1Var = (yv1) obj4;
                zuc zucVar = (zuc) obj3;
                qk.Q(yv1Var.getParentActivity(), zucVar != null ? zucVar.schedule_date : 0L, new ag((Object) yv1Var, (Object) zucVar, obj2, (byte) 13), yv1Var.getResourceProvider(), 0).P();
                return;
            case 27:
                ((yv1) obj4).x9((TLObject) obj3, (k2d) obj2);
                return;
            case 28:
                ((yv1) obj4).B8((uk) obj3, (Runnable) obj2);
                return;
            default:
                ((l4a) obj3).dismiss();
                ((yv1) obj4).presentFragment(ProfileActivity.m3(((k2d) obj2).id));
                return;
        }
    }
}
