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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m extends FrameLayout {
    public int H;
    public x4f I;
    public boolean J;
    public String K;
    public String L;
    public boolean M;
    public float N;
    public wx O;
    public final /* synthetic */ o P;
    public int a;
    public final fy b;
    public final bz c;
    public final xh6 d;
    public final gy e;
    public final l f;
    public boolean h;
    public boolean n;
    public zx r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, Activity activity) {
        super(activity);
        this.P = oVar;
        int i = ord.yl;
        final byte b = 0;
        this.x = ord.v0(null, i, false);
        int v0 = ord.v0(null, i, false);
        this.y = v0;
        this.H = v0;
        this.J = false;
        this.N = -1.0f;
        fy fyVar = new fy(this, activity);
        this.b = fyVar;
        fyVar.setClipToPadding(false);
        fyVar.setPadding(0, an.M(56.0f), 0, 0);
        fyVar.setTopGlowOffset(an.M(56.0f));
        ((lh3) fyVar.getItemAnimator()).C = false;
        final byte b2 = 1;
        bz bzVar = new bz(oVar, activity, oVar.O != null);
        this.c = bzVar;
        fyVar.setAdapter(bzVar);
        xh6 xh6Var = new xh6(1, false);
        this.d = xh6Var;
        fyVar.setLayoutManager(xh6Var);
        fyVar.setOnScrollListener(new x(this, (byte) 5));
        addView(fyVar, tzg.c(-1.0f, -1));
        gy gyVar = new gy(getContext());
        this.e = gyVar;
        gyVar.setShouldWaitWebViewScroll(true);
        gyVar.setFullSize(true);
        gyVar.setAllowFullSizeSwipe(true);
        l lVar = new l(this, getContext(), ord.v0(null, ord.X5, false));
        this.f = lVar;
        lVar.setOnCloseRequestedListener(new Runnable(this) { // from class: dy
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
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null) {
                            p01 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = p01.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                o01 o01Var = (o01) obj;
                                                if (o01Var.J == oVar2) {
                                                    z = P.h(i2, o01Var, true);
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
                        gy gyVar2 = mVar.e;
                        mVar.f.l(false, false);
                        zx zxVar = mVar.r;
                        if (zxVar != null) {
                            zxVar.a.setTranslationY(((gyVar2.getTopActionBarOffsetY() + (-gyVar2.getOffsetY())) - gyVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.P.d0();
                        break;
                }
            }
        });
        lVar.setWebViewProgressListener(new ey(this, b));
        lVar.setDelegate(new hy(this));
        lVar.setWebViewScrollListener(new g4a((Object) this, (byte) 6));
        gyVar.addView(lVar, tzg.c(-1.0f, -1));
        gyVar.setScrollEndListener(new Runnable(this) { // from class: dy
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
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null) {
                            p01 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = p01.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                o01 o01Var = (o01) obj;
                                                if (o01Var.J == oVar2) {
                                                    z = P.h(i2, o01Var, true);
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
                        gy gyVar2 = mVar.e;
                        mVar.f.l(false, false);
                        zx zxVar = mVar.r;
                        if (zxVar != null) {
                            zxVar.a.setTranslationY(((gyVar2.getTopActionBarOffsetY() + (-gyVar2.getOffsetY())) - gyVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.P.d0();
                        break;
                }
            }
        });
        gyVar.setDelegate(new l0(this, (byte) 22));
        final byte b3 = 2;
        gyVar.setScrollListener(new Runnable(this) { // from class: dy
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
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null) {
                            p01 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = p01.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                o01 o01Var = (o01) obj;
                                                if (o01Var.J == oVar2) {
                                                    z = P.h(i2, o01Var, true);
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
                        gy gyVar2 = mVar.e;
                        mVar.f.l(false, false);
                        zx zxVar = mVar.r;
                        if (zxVar != null) {
                            zxVar.a.setTranslationY(((gyVar2.getTopActionBarOffsetY() + (-gyVar2.getOffsetY())) - gyVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.P.d0();
                        break;
                }
            }
        });
        gyVar.setTopActionBarOffsetY(an.M(56.0f) + an.m);
        addView(gyVar, tzg.c(-1.0f, -1));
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
        int i = ord.yl;
        this.x = ord.v0(null, i, false);
        int v0 = ord.v0(null, i, false);
        this.y = v0;
        this.H = v0;
        zx zxVar = this.r;
        if (zxVar != null) {
            zxVar.b(an.B(v0) <= 0.721f, true);
            this.r.setBackgroundColor(this.y);
            zx zxVar2 = this.r;
            this.n = false;
            an.Y3(zxVar2, false, 1.0f, true, false);
        }
        bz bzVar = this.c;
        bzVar.I = null;
        bzVar.e.clear();
        bzVar.f.clear();
        bzVar.s.clear();
        bzVar.w.clear();
        bzVar.h.clear();
        bzVar.r.clear();
        bzVar.n.clear();
        bzVar.y.clear();
        bzVar.x.clear();
        bzVar.J = null;
        bzVar.f();
        invalidate();
    }

    public final boolean b() {
        return this.a == 0;
    }

    public final boolean c() {
        bz bzVar;
        TLRPC.WebPage webPage;
        TL_iv.Page page;
        return (e() || (bzVar = this.c) == null || (webPage = bzVar.I) == null || (page = webPage.cached_page) == null || page.local == null) ? false : true;
    }

    public final boolean d() {
        cy0 webView;
        String r;
        return e() && (webView = getWebView()) != null && (r = hy0.r(webView.getUrl())) != null && hy0.n(Uri.parse(r));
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
            qy qyVar = this.P.O;
            this.d.g1(qyVar != null ? 1 : 0, qyVar != null ? an.M(32.0f) : 0);
        } else if (e()) {
            gy gyVar = this.e;
            gyVar.setSwipeOffsetY(gyVar.getTopActionBarOffsetY() + (-gyVar.getOffsetY()));
        }
    }

    public final void g(int i, boolean z) {
        o oVar = this.P;
        qy qyVar = oVar.O;
        if (z) {
            int s = ord.s(ord.v0(null, ord.yl, false), i);
            this.x = s;
            if (this == oVar.y0[0]) {
                if (pxa.q0) {
                    oVar.l0.d(s, true);
                }
                if (qyVar != null) {
                    qyVar.u();
                }
            }
        } else {
            int s2 = ord.s(-1, i);
            this.y = s2;
            if (this == oVar.y0[0]) {
                if (pxa.q0) {
                    oVar.l0.setMenuColors(s2);
                }
                if (qyVar != null) {
                    qyVar.u();
                }
            }
        }
        oVar.d0();
    }

    public int getActionBarColor() {
        return (e() && pxa.q0) ? this.x : ord.v0(null, ord.yl, false);
    }

    public bz getAdapter() {
        return this.c;
    }

    public int getBackgroundColor() {
        return (e() && pxa.q0) ? this.n ? ord.v0(null, ord.yl, false) : this.y : ord.v0(null, ord.yl, false);
    }

    public float getListTop() {
        int i;
        if (!b()) {
            if (e()) {
                return this.e.getTranslationY();
            }
            return 0.0f;
        }
        fy fyVar = this.b;
        float height = fyVar.getHeight();
        for (int i2 = 0; i2 < fyVar.getChildCount(); i2++) {
            View childAt = fyVar.getChildAt(i2);
            if (fyVar.getLayoutManager() == null) {
                i = 0;
            } else {
                fyVar.getLayoutManager().getClass();
                i = RecyclerView.X(childAt).f;
            }
            height = i == 2147483646 ? Math.min(height, childAt.getBottom()) : Math.min(height, childAt.getTop());
        }
        return height;
    }

    public oo9 getListView() {
        return this.b;
    }

    public float getProgress() {
        cy0 webView;
        qy qyVar = this.P.O;
        if (b()) {
            float f = this.N;
            if (f >= 0.0f) {
                return f;
            }
            xh6 xh6Var = this.d;
            int K0 = xh6Var.K0();
            if (xh6Var.m(K0) != null) {
                int[] iArr = this.c.N;
                fy fyVar = this.b;
                if (iArr != null) {
                    int i = K0 - 1;
                    return Utilities.l((((i < 0 || i >= iArr.length) ? 0 : iArr[i]) + ((K0 != 0 || qyVar == null) ? -r4.getTop() : 0)) / Math.max(1, r5.O - fyVar.getHeight()));
                }
                int M0 = xh6Var.M0();
                if (qyVar != null) {
                    if (K0 < 1) {
                        K0 = 1;
                    }
                    if (M0 < 1) {
                        M0 = 1;
                    }
                }
                int A = xh6Var.A() - 2;
                View m = M0 >= A ? xh6Var.m(A) : xh6Var.m(K0);
                if (m != null) {
                    float width = getWidth() / (r0 - 1);
                    float measuredHeight = m.getMeasuredHeight();
                    return ((K0 * width) + (M0 >= A ? (((A - K0) * width) * (fyVar.getMeasuredHeight() - m.getTop())) / measuredHeight : (1.0f - ((Math.min(0, m.getTop() - fyVar.getPaddingTop()) + measuredHeight) / measuredHeight)) * width)) / getWidth();
                }
            }
        } else if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getScrollProgress();
        }
        return 0.0f;
    }

    public String getSubtitle() {
        cy0 webView;
        tv tvVar;
        if (!e() || (webView = this.f.getWebView()) == null) {
            return "";
        }
        if (TextUtils.equals(this.K, webView.getUrl())) {
            return this.L;
        }
        try {
            String url = webView.getUrl();
            this.K = url;
            Uri parse = Uri.parse(hy0.r(url));
            String uri = (parse.getScheme() == null || !(parse.getScheme().equalsIgnoreCase("http") || parse.getScheme().equalsIgnoreCase("https"))) ? parse.toString() : parse.getSchemeSpecificPart();
            try {
                if (!d()) {
                    try {
                        Uri parse2 = Uri.parse(uri);
                        if (parse2.getHost() != null) {
                            parse = parse2;
                        }
                        String a = g31.a(parse.getHost());
                        String[] split = a.split("\\.");
                        if (split.length > 2 && (tvVar = this.P.l0) != null && ns5.h(a, tvVar.I) > an.q.x - an.M(162.0f)) {
                            a = split[split.length - 2] + '.' + split[split.length - 1];
                        }
                        uri = g31.x(parse, null, "", a, null);
                    } catch (Exception e) {
                        mk4.g(e, false);
                    }
                    uri = URLDecoder.decode(uri.replaceAll("\\+", "%2b"), "UTF-8");
                }
            } catch (Exception e2) {
                mk4.g(e2, true);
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
        cy0 webView;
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

    public hy0 getWebContainer() {
        return this.f;
    }

    public cy0 getWebView() {
        l lVar = this.f;
        if (lVar != null) {
            return lVar.getWebView();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        zx zxVar;
        super.onAttachedToWindow();
        if (!this.n || (zxVar = this.r) == null) {
            return;
        }
        int i = ord.yl;
        zxVar.b(an.B(ord.v0(null, i, false)) <= 0.721f, false);
        qsd.h(i, null, this.r);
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
            oVar.V((int) (((an.M(56.0f) - oVar.j0.h) * (f / getMeasuredWidth())) + oVar.j0.h));
        }
        qy qyVar = oVar.O;
        if (qyVar != null) {
            qyVar.A();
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

    public void setWeb(wx wxVar) {
        wx wxVar2 = this.O;
        if (wxVar2 != wxVar) {
            if (wxVar2 != null) {
                wxVar2.c(this);
            }
            this.O = wxVar;
            if (wxVar != null) {
                cy0 cy0Var = wxVar.b;
                l lVar = this.f;
                if (cy0Var != null) {
                    cy0Var.onResume();
                    lVar.L(mfe.w0, wxVar.b, wxVar.d, wxVar.x, false);
                    g(wxVar.q, true);
                    g(wxVar.r, false);
                } else {
                    String str = wxVar.x;
                    if (str != null) {
                        lVar.q(mfe.w0, str, false);
                    }
                }
            }
            x4f x4fVar = this.I;
            if (x4fVar != null) {
                x4fVar.a();
                x4f x4fVar2 = this.I;
                TLRPC.TL_webPage tL_webPage = x4fVar2.j;
                if (tL_webPage != null) {
                    z4f.o(tL_webPage);
                    x4fVar2.j = null;
                }
                this.I = null;
            }
        }
    }
}
