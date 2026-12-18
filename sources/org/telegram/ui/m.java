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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class m extends FrameLayout {
    public int H;
    public djd I;
    public boolean J;
    public String K;
    public String L;
    public boolean M;
    public float N;
    public yw O;
    public final /* synthetic */ o P;
    public int a;
    public final gx b;
    public final dy c;
    public final ug6 d;
    public final hx e;
    public final l f;
    public boolean h;
    public boolean n;
    public bx r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, Activity activity) {
        super(activity);
        this.P = oVar;
        int i = j6c.yl;
        final byte b = 0;
        this.x = j6c.v0(null, i, false);
        int v0 = j6c.v0(null, i, false);
        this.y = v0;
        this.H = v0;
        this.J = false;
        this.N = -1.0f;
        gx gxVar = new gx(this, activity);
        this.b = gxVar;
        gxVar.setClipToPadding(false);
        gxVar.setPadding(0, cm.M(56.0f), 0, 0);
        gxVar.setTopGlowOffset(cm.M(56.0f));
        ((pg3) gxVar.getItemAnimator()).C = false;
        final byte b2 = 1;
        dy dyVar = new dy(oVar, activity, oVar.O != null);
        this.c = dyVar;
        gxVar.setAdapter(dyVar);
        ug6 ug6Var = new ug6(1, false);
        this.d = ug6Var;
        gxVar.setLayoutManager(ug6Var);
        gxVar.setOnScrollListener(new x(this, (byte) 4));
        addView(gxVar, zdf.c(-1.0f, -1));
        hx hxVar = new hx(getContext());
        this.e = hxVar;
        hxVar.setShouldWaitWebViewScroll(true);
        hxVar.setFullSize(true);
        hxVar.setAllowFullSizeSwipe(true);
        l lVar = new l(this, getContext(), j6c.v0(null, j6c.X5, false));
        this.f = lVar;
        lVar.setOnCloseRequestedListener(new Runnable(this) { // from class: ex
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
                        o oVar2 = mVar.P;
                        LaunchActivity launchActivity = LaunchActivity.L1;
                        if (launchActivity != null) {
                            vz0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = vz0.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                uz0 uz0Var = (uz0) obj;
                                                if (uz0Var.J == oVar2) {
                                                    z = O.h(i2, uz0Var, true);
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
                        hx hxVar2 = mVar.e;
                        mVar.f.l(false, false);
                        bx bxVar = mVar.r;
                        if (bxVar != null) {
                            bxVar.a.setTranslationY(((hxVar2.getTopActionBarOffsetY() + (-hxVar2.getOffsetY())) - hxVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.P.d0();
                        break;
                }
            }
        });
        lVar.setWebViewProgressListener(new fx(this, b));
        lVar.setDelegate(new ix(this));
        lVar.setWebViewScrollListener(new y2a((Object) this, (byte) 6));
        hxVar.addView(lVar, zdf.c(-1.0f, -1));
        hxVar.setScrollEndListener(new Runnable(this) { // from class: ex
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
                        o oVar2 = mVar.P;
                        LaunchActivity launchActivity = LaunchActivity.L1;
                        if (launchActivity != null) {
                            vz0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = vz0.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                uz0 uz0Var = (uz0) obj;
                                                if (uz0Var.J == oVar2) {
                                                    z = O.h(i2, uz0Var, true);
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
                        hx hxVar2 = mVar.e;
                        mVar.f.l(false, false);
                        bx bxVar = mVar.r;
                        if (bxVar != null) {
                            bxVar.a.setTranslationY(((hxVar2.getTopActionBarOffsetY() + (-hxVar2.getOffsetY())) - hxVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.P.d0();
                        break;
                }
            }
        });
        hxVar.setDelegate(new l0(this, (byte) 20));
        final byte b3 = 2;
        hxVar.setScrollListener(new Runnable(this) { // from class: ex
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
                        o oVar2 = mVar.P;
                        LaunchActivity launchActivity = LaunchActivity.L1;
                        if (launchActivity != null) {
                            vz0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = vz0.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                uz0 uz0Var = (uz0) obj;
                                                if (uz0Var.J == oVar2) {
                                                    z = O.h(i2, uz0Var, true);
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
                        hx hxVar2 = mVar.e;
                        mVar.f.l(false, false);
                        bx bxVar = mVar.r;
                        if (bxVar != null) {
                            bxVar.a.setTranslationY(((hxVar2.getTopActionBarOffsetY() + (-hxVar2.getOffsetY())) - hxVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.P.d0();
                        break;
                }
            }
        });
        hxVar.setTopActionBarOffsetY(cm.M(56.0f) + cm.m);
        addView(hxVar, zdf.c(-1.0f, -1));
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
        int i = j6c.yl;
        this.x = j6c.v0(null, i, false);
        int v0 = j6c.v0(null, i, false);
        this.y = v0;
        this.H = v0;
        bx bxVar = this.r;
        if (bxVar != null) {
            bxVar.b(cm.B(v0) <= 0.721f, true);
            this.r.setBackgroundColor(this.y);
            bx bxVar2 = this.r;
            this.n = false;
            cm.W3(bxVar2, false, 1.0f, true, false);
        }
        dy dyVar = this.c;
        dyVar.I = null;
        dyVar.e.clear();
        dyVar.f.clear();
        dyVar.s.clear();
        dyVar.w.clear();
        dyVar.h.clear();
        dyVar.r.clear();
        dyVar.n.clear();
        dyVar.y.clear();
        dyVar.x.clear();
        dyVar.J = null;
        dyVar.f();
        invalidate();
    }

    public final boolean b() {
        return this.a == 0;
    }

    public final boolean c() {
        dy dyVar;
        TLRPC.WebPage webPage;
        TL_iv.Page page;
        return (e() || (dyVar = this.c) == null || (webPage = dyVar.I) == null || (page = webPage.cached_page) == null || page.local == null) ? false : true;
    }

    public final boolean d() {
        ix0 webView;
        String r;
        return e() && (webView = getWebView()) != null && (r = nx0.r(webView.getUrl())) != null && nx0.n(Uri.parse(r));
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
            rx rxVar = this.P.O;
            this.d.g1(rxVar != null ? 1 : 0, rxVar != null ? cm.M(32.0f) : 0);
        } else if (e()) {
            hx hxVar = this.e;
            hxVar.setSwipeOffsetY(hxVar.getTopActionBarOffsetY() + (-hxVar.getOffsetY()));
        }
    }

    public final void g(int i, boolean z) {
        o oVar = this.P;
        rx rxVar = oVar.O;
        if (z) {
            int s = j6c.s(j6c.v0(null, j6c.yl, false), i);
            this.x = s;
            if (this == oVar.y0[0]) {
                if (hwa.r0) {
                    oVar.l0.d(s, true);
                }
                if (rxVar != null) {
                    rxVar.u();
                }
            }
        } else {
            int s2 = j6c.s(-1, i);
            this.y = s2;
            if (this == oVar.y0[0]) {
                if (hwa.r0) {
                    oVar.l0.setMenuColors(s2);
                }
                if (rxVar != null) {
                    rxVar.u();
                }
            }
        }
        oVar.d0();
    }

    public int getActionBarColor() {
        return (e() && hwa.r0) ? this.x : j6c.v0(null, j6c.yl, false);
    }

    public dy getAdapter() {
        return this.c;
    }

    public int getBackgroundColor() {
        return (e() && hwa.r0) ? this.n ? j6c.v0(null, j6c.yl, false) : this.y : j6c.v0(null, j6c.yl, false);
    }

    public float getListTop() {
        int i;
        if (!b()) {
            if (e()) {
                return this.e.getTranslationY();
            }
            return 0.0f;
        }
        gx gxVar = this.b;
        float height = gxVar.getHeight();
        for (int i2 = 0; i2 < gxVar.getChildCount(); i2++) {
            View childAt = gxVar.getChildAt(i2);
            if (gxVar.getLayoutManager() == null) {
                i = 0;
            } else {
                gxVar.getLayoutManager().getClass();
                i = RecyclerView.X(childAt).f;
            }
            height = i == 2147483646 ? Math.min(height, childAt.getBottom()) : Math.min(height, childAt.getTop());
        }
        return height;
    }

    public bn9 getListView() {
        return this.b;
    }

    public float getProgress() {
        ix0 webView;
        rx rxVar = this.P.O;
        if (b()) {
            float f = this.N;
            if (f >= 0.0f) {
                return f;
            }
            ug6 ug6Var = this.d;
            int K0 = ug6Var.K0();
            if (ug6Var.m(K0) != null) {
                int[] iArr = this.c.N;
                gx gxVar = this.b;
                if (iArr != null) {
                    int i = K0 - 1;
                    return Utilities.l((((i < 0 || i >= iArr.length) ? 0 : iArr[i]) + ((K0 != 0 || rxVar == null) ? -r4.getTop() : 0)) / Math.max(1, r5.O - gxVar.getHeight()));
                }
                int M0 = ug6Var.M0();
                if (rxVar != null) {
                    if (K0 < 1) {
                        K0 = 1;
                    }
                    if (M0 < 1) {
                        M0 = 1;
                    }
                }
                int A = ug6Var.A() - 2;
                View m = M0 >= A ? ug6Var.m(A) : ug6Var.m(K0);
                if (m != null) {
                    float width = getWidth() / (r0 - 1);
                    float measuredHeight = m.getMeasuredHeight();
                    return ((K0 * width) + (M0 >= A ? (((A - K0) * width) * (gxVar.getMeasuredHeight() - m.getTop())) / measuredHeight : (1.0f - ((Math.min(0, m.getTop() - gxVar.getPaddingTop()) + measuredHeight) / measuredHeight)) * width)) / getWidth();
                }
            }
        } else if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getScrollProgress();
        }
        return 0.0f;
    }

    public String getSubtitle() {
        ix0 webView;
        vu vuVar;
        if (!e() || (webView = this.f.getWebView()) == null) {
            return "";
        }
        if (TextUtils.equals(this.K, webView.getUrl())) {
            return this.L;
        }
        try {
            String url = webView.getUrl();
            this.K = url;
            Uri parse = Uri.parse(nx0.r(url));
            String uri = (parse.getScheme() == null || !(parse.getScheme().equalsIgnoreCase("http") || parse.getScheme().equalsIgnoreCase("https"))) ? parse.toString() : parse.getSchemeSpecificPart();
            try {
                if (!d()) {
                    try {
                        Uri parse2 = Uri.parse(uri);
                        if (parse2.getHost() != null) {
                            parse = parse2;
                        }
                        String a = l21.a(parse.getHost());
                        String[] split = a.split("\\.");
                        if (split.length > 2 && (vuVar = this.P.l0) != null && pr5.h(a, vuVar.I) > cm.q.x - cm.M(162.0f)) {
                            a = split[split.length - 2] + '.' + split[split.length - 1];
                        }
                        uri = l21.x(parse, null, "", a, null);
                    } catch (Exception e) {
                        pj4.g(e, false);
                    }
                    uri = URLDecoder.decode(uri.replaceAll("\\+", "%2b"), "UTF-8");
                }
            } catch (Exception e2) {
                pj4.g(e2, true);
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
            this.L = uri;
            return uri;
        } catch (Exception unused) {
            return webView.getUrl();
        }
    }

    public String getTitle() {
        ix0 webView;
        TLRPC.WebPage webPage;
        if (b() && (webPage = this.c.I) != null) {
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

    public nx0 getWebContainer() {
        return this.f;
    }

    public ix0 getWebView() {
        l lVar = this.f;
        if (lVar != null) {
            return lVar.getWebView();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        bx bxVar;
        super.onAttachedToWindow();
        if (!this.n || (bxVar = this.r) == null) {
            return;
        }
        int i = j6c.yl;
        bxVar.b(cm.B(j6c.v0(null, i, false)) <= 0.721f, false);
        m7c.h(i, null, this.r);
    }

    public void setLastVisible(boolean z) {
        if (this.M != z) {
            this.M = z;
            this.f.setKeyboardFocusable(z);
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        o oVar = this.P;
        oVar.d0();
        if (oVar.j0.f) {
            oVar.k0.invalidate();
        }
        if (oVar.j0.e) {
            oVar.k0.invalidate();
            oVar.V((int) (((cm.M(56.0f) - oVar.j0.h) * (f / getMeasuredWidth())) + oVar.j0.h));
        }
        rx rxVar = oVar.O;
        if (rxVar != null) {
            rxVar.A();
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

    public void setWeb(yw ywVar) {
        yw ywVar2 = this.O;
        if (ywVar2 != ywVar) {
            if (ywVar2 != null) {
                ywVar2.c(this);
            }
            this.O = ywVar;
            if (ywVar != null) {
                ix0 ix0Var = ywVar.b;
                l lVar = this.f;
                if (ix0Var != null) {
                    ix0Var.onResume();
                    lVar.L(ztc.w0, ywVar.b, ywVar.d, ywVar.x, false);
                    g(ywVar.q, true);
                    g(ywVar.r, false);
                } else {
                    String str = ywVar.x;
                    if (str != null) {
                        lVar.q(ztc.w0, str, false);
                    }
                }
            }
            djd djdVar = this.I;
            if (djdVar != null) {
                djdVar.a();
                djd djdVar2 = this.I;
                TLRPC.TL_webPage tL_webPage = djdVar2.j;
                if (tL_webPage != null) {
                    fjd.o(tL_webPage);
                    djdVar2.j = null;
                }
                this.I = null;
            }
        }
    }
}
