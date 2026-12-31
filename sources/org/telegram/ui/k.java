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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class k extends FrameLayout {
    public int H;
    public v6g I;
    public boolean J;
    public String K;
    public String L;
    public boolean M;
    public float N;
    public ex O;
    public final /* synthetic */ l P;
    public int a;
    public final mx b;
    public final iy c;
    public final l86 d;
    public final nx e;
    public final j f;
    public boolean h;
    public boolean n;
    public hx r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, Activity activity) {
        super(activity);
        this.P = lVar;
        int i = ave.yl;
        final byte b = 0;
        this.x = ave.v0(null, i, false);
        int v0 = ave.v0(null, i, false);
        this.y = v0;
        this.H = v0;
        this.J = false;
        this.N = -1.0f;
        mx mxVar = new mx(this, activity);
        this.b = mxVar;
        mxVar.setClipToPadding(false);
        mxVar.setPadding(0, pm.M(56.0f), 0, 0);
        mxVar.setTopGlowOffset(pm.M(56.0f));
        ((ad3) mxVar.getItemAnimator()).C = false;
        final byte b2 = 1;
        iy iyVar = new iy(lVar, activity, lVar.O != null);
        this.c = iyVar;
        mxVar.setAdapter(iyVar);
        l86 l86Var = new l86(1, false);
        this.d = l86Var;
        mxVar.setLayoutManager(l86Var);
        mxVar.setOnScrollListener(new x(this, (byte) 5));
        addView(mxVar, g2i.c(-1.0f, -1));
        nx nxVar = new nx(getContext());
        this.e = nxVar;
        nxVar.setShouldWaitWebViewScroll(true);
        nxVar.setFullSize(true);
        nxVar.setAllowFullSizeSwipe(true);
        j jVar = new j(this, getContext(), ave.v0(null, ave.X5, false));
        this.f = jVar;
        jVar.setOnCloseRequestedListener(new Runnable(this) { // from class: kx
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                boolean z = false;
                k kVar = this.b;
                switch (b3) {
                    case 0:
                        l lVar2 = kVar.P;
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null) {
                            dz0 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = dz0.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                cz0 cz0Var = (cz0) obj;
                                                if (cz0Var.J == lVar2) {
                                                    z = P.h(i2, cz0Var, true);
                                                }
                                            }
                                        }
                                        i2++;
                                    }
                                }
                                if (z) {
                                }
                            }
                            lVar2.l(true, true);
                            break;
                        }
                        break;
                    case 1:
                        kVar.f.l(true, false);
                        break;
                    default:
                        nx nxVar2 = kVar.e;
                        kVar.f.l(false, false);
                        hx hxVar = kVar.r;
                        if (hxVar != null) {
                            hxVar.a.setTranslationY(((nxVar2.getTopActionBarOffsetY() + (-nxVar2.getOffsetY())) - nxVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        kVar.P.d0();
                        break;
                }
            }
        });
        jVar.setWebViewProgressListener(new lx(this, b));
        byte b3 = 6;
        jVar.setDelegate(new tq9(this, b3));
        jVar.setWebViewScrollListener(new jt2(this, b3));
        nxVar.addView(jVar, g2i.c(-1.0f, -1));
        nxVar.setScrollEndListener(new Runnable(this) { // from class: kx
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b2;
                boolean z = false;
                k kVar = this.b;
                switch (b32) {
                    case 0:
                        l lVar2 = kVar.P;
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null) {
                            dz0 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = dz0.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                cz0 cz0Var = (cz0) obj;
                                                if (cz0Var.J == lVar2) {
                                                    z = P.h(i2, cz0Var, true);
                                                }
                                            }
                                        }
                                        i2++;
                                    }
                                }
                                if (z) {
                                }
                            }
                            lVar2.l(true, true);
                            break;
                        }
                        break;
                    case 1:
                        kVar.f.l(true, false);
                        break;
                    default:
                        nx nxVar2 = kVar.e;
                        kVar.f.l(false, false);
                        hx hxVar = kVar.r;
                        if (hxVar != null) {
                            hxVar.a.setTranslationY(((nxVar2.getTopActionBarOffsetY() + (-nxVar2.getOffsetY())) - nxVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        kVar.P.d0();
                        break;
                }
            }
        });
        nxVar.setDelegate(new l0(this, (byte) 22));
        final byte b4 = 2;
        nxVar.setScrollListener(new Runnable(this) { // from class: kx
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                boolean z = false;
                k kVar = this.b;
                switch (b32) {
                    case 0:
                        l lVar2 = kVar.P;
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null) {
                            dz0 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = dz0.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                cz0 cz0Var = (cz0) obj;
                                                if (cz0Var.J == lVar2) {
                                                    z = P.h(i2, cz0Var, true);
                                                }
                                            }
                                        }
                                        i2++;
                                    }
                                }
                                if (z) {
                                }
                            }
                            lVar2.l(true, true);
                            break;
                        }
                        break;
                    case 1:
                        kVar.f.l(true, false);
                        break;
                    default:
                        nx nxVar2 = kVar.e;
                        kVar.f.l(false, false);
                        hx hxVar = kVar.r;
                        if (hxVar != null) {
                            hxVar.a.setTranslationY(((nxVar2.getTopActionBarOffsetY() + (-nxVar2.getOffsetY())) - nxVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        kVar.P.d0();
                        break;
                }
            }
        });
        nxVar.setTopActionBarOffsetY(pm.M(56.0f) + pm.m);
        addView(nxVar, g2i.c(-1.0f, -1));
        a();
        setType(0);
    }

    public final void a() {
        this.s = false;
        this.w = false;
        setWeb(null);
        j jVar = this.f;
        jVar.f();
        jVar.a = null;
        int i = ave.yl;
        this.x = ave.v0(null, i, false);
        int v0 = ave.v0(null, i, false);
        this.y = v0;
        this.H = v0;
        hx hxVar = this.r;
        if (hxVar != null) {
            hxVar.b(pm.B(v0) <= 0.721f, true);
            this.r.setBackgroundColor(this.y);
            hx hxVar2 = this.r;
            this.n = false;
            pm.Y3(hxVar2, false, 1.0f, true, false);
        }
        iy iyVar = this.c;
        iyVar.I = null;
        iyVar.e.clear();
        iyVar.f.clear();
        iyVar.s.clear();
        iyVar.w.clear();
        iyVar.h.clear();
        iyVar.r.clear();
        iyVar.n.clear();
        iyVar.y.clear();
        iyVar.x.clear();
        iyVar.J = null;
        iyVar.f();
        invalidate();
    }

    public final boolean b() {
        return this.a == 0;
    }

    public final boolean c() {
        iy iyVar;
        tcd tcdVar;
        vjc vjcVar;
        return (e() || (iyVar = this.c) == null || (tcdVar = iyVar.I) == null || (vjcVar = tcdVar.cached_page) == null || vjcVar.local == null) ? false : true;
    }

    public final boolean d() {
        sw0 webView;
        String r;
        return e() && (webView = getWebView()) != null && (r = ww0.r(webView.getUrl())) != null && ww0.n(Uri.parse(r));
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
            wx wxVar = this.P.O;
            this.d.g1(wxVar != null ? 1 : 0, wxVar != null ? pm.M(32.0f) : 0);
        } else if (e()) {
            nx nxVar = this.e;
            nxVar.setSwipeOffsetY(nxVar.getTopActionBarOffsetY() + (-nxVar.getOffsetY()));
        }
    }

    public final void g(int i, boolean z) {
        l lVar = this.P;
        wx wxVar = lVar.O;
        if (z) {
            int s = ave.s(ave.v0(null, ave.yl, false), i);
            this.x = s;
            if (this == lVar.y0[0]) {
                if (oia.q0) {
                    lVar.l0.d(s, true);
                }
                if (wxVar != null) {
                    wxVar.u();
                }
            }
        } else {
            int s2 = ave.s(-1, i);
            this.y = s2;
            if (this == lVar.y0[0]) {
                if (oia.q0) {
                    lVar.l0.setMenuColors(s2);
                }
                if (wxVar != null) {
                    wxVar.u();
                }
            }
        }
        lVar.d0();
    }

    public int getActionBarColor() {
        return (e() && oia.q0) ? this.x : ave.v0(null, ave.yl, false);
    }

    public iy getAdapter() {
        return this.c;
    }

    public int getBackgroundColor() {
        return (e() && oia.q0) ? this.n ? ave.v0(null, ave.yl, false) : this.y : ave.v0(null, ave.yl, false);
    }

    public float getListTop() {
        int i;
        if (!b()) {
            if (e()) {
                return this.e.getTranslationY();
            }
            return 0.0f;
        }
        mx mxVar = this.b;
        float height = mxVar.getHeight();
        for (int i2 = 0; i2 < mxVar.getChildCount(); i2++) {
            View childAt = mxVar.getChildAt(i2);
            if (mxVar.getLayoutManager() == null) {
                i = 0;
            } else {
                mxVar.getLayoutManager().getClass();
                i = RecyclerView.X(childAt).f;
            }
            height = i == 2147483646 ? Math.min(height, childAt.getBottom()) : Math.min(height, childAt.getTop());
        }
        return height;
    }

    public rb9 getListView() {
        return this.b;
    }

    public float getProgress() {
        sw0 webView;
        wx wxVar = this.P.O;
        if (b()) {
            float f = this.N;
            if (f >= 0.0f) {
                return f;
            }
            l86 l86Var = this.d;
            int K0 = l86Var.K0();
            if (l86Var.m(K0) != null) {
                int[] iArr = this.c.N;
                mx mxVar = this.b;
                if (iArr != null) {
                    int i = K0 - 1;
                    return Utilities.l((((i < 0 || i >= iArr.length) ? 0 : iArr[i]) + ((K0 != 0 || wxVar == null) ? -r4.getTop() : 0)) / Math.max(1, r5.O - mxVar.getHeight()));
                }
                int M0 = l86Var.M0();
                if (wxVar != null) {
                    if (K0 < 1) {
                        K0 = 1;
                    }
                    if (M0 < 1) {
                        M0 = 1;
                    }
                }
                int A = l86Var.A() - 2;
                View m = M0 >= A ? l86Var.m(A) : l86Var.m(K0);
                if (m != null) {
                    float width = getWidth() / (r0 - 1);
                    float measuredHeight = m.getMeasuredHeight();
                    return ((K0 * width) + (M0 >= A ? (((A - K0) * width) * (mxVar.getMeasuredHeight() - m.getTop())) / measuredHeight : (1.0f - ((Math.min(0, m.getTop() - mxVar.getPaddingTop()) + measuredHeight) / measuredHeight)) * width)) / getWidth();
                }
            }
        } else if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getScrollProgress();
        }
        return 0.0f;
    }

    public String getSubtitle() {
        sw0 webView;
        gv gvVar;
        if (!e() || (webView = this.f.getWebView()) == null) {
            return "";
        }
        if (TextUtils.equals(this.K, webView.getUrl())) {
            return this.L;
        }
        try {
            String url = webView.getUrl();
            this.K = url;
            Uri parse = Uri.parse(ww0.r(url));
            String uri = (parse.getScheme() == null || !(parse.getScheme().equalsIgnoreCase("http") || parse.getScheme().equalsIgnoreCase("https"))) ? parse.toString() : parse.getSchemeSpecificPart();
            try {
                if (!d()) {
                    try {
                        Uri parse2 = Uri.parse(uri);
                        if (parse2.getHost() != null) {
                            parse = parse2;
                        }
                        String a = j4h.a(parse.getHost());
                        String[] split = a.split("\\.");
                        if (split.length > 2 && (gvVar = this.P.l0) != null && wj5.h(a, gvVar.I) > pm.q.x - pm.M(162.0f)) {
                            a = split[split.length - 2] + '.' + split[split.length - 1];
                        }
                        uri = j4h.x(parse, null, "", a, null);
                    } catch (Exception e) {
                        qe4.g(e, false);
                    }
                    uri = URLDecoder.decode(uri.replaceAll("\\+", "%2b"), "UTF-8");
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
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
        sw0 webView;
        tcd tcdVar;
        if (b() && (tcdVar = this.c.I) != null) {
            String str = tcdVar.site_name;
            if (str != null) {
                return str;
            }
            String str2 = tcdVar.title;
            if (str2 != null) {
                return str2;
            }
        }
        return (!e() || (webView = this.f.getWebView()) == null) ? "" : webView.getTitle();
    }

    public ww0 getWebContainer() {
        return this.f;
    }

    public sw0 getWebView() {
        j jVar = this.f;
        if (jVar != null) {
            return jVar.getWebView();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        hx hxVar;
        super.onAttachedToWindow();
        if (!this.n || (hxVar = this.r) == null) {
            return;
        }
        int i = ave.yl;
        hxVar.b(pm.B(ave.v0(null, i, false)) <= 0.721f, false);
        bwe.h(i, null, this.r);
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
        l lVar = this.P;
        lVar.d0();
        if (lVar.j0.f) {
            lVar.k0.invalidate();
        }
        if (lVar.j0.e) {
            lVar.k0.invalidate();
            lVar.V((int) (((pm.M(56.0f) - lVar.j0.h) * (f / getMeasuredWidth())) + lVar.j0.h));
        }
        wx wxVar = lVar.O;
        if (wxVar != null) {
            wxVar.A();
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

    public void setWeb(ex exVar) {
        ex exVar2 = this.O;
        if (exVar2 != exVar) {
            if (exVar2 != null) {
                exVar2.c(this);
            }
            this.O = exVar;
            if (exVar != null) {
                sw0 sw0Var = exVar.b;
                j jVar = this.f;
                if (sw0Var != null) {
                    sw0Var.onResume();
                    jVar.L(zhf.w0, exVar.b, exVar.d, exVar.x, false);
                    g(exVar.q, true);
                    g(exVar.r, false);
                } else {
                    String str = exVar.x;
                    if (str != null) {
                        jVar.q(zhf.w0, str, false);
                    }
                }
            }
            v6g v6gVar = this.I;
            if (v6gVar != null) {
                v6gVar.a();
                v6g v6gVar2 = this.I;
                edd eddVar = v6gVar2.j;
                if (eddVar != null) {
                    x6g.o(eddVar);
                    v6gVar2.j = null;
                }
                this.I = null;
            }
        }
    }
}
