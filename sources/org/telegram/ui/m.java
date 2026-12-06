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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m extends FrameLayout {
    public int E;
    public d6d F;
    public boolean G;
    public String H;
    public String I;
    public boolean J;
    public float K;
    public rw L;
    public final /* synthetic */ o M;
    public int a;
    public final zw b;
    public final vx c;
    public final l96 d;
    public final ax e;
    public final l f;
    public boolean h;
    public boolean n;
    public uw r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, Activity activity) {
        super(activity);
        this.M = oVar;
        int i = svb.El;
        final byte b = 0;
        this.x = svb.x0(null, i, false);
        int x0 = svb.x0(null, i, false);
        this.y = x0;
        this.E = x0;
        this.G = false;
        this.K = -1.0f;
        zw zwVar = new zw(this, activity);
        this.b = zwVar;
        zwVar.setClipToPadding(false);
        zwVar.setPadding(0, ul.M(56.0f), 0, 0);
        zwVar.setTopGlowOffset(ul.M(56.0f));
        ((ee3) zwVar.getItemAnimator()).C = false;
        final byte b2 = 1;
        vx vxVar = new vx(oVar, activity, oVar.L != null);
        this.c = vxVar;
        zwVar.setAdapter(vxVar);
        l96 l96Var = new l96(1, false);
        this.d = l96Var;
        zwVar.setLayoutManager(l96Var);
        zwVar.setOnScrollListener(new y(this, (byte) 4));
        addView(zwVar, n0f.c(-1.0f, -1));
        ax axVar = new ax(getContext());
        this.e = axVar;
        axVar.setShouldWaitWebViewScroll(true);
        axVar.setFullSize(true);
        axVar.setAllowFullSizeSwipe(true);
        l lVar = new l(this, getContext(), svb.x0(null, svb.d6, false));
        this.f = lVar;
        lVar.setOnCloseRequestedListener(new Runnable(this) { // from class: xw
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
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity != null) {
                            cz0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = cz0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                bz0 bz0Var = (bz0) obj;
                                                if (bz0Var.J == oVar2) {
                                                    z = O.h(i2, bz0Var, true);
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
                        ax axVar2 = mVar.e;
                        mVar.f.l(false, false);
                        uw uwVar = mVar.r;
                        if (uwVar != null) {
                            uwVar.a.setTranslationY(((axVar2.getTopActionBarOffsetY() + (-axVar2.getOffsetY())) - axVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        break;
                }
            }
        });
        lVar.setWebViewProgressListener(new yw(this, b));
        lVar.setDelegate(new bx(this));
        lVar.setWebViewScrollListener(new bu9((Object) this, (byte) 6));
        axVar.addView(lVar, n0f.c(-1.0f, -1));
        axVar.setScrollEndListener(new Runnable(this) { // from class: xw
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
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity != null) {
                            cz0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = cz0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                bz0 bz0Var = (bz0) obj;
                                                if (bz0Var.J == oVar2) {
                                                    z = O.h(i2, bz0Var, true);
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
                        ax axVar2 = mVar.e;
                        mVar.f.l(false, false);
                        uw uwVar = mVar.r;
                        if (uwVar != null) {
                            uwVar.a.setTranslationY(((axVar2.getTopActionBarOffsetY() + (-axVar2.getOffsetY())) - axVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        break;
                }
            }
        });
        axVar.setDelegate(new m0(this, (byte) 19));
        final byte b3 = 2;
        axVar.setScrollListener(new Runnable(this) { // from class: xw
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
                        LaunchActivity launchActivity = LaunchActivity.H1;
                        if (launchActivity != null) {
                            cz0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = cz0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                bz0 bz0Var = (bz0) obj;
                                                if (bz0Var.J == oVar2) {
                                                    z = O.h(i2, bz0Var, true);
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
                        ax axVar2 = mVar.e;
                        mVar.f.l(false, false);
                        uw uwVar = mVar.r;
                        if (uwVar != null) {
                            uwVar.a.setTranslationY(((axVar2.getTopActionBarOffsetY() + (-axVar2.getOffsetY())) - axVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        break;
                }
            }
        });
        axVar.setTopActionBarOffsetY(ul.M(56.0f) + ul.m);
        addView(axVar, n0f.c(-1.0f, -1));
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
        int i = svb.El;
        this.x = svb.x0(null, i, false);
        int x0 = svb.x0(null, i, false);
        this.y = x0;
        this.E = x0;
        uw uwVar = this.r;
        if (uwVar != null) {
            uwVar.b(ul.B(x0) <= 0.721f, true);
            this.r.setBackgroundColor(this.y);
            uw uwVar2 = this.r;
            this.n = false;
            ul.V3(uwVar2, false, 1.0f, true, false);
        }
        vx vxVar = this.c;
        vxVar.F = null;
        vxVar.e.clear();
        vxVar.f.clear();
        vxVar.s.clear();
        vxVar.w.clear();
        vxVar.h.clear();
        vxVar.r.clear();
        vxVar.n.clear();
        vxVar.y.clear();
        vxVar.x.clear();
        vxVar.G = null;
        vxVar.f();
        invalidate();
    }

    public final boolean b() {
        return this.a == 0;
    }

    public final boolean c() {
        vx vxVar;
        TLRPC.WebPage webPage;
        TL_iv.Page page;
        return (e() || (vxVar = this.c) == null || (webPage = vxVar.F) == null || (page = webPage.cached_page) == null || page.local == null) ? false : true;
    }

    public final boolean d() {
        qw0 webView;
        String r;
        return e() && (webView = getWebView()) != null && (r = uw0.r(webView.getUrl())) != null && uw0.n(Uri.parse(r));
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
            kx kxVar = this.M.L;
            this.d.g1(kxVar != null ? 1 : 0, kxVar != null ? ul.M(32.0f) : 0);
        } else if (e()) {
            ax axVar = this.e;
            axVar.setSwipeOffsetY(axVar.getTopActionBarOffsetY() + (-axVar.getOffsetY()));
        }
    }

    public final void g(int i, boolean z) {
        o oVar = this.M;
        kx kxVar = oVar.L;
        if (z) {
            int v = svb.v(svb.x0(null, svb.El, false), i);
            this.x = v;
            if (this == oVar.v0[0]) {
                if (fma.r0) {
                    oVar.i0.d(v, true);
                }
                if (kxVar != null) {
                    kxVar.s();
                }
            }
        } else {
            int v2 = svb.v(-1, i);
            this.y = v2;
            if (this == oVar.v0[0]) {
                if (fma.r0) {
                    oVar.i0.setMenuColors(v2);
                }
                if (kxVar != null) {
                    kxVar.s();
                }
            }
        }
        oVar.d0();
    }

    public int getActionBarColor() {
        return (e() && fma.r0) ? this.x : svb.x0(null, svb.El, false);
    }

    public vx getAdapter() {
        return this.c;
    }

    public int getBackgroundColor() {
        return (e() && fma.r0) ? this.n ? svb.x0(null, svb.El, false) : this.y : svb.x0(null, svb.El, false);
    }

    public float getListTop() {
        int i;
        if (!b()) {
            if (e()) {
                return this.e.getTranslationY();
            }
            return 0.0f;
        }
        zw zwVar = this.b;
        float height = zwVar.getHeight();
        for (int i2 = 0; i2 < zwVar.getChildCount(); i2++) {
            View childAt = zwVar.getChildAt(i2);
            if (zwVar.getLayoutManager() == null) {
                i = 0;
            } else {
                zwVar.getLayoutManager().getClass();
                i = RecyclerView.V(childAt).f;
            }
            height = i == 2147483646 ? Math.min(height, childAt.getBottom()) : Math.min(height, childAt.getTop());
        }
        return height;
    }

    public ce9 getListView() {
        return this.b;
    }

    public float getProgress() {
        qw0 webView;
        kx kxVar = this.M.L;
        if (b()) {
            float f = this.K;
            if (f >= 0.0f) {
                return f;
            }
            l96 l96Var = this.d;
            int K0 = l96Var.K0();
            if (l96Var.m(K0) != null) {
                int[] iArr = this.c.K;
                zw zwVar = this.b;
                if (iArr != null) {
                    int i = K0 - 1;
                    return Utilities.l((((i < 0 || i >= iArr.length) ? 0 : iArr[i]) + ((K0 != 0 || kxVar == null) ? -r4.getTop() : 0)) / Math.max(1, r5.L - zwVar.getHeight()));
                }
                int M0 = l96Var.M0();
                if (kxVar != null) {
                    if (K0 < 1) {
                        K0 = 1;
                    }
                    if (M0 < 1) {
                        M0 = 1;
                    }
                }
                int A = l96Var.A() - 2;
                View m = M0 >= A ? l96Var.m(A) : l96Var.m(K0);
                if (m != null) {
                    float width = getWidth() / (r0 - 1);
                    float measuredHeight = m.getMeasuredHeight();
                    return ((K0 * width) + (M0 >= A ? (((A - K0) * width) * (zwVar.getMeasuredHeight() - m.getTop())) / measuredHeight : (1.0f - ((Math.min(0, m.getTop() - zwVar.getPaddingTop()) + measuredHeight) / measuredHeight)) * width)) / getWidth();
                }
            }
        } else if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getScrollProgress();
        }
        return 0.0f;
    }

    public String getSubtitle() {
        qw0 webView;
        ou ouVar;
        if (!e() || (webView = this.f.getWebView()) == null) {
            return "";
        }
        if (TextUtils.equals(this.H, webView.getUrl())) {
            return this.I;
        }
        try {
            String url = webView.getUrl();
            this.H = url;
            Uri parse = Uri.parse(uw0.r(url));
            String uri = (parse.getScheme() == null || !(parse.getScheme().equalsIgnoreCase("http") || parse.getScheme().equalsIgnoreCase("https"))) ? parse.toString() : parse.getSchemeSpecificPart();
            try {
                if (!d()) {
                    try {
                        Uri parse2 = Uri.parse(uri);
                        if (parse2.getHost() != null) {
                            parse = parse2;
                        }
                        String a = q11.a(parse.getHost());
                        String[] split = a.split("\\.");
                        if (split.length > 2 && (ouVar = this.M.i0) != null && uk5.h(a, ouVar.F) > ul.q.x - ul.M(162.0f)) {
                            a = split[split.length - 2] + '.' + split[split.length - 1];
                        }
                        uri = q11.x(parse, null, "", a, null);
                    } catch (Exception e) {
                        if4.g(e, false);
                    }
                    uri = URLDecoder.decode(uri.replaceAll("\\+", "%2b"), "UTF-8");
                }
            } catch (Exception e2) {
                if4.g(e2, true);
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
        qw0 webView;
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

    public uw0 getWebContainer() {
        return this.f;
    }

    public qw0 getWebView() {
        l lVar = this.f;
        if (lVar != null) {
            return lVar.getWebView();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        uw uwVar;
        super.onAttachedToWindow();
        if (!this.n || (uwVar = this.r) == null) {
            return;
        }
        int i = svb.El;
        uwVar.b(ul.B(svb.x0(null, i, false)) <= 0.721f, false);
        qwb.h(i, null, this.r);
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
            oVar.V((int) (((ul.M(56.0f) - oVar.g0.h) * (f / getMeasuredWidth())) + oVar.g0.h));
        }
        kx kxVar = oVar.L;
        if (kxVar != null) {
            kxVar.A();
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

    public void setWeb(rw rwVar) {
        rw rwVar2 = this.L;
        if (rwVar2 != rwVar) {
            if (rwVar2 != null) {
                rwVar2.c(this);
            }
            this.L = rwVar;
            if (rwVar != null) {
                qw0 qw0Var = rwVar.b;
                l lVar = this.f;
                if (qw0Var != null) {
                    qw0Var.onResume();
                    lVar.L(uic.t0, rwVar.b, rwVar.d, rwVar.x, false);
                    g(rwVar.q, true);
                    g(rwVar.r, false);
                } else {
                    String str = rwVar.x;
                    if (str != null) {
                        lVar.q(uic.t0, str, false);
                    }
                }
            }
            d6d d6dVar = this.F;
            if (d6dVar != null) {
                d6dVar.a();
                d6d d6dVar2 = this.F;
                TLRPC.TL_webPage tL_webPage = d6dVar2.j;
                if (tL_webPage != null) {
                    f6d.o(tL_webPage);
                    d6dVar2.j = null;
                }
                this.F = null;
            }
        }
    }
}
