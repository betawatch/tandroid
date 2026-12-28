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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class k extends FrameLayout {
    public int H;
    public hvf I;
    public boolean J;
    public String K;
    public String L;
    public boolean M;
    public float N;
    public ix O;
    public final /* synthetic */ l P;
    public int a;
    public final qx b;
    public final my c;
    public final tb6 d;
    public final rx e;
    public final j f;
    public boolean h;
    public boolean n;
    public lx r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, Activity activity) {
        super(activity);
        this.P = lVar;
        int i = aje.yl;
        final byte b = 0;
        this.x = aje.v0(null, i, false);
        int v0 = aje.v0(null, i, false);
        this.y = v0;
        this.H = v0;
        this.J = false;
        this.N = -1.0f;
        qx qxVar = new qx(this, activity);
        this.b = qxVar;
        qxVar.setClipToPadding(false);
        qxVar.setPadding(0, nm.M(56.0f), 0, 0);
        qxVar.setTopGlowOffset(nm.M(56.0f));
        ((qe3) qxVar.getItemAnimator()).C = false;
        final byte b2 = 1;
        my myVar = new my(lVar, activity, lVar.O != null);
        this.c = myVar;
        qxVar.setAdapter(myVar);
        tb6 tb6Var = new tb6(1, false);
        this.d = tb6Var;
        qxVar.setLayoutManager(tb6Var);
        qxVar.setOnScrollListener(new x(this, (byte) 5));
        addView(qxVar, nqh.c(-1.0f, -1));
        rx rxVar = new rx(getContext());
        this.e = rxVar;
        rxVar.setShouldWaitWebViewScroll(true);
        rxVar.setFullSize(true);
        rxVar.setAllowFullSizeSwipe(true);
        j jVar = new j(this, getContext(), aje.v0(null, aje.X5, false));
        this.f = jVar;
        jVar.setOnCloseRequestedListener(new Runnable(this) { // from class: ox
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
                            oz0 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = oz0.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                nz0 nz0Var = (nz0) obj;
                                                if (nz0Var.J == lVar2) {
                                                    z = P.h(i2, nz0Var, true);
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
                        rx rxVar2 = kVar.e;
                        kVar.f.l(false, false);
                        lx lxVar = kVar.r;
                        if (lxVar != null) {
                            lxVar.a.setTranslationY(((rxVar2.getTopActionBarOffsetY() + (-rxVar2.getOffsetY())) - rxVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        kVar.P.d0();
                        break;
                }
            }
        });
        jVar.setWebViewProgressListener(new px(this, b));
        jVar.setDelegate(new yu9((Object) this, (byte) 6));
        jVar.setWebViewScrollListener(new i75((Object) this, (byte) 7));
        rxVar.addView(jVar, nqh.c(-1.0f, -1));
        rxVar.setScrollEndListener(new Runnable(this) { // from class: ox
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                boolean z = false;
                k kVar = this.b;
                switch (b3) {
                    case 0:
                        l lVar2 = kVar.P;
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null) {
                            oz0 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = oz0.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                nz0 nz0Var = (nz0) obj;
                                                if (nz0Var.J == lVar2) {
                                                    z = P.h(i2, nz0Var, true);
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
                        rx rxVar2 = kVar.e;
                        kVar.f.l(false, false);
                        lx lxVar = kVar.r;
                        if (lxVar != null) {
                            lxVar.a.setTranslationY(((rxVar2.getTopActionBarOffsetY() + (-rxVar2.getOffsetY())) - rxVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        kVar.P.d0();
                        break;
                }
            }
        });
        rxVar.setDelegate(new l0(this, (byte) 22));
        final byte b3 = 2;
        rxVar.setScrollListener(new Runnable(this) { // from class: ox
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                boolean z = false;
                k kVar = this.b;
                switch (b32) {
                    case 0:
                        l lVar2 = kVar.P;
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null) {
                            oz0 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = oz0.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                nz0 nz0Var = (nz0) obj;
                                                if (nz0Var.J == lVar2) {
                                                    z = P.h(i2, nz0Var, true);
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
                        rx rxVar2 = kVar.e;
                        kVar.f.l(false, false);
                        lx lxVar = kVar.r;
                        if (lxVar != null) {
                            lxVar.a.setTranslationY(((rxVar2.getTopActionBarOffsetY() + (-rxVar2.getOffsetY())) - rxVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        kVar.P.d0();
                        break;
                }
            }
        });
        rxVar.setTopActionBarOffsetY(nm.M(56.0f) + nm.m);
        addView(rxVar, nqh.c(-1.0f, -1));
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
        int i = aje.yl;
        this.x = aje.v0(null, i, false);
        int v0 = aje.v0(null, i, false);
        this.y = v0;
        this.H = v0;
        lx lxVar = this.r;
        if (lxVar != null) {
            lxVar.b(nm.B(v0) <= 0.721f, true);
            this.r.setBackgroundColor(this.y);
            lx lxVar2 = this.r;
            this.n = false;
            nm.Y3(lxVar2, false, 1.0f, true, false);
        }
        my myVar = this.c;
        myVar.I = null;
        myVar.e.clear();
        myVar.f.clear();
        myVar.s.clear();
        myVar.w.clear();
        myVar.h.clear();
        myVar.r.clear();
        myVar.n.clear();
        myVar.y.clear();
        myVar.x.clear();
        myVar.J = null;
        myVar.f();
        invalidate();
    }

    public final boolean b() {
        return this.a == 0;
    }

    public final boolean c() {
        my myVar;
        j2d j2dVar;
        fhc fhcVar;
        return (e() || (myVar = this.c) == null || (j2dVar = myVar.I) == null || (fhcVar = j2dVar.cached_page) == null || fhcVar.local == null) ? false : true;
    }

    public final boolean d() {
        cx0 webView;
        String r;
        return e() && (webView = getWebView()) != null && (r = hx0.r(webView.getUrl())) != null && hx0.n(Uri.parse(r));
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
            ay ayVar = this.P.O;
            this.d.g1(ayVar != null ? 1 : 0, ayVar != null ? nm.M(32.0f) : 0);
        } else if (e()) {
            rx rxVar = this.e;
            rxVar.setSwipeOffsetY(rxVar.getTopActionBarOffsetY() + (-rxVar.getOffsetY()));
        }
    }

    public final void g(int i, boolean z) {
        l lVar = this.P;
        ay ayVar = lVar.O;
        if (z) {
            int s = aje.s(aje.v0(null, aje.yl, false), i);
            this.x = s;
            if (this == lVar.y0[0]) {
                if (fna.q0) {
                    lVar.l0.d(s, true);
                }
                if (ayVar != null) {
                    ayVar.u();
                }
            }
        } else {
            int s2 = aje.s(-1, i);
            this.y = s2;
            if (this == lVar.y0[0]) {
                if (fna.q0) {
                    lVar.l0.setMenuColors(s2);
                }
                if (ayVar != null) {
                    ayVar.u();
                }
            }
        }
        lVar.d0();
    }

    public int getActionBarColor() {
        return (e() && fna.q0) ? this.x : aje.v0(null, aje.yl, false);
    }

    public my getAdapter() {
        return this.c;
    }

    public int getBackgroundColor() {
        return (e() && fna.q0) ? this.n ? aje.v0(null, aje.yl, false) : this.y : aje.v0(null, aje.yl, false);
    }

    public float getListTop() {
        int i;
        if (!b()) {
            if (e()) {
                return this.e.getTranslationY();
            }
            return 0.0f;
        }
        qx qxVar = this.b;
        float height = qxVar.getHeight();
        for (int i2 = 0; i2 < qxVar.getChildCount(); i2++) {
            View childAt = qxVar.getChildAt(i2);
            if (qxVar.getLayoutManager() == null) {
                i = 0;
            } else {
                qxVar.getLayoutManager().getClass();
                i = RecyclerView.X(childAt).f;
            }
            height = i == 2147483646 ? Math.min(height, childAt.getBottom()) : Math.min(height, childAt.getTop());
        }
        return height;
    }

    public kf9 getListView() {
        return this.b;
    }

    public float getProgress() {
        cx0 webView;
        ay ayVar = this.P.O;
        if (b()) {
            float f = this.N;
            if (f >= 0.0f) {
                return f;
            }
            tb6 tb6Var = this.d;
            int K0 = tb6Var.K0();
            if (tb6Var.m(K0) != null) {
                int[] iArr = this.c.N;
                qx qxVar = this.b;
                if (iArr != null) {
                    int i = K0 - 1;
                    return Utilities.l((((i < 0 || i >= iArr.length) ? 0 : iArr[i]) + ((K0 != 0 || ayVar == null) ? -r4.getTop() : 0)) / Math.max(1, r5.O - qxVar.getHeight()));
                }
                int M0 = tb6Var.M0();
                if (ayVar != null) {
                    if (K0 < 1) {
                        K0 = 1;
                    }
                    if (M0 < 1) {
                        M0 = 1;
                    }
                }
                int A = tb6Var.A() - 2;
                View m = M0 >= A ? tb6Var.m(A) : tb6Var.m(K0);
                if (m != null) {
                    float width = getWidth() / (r0 - 1);
                    float measuredHeight = m.getMeasuredHeight();
                    return ((K0 * width) + (M0 >= A ? (((A - K0) * width) * (qxVar.getMeasuredHeight() - m.getTop())) / measuredHeight : (1.0f - ((Math.min(0, m.getTop() - qxVar.getPaddingTop()) + measuredHeight) / measuredHeight)) * width)) / getWidth();
                }
            }
        } else if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getScrollProgress();
        }
        return 0.0f;
    }

    public String getSubtitle() {
        cx0 webView;
        fv fvVar;
        if (!e() || (webView = this.f.getWebView()) == null) {
            return "";
        }
        if (TextUtils.equals(this.K, webView.getUrl())) {
            return this.L;
        }
        try {
            String url = webView.getUrl();
            this.K = url;
            Uri parse = Uri.parse(hx0.r(url));
            String uri = (parse.getScheme() == null || !(parse.getScheme().equalsIgnoreCase("http") || parse.getScheme().equalsIgnoreCase("https"))) ? parse.toString() : parse.getSchemeSpecificPart();
            try {
                if (!d()) {
                    try {
                        Uri parse2 = Uri.parse(uri);
                        if (parse2.getHost() != null) {
                            parse = parse2;
                        }
                        String a = e21.a(parse.getHost());
                        String[] split = a.split("\\.");
                        if (split.length > 2 && (fvVar = this.P.l0) != null && ym5.h(a, fvVar.I) > nm.q.x - nm.M(162.0f)) {
                            a = split[split.length - 2] + '.' + split[split.length - 1];
                        }
                        uri = e21.x(parse, null, "", a, null);
                    } catch (Exception e) {
                        tg4.g(e, false);
                    }
                    uri = URLDecoder.decode(uri.replaceAll("\\+", "%2b"), "UTF-8");
                }
            } catch (Exception e2) {
                tg4.g(e2, true);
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
        cx0 webView;
        j2d j2dVar;
        if (b() && (j2dVar = this.c.I) != null) {
            String str = j2dVar.site_name;
            if (str != null) {
                return str;
            }
            String str2 = j2dVar.title;
            if (str2 != null) {
                return str2;
            }
        }
        return (!e() || (webView = this.f.getWebView()) == null) ? "" : webView.getTitle();
    }

    public hx0 getWebContainer() {
        return this.f;
    }

    public cx0 getWebView() {
        j jVar = this.f;
        if (jVar != null) {
            return jVar.getWebView();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        lx lxVar;
        super.onAttachedToWindow();
        if (!this.n || (lxVar = this.r) == null) {
            return;
        }
        int i = aje.yl;
        lxVar.b(nm.B(aje.v0(null, i, false)) <= 0.721f, false);
        cke.h(i, null, this.r);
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
            lVar.V((int) (((nm.M(56.0f) - lVar.j0.h) * (f / getMeasuredWidth())) + lVar.j0.h));
        }
        ay ayVar = lVar.O;
        if (ayVar != null) {
            ayVar.A();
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

    public void setWeb(ix ixVar) {
        ix ixVar2 = this.O;
        if (ixVar2 != ixVar) {
            if (ixVar2 != null) {
                ixVar2.c(this);
            }
            this.O = ixVar;
            if (ixVar != null) {
                cx0 cx0Var = ixVar.b;
                j jVar = this.f;
                if (cx0Var != null) {
                    cx0Var.onResume();
                    jVar.L(b6f.w0, ixVar.b, ixVar.d, ixVar.x, false);
                    g(ixVar.q, true);
                    g(ixVar.r, false);
                } else {
                    String str = ixVar.x;
                    if (str != null) {
                        jVar.q(b6f.w0, str, false);
                    }
                }
            }
            hvf hvfVar = this.I;
            if (hvfVar != null) {
                hvfVar.a();
                hvf hvfVar2 = this.I;
                k2d k2dVar = hvfVar2.j;
                if (k2dVar != null) {
                    jvf.o(k2dVar);
                    hvfVar2.j = null;
                }
                this.I = null;
            }
        }
    }
}
