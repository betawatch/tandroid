package org.telegram.ui;

import android.app.Activity;
import android.graphics.Canvas;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class m extends FrameLayout {
    public int E;
    public u8d F;
    public boolean G;
    public String H;
    public String I;
    public boolean J;
    public float K;
    public ww L;
    public final /* synthetic */ o M;
    public int a;
    public final ex b;
    public final ay c;
    public final ob6 d;
    public final fx e;
    public final l f;
    public boolean h;
    public boolean n;
    public zw r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, Activity activity) {
        super(activity);
        this.M = oVar;
        int i = eyb.yl;
        final byte b = 0;
        this.x = eyb.v0(null, i, false);
        int v0 = eyb.v0(null, i, false);
        this.y = v0;
        this.E = v0;
        this.G = false;
        this.K = -1.0f;
        ex exVar = new ex(this, activity);
        this.b = exVar;
        exVar.setClipToPadding(false);
        exVar.setPadding(0, bm.M(56.0f), 0, 0);
        exVar.setTopGlowOffset(bm.M(56.0f));
        ((ve3) exVar.getItemAnimator()).C = false;
        final byte b2 = 1;
        ay ayVar = new ay(oVar, activity, oVar.L != null);
        this.c = ayVar;
        exVar.setAdapter(ayVar);
        ob6 ob6Var = new ob6(1, false);
        this.d = ob6Var;
        exVar.setLayoutManager(ob6Var);
        exVar.setOnScrollListener(new y(this, (byte) 4));
        addView(exVar, j3f.c(-1.0f, -1));
        fx fxVar = new fx(getContext());
        this.e = fxVar;
        fxVar.setShouldWaitWebViewScroll(true);
        fxVar.setFullSize(true);
        fxVar.setAllowFullSizeSwipe(true);
        l lVar = new l(this, getContext(), eyb.v0(null, eyb.X5, false));
        this.f = lVar;
        lVar.setOnCloseRequestedListener(new Runnable(this) { // from class: cx
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                boolean z = false;
                m mVar = this.b;
                switch (b3) {
                    case 0:
                        o oVar2 = mVar.M;
                        LaunchActivity launchActivity = LaunchActivity.I1;
                        if (launchActivity != null) {
                            hz0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = hz0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                gz0 gz0Var = (gz0) obj;
                                                if (gz0Var.J == oVar2) {
                                                    z = O.h(i2, gz0Var, true);
                                                }
                                            }
                                        }
                                        i2++;
                                    }
                                }
                                if (z) {
                                }
                            }
                            oVar2.l(true, true);
                            break;
                        }
                        break;
                    case 1:
                        mVar.f.l(true, false);
                        break;
                    default:
                        fx fxVar2 = mVar.e;
                        mVar.f.l(false, false);
                        zw zwVar = mVar.r;
                        if (zwVar != null) {
                            zwVar.a.setTranslationY(((fxVar2.getTopActionBarOffsetY() + (-fxVar2.getOffsetY())) - fxVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        break;
                }
            }
        });
        lVar.setWebViewProgressListener(new dx(this, b));
        lVar.setDelegate(new gx(this));
        lVar.setWebViewScrollListener(new zv9((Object) this, (byte) 6));
        fxVar.addView(lVar, j3f.c(-1.0f, -1));
        fxVar.setScrollEndListener(new Runnable(this) { // from class: cx
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                boolean z = false;
                m mVar = this.b;
                switch (b3) {
                    case 0:
                        o oVar2 = mVar.M;
                        LaunchActivity launchActivity = LaunchActivity.I1;
                        if (launchActivity != null) {
                            hz0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = hz0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                gz0 gz0Var = (gz0) obj;
                                                if (gz0Var.J == oVar2) {
                                                    z = O.h(i2, gz0Var, true);
                                                }
                                            }
                                        }
                                        i2++;
                                    }
                                }
                                if (z) {
                                }
                            }
                            oVar2.l(true, true);
                            break;
                        }
                        break;
                    case 1:
                        mVar.f.l(true, false);
                        break;
                    default:
                        fx fxVar2 = mVar.e;
                        mVar.f.l(false, false);
                        zw zwVar = mVar.r;
                        if (zwVar != null) {
                            zwVar.a.setTranslationY(((fxVar2.getTopActionBarOffsetY() + (-fxVar2.getOffsetY())) - fxVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        break;
                }
            }
        });
        fxVar.setDelegate(new m0(this, (byte) 20));
        final byte b3 = 2;
        fxVar.setScrollListener(new Runnable(this) { // from class: cx
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                boolean z = false;
                m mVar = this.b;
                switch (b32) {
                    case 0:
                        o oVar2 = mVar.M;
                        LaunchActivity launchActivity = LaunchActivity.I1;
                        if (launchActivity != null) {
                            hz0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = hz0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                gz0 gz0Var = (gz0) obj;
                                                if (gz0Var.J == oVar2) {
                                                    z = O.h(i2, gz0Var, true);
                                                }
                                            }
                                        }
                                        i2++;
                                    }
                                }
                                if (z) {
                                }
                            }
                            oVar2.l(true, true);
                            break;
                        }
                        break;
                    case 1:
                        mVar.f.l(true, false);
                        break;
                    default:
                        fx fxVar2 = mVar.e;
                        mVar.f.l(false, false);
                        zw zwVar = mVar.r;
                        if (zwVar != null) {
                            zwVar.a.setTranslationY(((fxVar2.getTopActionBarOffsetY() + (-fxVar2.getOffsetY())) - fxVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        break;
                }
            }
        });
        fxVar.setTopActionBarOffsetY(bm.M(56.0f) + bm.m);
        addView(fxVar, j3f.c(-1.0f, -1));
        a();
        setType(0);
    }

    public final void a() {
        this.s = false;
        this.w = false;
        setWeb(null);
        l lVar = this.f;
        lVar.f();
        lVar.a = null;
        int i = eyb.yl;
        this.x = eyb.v0(null, i, false);
        int v0 = eyb.v0(null, i, false);
        this.y = v0;
        this.E = v0;
        zw zwVar = this.r;
        if (zwVar != null) {
            zwVar.b(bm.B(v0) <= 0.721f, true);
            this.r.setBackgroundColor(this.y);
            zw zwVar2 = this.r;
            this.n = false;
            bm.W3(zwVar2, false, 1.0f, true, false);
        }
        ay ayVar = this.c;
        ayVar.F = null;
        ayVar.e.clear();
        ayVar.f.clear();
        ayVar.s.clear();
        ayVar.w.clear();
        ayVar.h.clear();
        ayVar.r.clear();
        ayVar.n.clear();
        ayVar.y.clear();
        ayVar.x.clear();
        ayVar.G = null;
        ayVar.f();
        invalidate();
    }

    public final boolean b() {
        return this.a == 0;
    }

    public final boolean c() {
        ay ayVar;
        TLRPC.WebPage webPage;
        TL_iv.Page page;
        return (e() || (ayVar = this.c) == null || (webPage = ayVar.F) == null || (page = webPage.cached_page) == null || page.local == null) ? false : true;
    }

    public final boolean d() {
        uw0 webView;
        String r;
        return e() && (webView = getWebView()) != null && (r = zw0.r(webView.getUrl())) != null && zw0.n(Uri.parse(r));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public final boolean e() {
        return this.a == 1;
    }

    public final void f() {
        if (b()) {
            px pxVar = this.M.L;
            this.d.g1(pxVar != null ? 1 : 0, pxVar != null ? bm.M(32.0f) : 0);
        } else if (e()) {
            fx fxVar = this.e;
            fxVar.setSwipeOffsetY(fxVar.getTopActionBarOffsetY() + (-fxVar.getOffsetY()));
        }
    }

    public final void g(int i, boolean z) {
        o oVar = this.M;
        px pxVar = oVar.L;
        if (z) {
            int s = eyb.s(eyb.v0(null, eyb.yl, false), i);
            this.x = s;
            if (this == oVar.v0[0]) {
                if (hoa.r0) {
                    oVar.i0.d(s, true);
                }
                if (pxVar != null) {
                    pxVar.u();
                }
            }
        } else {
            int s2 = eyb.s(-1, i);
            this.y = s2;
            if (this == oVar.v0[0]) {
                if (hoa.r0) {
                    oVar.i0.setMenuColors(s2);
                }
                if (pxVar != null) {
                    pxVar.u();
                }
            }
        }
        oVar.d0();
    }

    public int getActionBarColor() {
        return (e() && hoa.r0) ? this.x : eyb.v0(null, eyb.yl, false);
    }

    public ay getAdapter() {
        return this.c;
    }

    public int getBackgroundColor() {
        return (e() && hoa.r0) ? this.n ? eyb.v0(null, eyb.yl, false) : this.y : eyb.v0(null, eyb.yl, false);
    }

    public float getListTop() {
        int i;
        if (!b()) {
            if (e()) {
                return this.e.getTranslationY();
            }
            return 0.0f;
        }
        ex exVar = this.b;
        float height = exVar.getHeight();
        for (int i2 = 0; i2 < exVar.getChildCount(); i2++) {
            View childAt = exVar.getChildAt(i2);
            if (exVar.getLayoutManager() == null) {
                i = 0;
            } else {
                exVar.getLayoutManager().getClass();
                i = RecyclerView.W(childAt).f;
            }
            height = i == 2147483646 ? Math.min(height, childAt.getBottom()) : Math.min(height, childAt.getTop());
        }
        return height;
    }

    public eg9 getListView() {
        return this.b;
    }

    public float getProgress() {
        uw0 webView;
        px pxVar = this.M.L;
        if (b()) {
            float f = this.K;
            if (f >= 0.0f) {
                return f;
            }
            ob6 ob6Var = this.d;
            int K0 = ob6Var.K0();
            if (ob6Var.m(K0) != null) {
                int[] iArr = this.c.K;
                ex exVar = this.b;
                if (iArr != null) {
                    int i = K0 - 1;
                    return Utilities.l((((i < 0 || i >= iArr.length) ? 0 : iArr[i]) + ((K0 != 0 || pxVar == null) ? -r4.getTop() : 0)) / Math.max(1, r5.L - exVar.getHeight()));
                }
                int M0 = ob6Var.M0();
                if (pxVar != null) {
                    if (K0 < 1) {
                        K0 = 1;
                    }
                    if (M0 < 1) {
                        M0 = 1;
                    }
                }
                int A = ob6Var.A() - 2;
                View m = M0 >= A ? ob6Var.m(A) : ob6Var.m(K0);
                if (m != null) {
                    float width = getWidth() / (r0 - 1);
                    float measuredHeight = m.getMeasuredHeight();
                    return ((K0 * width) + (M0 >= A ? (((A - K0) * width) * (exVar.getMeasuredHeight() - m.getTop())) / measuredHeight : (1.0f - ((Math.min(0, m.getTop() - exVar.getPaddingTop()) + measuredHeight) / measuredHeight)) * width)) / getWidth();
                }
            }
        } else if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getScrollProgress();
        }
        return 0.0f;
    }

    public String getSubtitle() {
        uw0 webView;
        tu tuVar;
        if (!e() || (webView = this.f.getWebView()) == null) {
            return "";
        }
        if (TextUtils.equals(this.H, webView.getUrl())) {
            return this.I;
        }
        try {
            String url = webView.getUrl();
            this.H = url;
            Uri parse = Uri.parse(zw0.r(url));
            String uri = (parse.getScheme() == null || !(parse.getScheme().equalsIgnoreCase("http") || parse.getScheme().equalsIgnoreCase("https"))) ? parse.toString() : parse.getSchemeSpecificPart();
            try {
                if (!d()) {
                    try {
                        Uri parse2 = Uri.parse(uri);
                        if (parse2.getHost() != null) {
                            parse = parse2;
                        }
                        String a = v11.a(parse.getHost());
                        String[] split = a.split("\\.");
                        if (split.length > 2 && (tuVar = this.M.i0) != null && vm5.h(a, tuVar.F) > bm.q.x - bm.M(162.0f)) {
                            a = split[split.length - 2] + '.' + split[split.length - 1];
                        }
                        uri = v11.x(parse, null, "", a, null);
                    } catch (Exception e) {
                        cg4.g(e, false);
                    }
                    uri = URLDecoder.decode(uri.replaceAll("\\+", "%2b"), "UTF-8");
                }
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
            if (uri.startsWith("//")) {
                uri = uri.substring(2);
            }
            if (uri.startsWith("www.")) {
                uri = uri.substring(4);
            }
            if (uri.endsWith("/")) {
                uri = uri.substring(0, uri.length() - 1);
            }
            int indexOf = uri.indexOf("#");
            if (indexOf >= 0) {
                uri = uri.substring(0, indexOf);
            }
            this.I = uri;
            return uri;
        } catch (Exception unused) {
            return webView.getUrl();
        }
    }

    public String getTitle() {
        uw0 webView;
        TLRPC.WebPage webPage;
        if (b() && (webPage = this.c.F) != null) {
            String str = webPage.site_name;
            if (str != null) {
                return str;
            }
            String str2 = webPage.title;
            if (str2 != null) {
                return str2;
            }
        }
        return (!e() || (webView = this.f.getWebView()) == null) ? "" : webView.getTitle();
    }

    public zw0 getWebContainer() {
        return this.f;
    }

    public uw0 getWebView() {
        l lVar = this.f;
        if (lVar != null) {
            return lVar.getWebView();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        zw zwVar;
        super.onAttachedToWindow();
        if (!this.n || (zwVar = this.r) == null) {
            return;
        }
        int i = eyb.yl;
        zwVar.b(bm.B(eyb.v0(null, i, false)) <= 0.721f, false);
        gzb.h(i, null, this.r);
    }

    public void setLastVisible(boolean z) {
        if (this.J != z) {
            this.J = z;
            this.f.setKeyboardFocusable(z);
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        o oVar = this.M;
        oVar.d0();
        if (oVar.g0.f) {
            oVar.h0.invalidate();
        }
        if (oVar.g0.e) {
            oVar.h0.invalidate();
            oVar.V((int) (((bm.M(56.0f) - oVar.g0.h) * (f / getMeasuredWidth())) + oVar.g0.h));
        }
        px pxVar = oVar.L;
        if (pxVar != null) {
            pxVar.A();
        }
    }

    public void setType(int i) {
        if (this.a != i) {
            a();
        }
        this.a = i;
        this.b.setVisibility(b() ? 0 : 8);
        this.e.setVisibility(e() ? 0 : 8);
    }

    public void setWeb(ww wwVar) {
        ww wwVar2 = this.L;
        if (wwVar2 != wwVar) {
            if (wwVar2 != null) {
                wwVar2.c(this);
            }
            this.L = wwVar;
            if (wwVar != null) {
                uw0 uw0Var = wwVar.b;
                l lVar = this.f;
                if (uw0Var != null) {
                    uw0Var.onResume();
                    lVar.L(glc.t0, wwVar.b, wwVar.d, wwVar.x, false);
                    g(wwVar.q, true);
                    g(wwVar.r, false);
                } else {
                    String str = wwVar.x;
                    if (str != null) {
                        lVar.q(glc.t0, str, false);
                    }
                }
            }
            u8d u8dVar = this.F;
            if (u8dVar != null) {
                u8dVar.a();
                u8d u8dVar2 = this.F;
                TLRPC.TL_webPage tL_webPage = u8dVar2.j;
                if (tL_webPage != null) {
                    w8d.o(tL_webPage);
                    u8dVar2.j = null;
                }
                this.F = null;
            }
        }
    }
}
