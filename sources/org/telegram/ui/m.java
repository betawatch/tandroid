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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class m extends FrameLayout {
    public int E;
    public n6d F;
    public boolean G;
    public String H;
    public String I;
    public boolean J;
    public float K;
    public vw L;
    public final /* synthetic */ o M;
    public int a;
    public final dx b;
    public final zx c;
    public final pa6 d;
    public final ex e;
    public final l f;
    public boolean h;
    public boolean n;
    public yw r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, Activity activity) {
        super(activity);
        this.M = oVar;
        int i = jwb.El;
        final byte b = 0;
        this.x = jwb.x0(null, i, false);
        int x0 = jwb.x0(null, i, false);
        this.y = x0;
        this.E = x0;
        this.G = false;
        this.K = -1.0f;
        dx dxVar = new dx(this, activity);
        this.b = dxVar;
        dxVar.setClipToPadding(false);
        dxVar.setPadding(0, am.M(56.0f), 0, 0);
        dxVar.setTopGlowOffset(am.M(56.0f));
        ((he3) dxVar.getItemAnimator()).C = false;
        final byte b2 = 1;
        zx zxVar = new zx(oVar, activity, oVar.L != null);
        this.c = zxVar;
        dxVar.setAdapter(zxVar);
        pa6 pa6Var = new pa6(1, false);
        this.d = pa6Var;
        dxVar.setLayoutManager(pa6Var);
        dxVar.setOnScrollListener(new y(this, (byte) 4));
        addView(dxVar, b1f.c(-1.0f, -1));
        ex exVar = new ex(getContext());
        this.e = exVar;
        exVar.setShouldWaitWebViewScroll(true);
        exVar.setFullSize(true);
        exVar.setAllowFullSizeSwipe(true);
        l lVar = new l(this, getContext(), jwb.x0(null, jwb.d6, false));
        this.f = lVar;
        lVar.setOnCloseRequestedListener(new Runnable(this) { // from class: bx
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
                        ex exVar2 = mVar.e;
                        mVar.f.l(false, false);
                        yw ywVar = mVar.r;
                        if (ywVar != null) {
                            ywVar.a.setTranslationY(((exVar2.getTopActionBarOffsetY() + (-exVar2.getOffsetY())) - exVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        break;
                }
            }
        });
        lVar.setWebViewProgressListener(new cx(this, b));
        lVar.setDelegate(new fx(this));
        lVar.setWebViewScrollListener(new ou9((Object) this, (byte) 7));
        exVar.addView(lVar, b1f.c(-1.0f, -1));
        exVar.setScrollEndListener(new Runnable(this) { // from class: bx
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
                        ex exVar2 = mVar.e;
                        mVar.f.l(false, false);
                        yw ywVar = mVar.r;
                        if (ywVar != null) {
                            ywVar.a.setTranslationY(((exVar2.getTopActionBarOffsetY() + (-exVar2.getOffsetY())) - exVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        break;
                }
            }
        });
        exVar.setDelegate(new m0(this, (byte) 20));
        final byte b3 = 2;
        exVar.setScrollListener(new Runnable(this) { // from class: bx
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
                        ex exVar2 = mVar.e;
                        mVar.f.l(false, false);
                        yw ywVar = mVar.r;
                        if (ywVar != null) {
                            ywVar.a.setTranslationY(((exVar2.getTopActionBarOffsetY() + (-exVar2.getOffsetY())) - exVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        break;
                }
            }
        });
        exVar.setTopActionBarOffsetY(am.M(56.0f) + am.m);
        addView(exVar, b1f.c(-1.0f, -1));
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
        int i = jwb.El;
        this.x = jwb.x0(null, i, false);
        int x0 = jwb.x0(null, i, false);
        this.y = x0;
        this.E = x0;
        yw ywVar = this.r;
        if (ywVar != null) {
            ywVar.b(am.B(x0) <= 0.721f, true);
            this.r.setBackgroundColor(this.y);
            yw ywVar2 = this.r;
            this.n = false;
            am.W3(ywVar2, false, 1.0f, true, false);
        }
        zx zxVar = this.c;
        zxVar.F = null;
        zxVar.e.clear();
        zxVar.f.clear();
        zxVar.s.clear();
        zxVar.w.clear();
        zxVar.h.clear();
        zxVar.r.clear();
        zxVar.n.clear();
        zxVar.y.clear();
        zxVar.x.clear();
        zxVar.G = null;
        zxVar.f();
        invalidate();
    }

    public final boolean b() {
        return this.a == 0;
    }

    public final boolean c() {
        zx zxVar;
        TLRPC.WebPage webPage;
        TL_iv.Page page;
        return (e() || (zxVar = this.c) == null || (webPage = zxVar.F) == null || (page = webPage.cached_page) == null || page.local == null) ? false : true;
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
            ox oxVar = this.M.L;
            this.d.g1(oxVar != null ? 1 : 0, oxVar != null ? am.M(32.0f) : 0);
        } else if (e()) {
            ex exVar = this.e;
            exVar.setSwipeOffsetY(exVar.getTopActionBarOffsetY() + (-exVar.getOffsetY()));
        }
    }

    public final void g(int i, boolean z) {
        o oVar = this.M;
        ox oxVar = oVar.L;
        if (z) {
            int v = jwb.v(jwb.x0(null, jwb.El, false), i);
            this.x = v;
            if (this == oVar.v0[0]) {
                if (uma.r0) {
                    oVar.i0.d(v, true);
                }
                if (oxVar != null) {
                    oxVar.s();
                }
            }
        } else {
            int v2 = jwb.v(-1, i);
            this.y = v2;
            if (this == oVar.v0[0]) {
                if (uma.r0) {
                    oVar.i0.setMenuColors(v2);
                }
                if (oxVar != null) {
                    oxVar.s();
                }
            }
        }
        oVar.d0();
    }

    public int getActionBarColor() {
        return (e() && uma.r0) ? this.x : jwb.x0(null, jwb.El, false);
    }

    public zx getAdapter() {
        return this.c;
    }

    public int getBackgroundColor() {
        return (e() && uma.r0) ? this.n ? jwb.x0(null, jwb.El, false) : this.y : jwb.x0(null, jwb.El, false);
    }

    public float getListTop() {
        int i;
        if (!b()) {
            if (e()) {
                return this.e.getTranslationY();
            }
            return 0.0f;
        }
        dx dxVar = this.b;
        float height = dxVar.getHeight();
        for (int i2 = 0; i2 < dxVar.getChildCount(); i2++) {
            View childAt = dxVar.getChildAt(i2);
            if (dxVar.getLayoutManager() == null) {
                i = 0;
            } else {
                dxVar.getLayoutManager().getClass();
                i = RecyclerView.V(childAt).f;
            }
            height = i == 2147483646 ? Math.min(height, childAt.getBottom()) : Math.min(height, childAt.getTop());
        }
        return height;
    }

    public ye9 getListView() {
        return this.b;
    }

    public float getProgress() {
        uw0 webView;
        ox oxVar = this.M.L;
        if (b()) {
            float f = this.K;
            if (f >= 0.0f) {
                return f;
            }
            pa6 pa6Var = this.d;
            int K0 = pa6Var.K0();
            if (pa6Var.m(K0) != null) {
                int[] iArr = this.c.K;
                dx dxVar = this.b;
                if (iArr != null) {
                    int i = K0 - 1;
                    return Utilities.l((((i < 0 || i >= iArr.length) ? 0 : iArr[i]) + ((K0 != 0 || oxVar == null) ? -r4.getTop() : 0)) / Math.max(1, r5.L - dxVar.getHeight()));
                }
                int M0 = pa6Var.M0();
                if (oxVar != null) {
                    if (K0 < 1) {
                        K0 = 1;
                    }
                    if (M0 < 1) {
                        M0 = 1;
                    }
                }
                int A = pa6Var.A() - 2;
                View m = M0 >= A ? pa6Var.m(A) : pa6Var.m(K0);
                if (m != null) {
                    float width = getWidth() / (r0 - 1);
                    float measuredHeight = m.getMeasuredHeight();
                    return ((K0 * width) + (M0 >= A ? (((A - K0) * width) * (dxVar.getMeasuredHeight() - m.getTop())) / measuredHeight : (1.0f - ((Math.min(0, m.getTop() - dxVar.getPaddingTop()) + measuredHeight) / measuredHeight)) * width)) / getWidth();
                }
            }
        } else if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getScrollProgress();
        }
        return 0.0f;
    }

    public String getSubtitle() {
        uw0 webView;
        su suVar;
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
                        if (split.length > 2 && (suVar = this.M.i0) != null && xl5.h(a, suVar.F) > am.q.x - am.M(162.0f)) {
                            a = split[split.length - 2] + '.' + split[split.length - 1];
                        }
                        uri = v11.x(parse, null, "", a, null);
                    } catch (Exception e) {
                        lf4.g(e, false);
                    }
                    uri = URLDecoder.decode(uri.replaceAll("\\+", "%2b"), "UTF-8");
                }
            } catch (Exception e2) {
                lf4.g(e2, true);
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
        yw ywVar;
        super.onAttachedToWindow();
        if (!this.n || (ywVar = this.r) == null) {
            return;
        }
        int i = jwb.El;
        ywVar.b(am.B(jwb.x0(null, i, false)) <= 0.721f, false);
        hxb.h(i, null, this.r);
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
            oVar.V((int) (((am.M(56.0f) - oVar.g0.h) * (f / getMeasuredWidth())) + oVar.g0.h));
        }
        ox oxVar = oVar.L;
        if (oxVar != null) {
            oxVar.A();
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

    public void setWeb(vw vwVar) {
        vw vwVar2 = this.L;
        if (vwVar2 != vwVar) {
            if (vwVar2 != null) {
                vwVar2.c(this);
            }
            this.L = vwVar;
            if (vwVar != null) {
                uw0 uw0Var = vwVar.b;
                if (uw0Var != null) {
                    uw0Var.onResume();
                    this.f.L(djc.t0, vwVar.b, vwVar.d, vwVar.x, false);
                    g(vwVar.q, true);
                    g(vwVar.r, false);
                } else {
                    String str = vwVar.x;
                    if (str != null) {
                        this.f.q(djc.t0, str, false);
                    }
                }
            }
            n6d n6dVar = this.F;
            if (n6dVar != null) {
                n6dVar.a();
                n6d n6dVar2 = this.F;
                TLRPC.TL_webPage tL_webPage = n6dVar2.j;
                if (tL_webPage != null) {
                    p6d.o(tL_webPage);
                    n6dVar2.j = null;
                }
                this.F = null;
            }
        }
    }
}
