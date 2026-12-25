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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class m extends FrameLayout {
    public int H;
    public hkd I;
    public boolean J;
    public String K;
    public String L;
    public boolean M;
    public float N;
    public yx O;
    public final /* synthetic */ o P;
    public int a;
    public final hy b;
    public final dz c;
    public final bi6 d;
    public final iy e;
    public final l f;
    public boolean h;
    public boolean n;
    public cy r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, Activity activity) {
        super(activity);
        this.P = oVar;
        int i = d7c.yl;
        final byte b = 0;
        this.x = d7c.v0(null, i, false);
        int v0 = d7c.v0(null, i, false);
        this.y = v0;
        this.H = v0;
        this.J = false;
        this.N = -1.0f;
        hy hyVar = new hy(this, activity);
        this.b = hyVar;
        hyVar.setClipToPadding(false);
        hyVar.setPadding(0, cn.M(56.0f), 0, 0);
        hyVar.setTopGlowOffset(cn.M(56.0f));
        ((rh3) hyVar.getItemAnimator()).C = false;
        final byte b2 = 1;
        dz dzVar = new dz(oVar, activity, oVar.O != null);
        this.c = dzVar;
        hyVar.setAdapter(dzVar);
        bi6 bi6Var = new bi6(1, false);
        this.d = bi6Var;
        hyVar.setLayoutManager(bi6Var);
        hyVar.setOnScrollListener(new x(this, (byte) 5));
        addView(hyVar, eff.c(-1.0f, -1));
        iy iyVar = new iy(getContext());
        this.e = iyVar;
        iyVar.setShouldWaitWebViewScroll(true);
        iyVar.setFullSize(true);
        iyVar.setAllowFullSizeSwipe(true);
        l lVar = new l(this, getContext(), d7c.v0(null, d7c.X5, false));
        this.f = lVar;
        lVar.setOnCloseRequestedListener(new Runnable(this) { // from class: fy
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
                            u01 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = u01.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                t01 t01Var = (t01) obj;
                                                if (t01Var.J == oVar2) {
                                                    z = P.h(i2, t01Var, true);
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
                        iy iyVar2 = mVar.e;
                        mVar.f.l(false, false);
                        cy cyVar = mVar.r;
                        if (cyVar != null) {
                            cyVar.a.setTranslationY(((iyVar2.getTopActionBarOffsetY() + (-iyVar2.getOffsetY())) - iyVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.P.d0();
                        break;
                }
            }
        });
        lVar.setWebViewProgressListener(new gy(this, b));
        lVar.setDelegate(new jy(this));
        lVar.setWebViewScrollListener(new m3a((Object) this, (byte) 6));
        iyVar.addView(lVar, eff.c(-1.0f, -1));
        iyVar.setScrollEndListener(new Runnable(this) { // from class: fy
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
                            u01 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = u01.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                t01 t01Var = (t01) obj;
                                                if (t01Var.J == oVar2) {
                                                    z = P.h(i2, t01Var, true);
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
                        iy iyVar2 = mVar.e;
                        mVar.f.l(false, false);
                        cy cyVar = mVar.r;
                        if (cyVar != null) {
                            cyVar.a.setTranslationY(((iyVar2.getTopActionBarOffsetY() + (-iyVar2.getOffsetY())) - iyVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.P.d0();
                        break;
                }
            }
        });
        iyVar.setDelegate(new l0(this, (byte) 22));
        final byte b3 = 2;
        iyVar.setScrollListener(new Runnable(this) { // from class: fy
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
                            u01 P = launchActivity.P();
                            if (P != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = u01.O;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                t01 t01Var = (t01) obj;
                                                if (t01Var.J == oVar2) {
                                                    z = P.h(i2, t01Var, true);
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
                        iy iyVar2 = mVar.e;
                        mVar.f.l(false, false);
                        cy cyVar = mVar.r;
                        if (cyVar != null) {
                            cyVar.a.setTranslationY(((iyVar2.getTopActionBarOffsetY() + (-iyVar2.getOffsetY())) - iyVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.P.d0();
                        break;
                }
            }
        });
        iyVar.setTopActionBarOffsetY(cn.M(56.0f) + cn.m);
        addView(iyVar, eff.c(-1.0f, -1));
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
        int i = d7c.yl;
        this.x = d7c.v0(null, i, false);
        int v0 = d7c.v0(null, i, false);
        this.y = v0;
        this.H = v0;
        cy cyVar = this.r;
        if (cyVar != null) {
            cyVar.b(cn.B(v0) <= 0.721f, true);
            this.r.setBackgroundColor(this.y);
            cy cyVar2 = this.r;
            this.n = false;
            cn.X3(cyVar2, false, 1.0f, true, false);
        }
        dz dzVar = this.c;
        dzVar.I = null;
        dzVar.e.clear();
        dzVar.f.clear();
        dzVar.s.clear();
        dzVar.w.clear();
        dzVar.h.clear();
        dzVar.r.clear();
        dzVar.n.clear();
        dzVar.y.clear();
        dzVar.x.clear();
        dzVar.J = null;
        dzVar.f();
        invalidate();
    }

    public final boolean b() {
        return this.a == 0;
    }

    public final boolean c() {
        dz dzVar;
        TLRPC.WebPage webPage;
        TL_iv.Page page;
        return (e() || (dzVar = this.c) == null || (webPage = dzVar.I) == null || (page = webPage.cached_page) == null || page.local == null) ? false : true;
    }

    public final boolean d() {
        gy0 webView;
        String r;
        return e() && (webView = getWebView()) != null && (r = ly0.r(webView.getUrl())) != null && ly0.n(Uri.parse(r));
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
            sy syVar = this.P.O;
            this.d.g1(syVar != null ? 1 : 0, syVar != null ? cn.M(32.0f) : 0);
        } else if (e()) {
            iy iyVar = this.e;
            iyVar.setSwipeOffsetY(iyVar.getTopActionBarOffsetY() + (-iyVar.getOffsetY()));
        }
    }

    public final void g(int i, boolean z) {
        o oVar = this.P;
        sy syVar = oVar.O;
        if (z) {
            int s = d7c.s(d7c.v0(null, d7c.yl, false), i);
            this.x = s;
            if (this == oVar.y0[0]) {
                if (xwa.q0) {
                    oVar.l0.d(s, true);
                }
                if (syVar != null) {
                    syVar.u();
                }
            }
        } else {
            int s2 = d7c.s(-1, i);
            this.y = s2;
            if (this == oVar.y0[0]) {
                if (xwa.q0) {
                    oVar.l0.setMenuColors(s2);
                }
                if (syVar != null) {
                    syVar.u();
                }
            }
        }
        oVar.d0();
    }

    public int getActionBarColor() {
        return (e() && xwa.q0) ? this.x : d7c.v0(null, d7c.yl, false);
    }

    public dz getAdapter() {
        return this.c;
    }

    public int getBackgroundColor() {
        return (e() && xwa.q0) ? this.n ? d7c.v0(null, d7c.yl, false) : this.y : d7c.v0(null, d7c.yl, false);
    }

    public float getListTop() {
        int i;
        if (!b()) {
            if (e()) {
                return this.e.getTranslationY();
            }
            return 0.0f;
        }
        hy hyVar = this.b;
        float height = hyVar.getHeight();
        for (int i2 = 0; i2 < hyVar.getChildCount(); i2++) {
            View childAt = hyVar.getChildAt(i2);
            if (hyVar.getLayoutManager() == null) {
                i = 0;
            } else {
                hyVar.getLayoutManager().getClass();
                i = RecyclerView.X(childAt).f;
            }
            height = i == 2147483646 ? Math.min(height, childAt.getBottom()) : Math.min(height, childAt.getTop());
        }
        return height;
    }

    public un9 getListView() {
        return this.b;
    }

    public float getProgress() {
        gy0 webView;
        sy syVar = this.P.O;
        if (b()) {
            float f = this.N;
            if (f >= 0.0f) {
                return f;
            }
            bi6 bi6Var = this.d;
            int K0 = bi6Var.K0();
            if (bi6Var.m(K0) != null) {
                int[] iArr = this.c.N;
                hy hyVar = this.b;
                if (iArr != null) {
                    int i = K0 - 1;
                    return Utilities.l((((i < 0 || i >= iArr.length) ? 0 : iArr[i]) + ((K0 != 0 || syVar == null) ? -r4.getTop() : 0)) / Math.max(1, r5.O - hyVar.getHeight()));
                }
                int M0 = bi6Var.M0();
                if (syVar != null) {
                    if (K0 < 1) {
                        K0 = 1;
                    }
                    if (M0 < 1) {
                        M0 = 1;
                    }
                }
                int A = bi6Var.A() - 2;
                View m = M0 >= A ? bi6Var.m(A) : bi6Var.m(K0);
                if (m != null) {
                    float width = getWidth() / (r0 - 1);
                    float measuredHeight = m.getMeasuredHeight();
                    return ((K0 * width) + (M0 >= A ? (((A - K0) * width) * (hyVar.getMeasuredHeight() - m.getTop())) / measuredHeight : (1.0f - ((Math.min(0, m.getTop() - hyVar.getPaddingTop()) + measuredHeight) / measuredHeight)) * width)) / getWidth();
                }
            }
        } else if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getScrollProgress();
        }
        return 0.0f;
    }

    public String getSubtitle() {
        gy0 webView;
        vv vvVar;
        if (!e() || (webView = this.f.getWebView()) == null) {
            return "";
        }
        if (TextUtils.equals(this.K, webView.getUrl())) {
            return this.L;
        }
        try {
            String url = webView.getUrl();
            this.K = url;
            Uri parse = Uri.parse(ly0.r(url));
            String uri = (parse.getScheme() == null || !(parse.getScheme().equalsIgnoreCase("http") || parse.getScheme().equalsIgnoreCase("https"))) ? parse.toString() : parse.getSchemeSpecificPart();
            try {
                if (!d()) {
                    try {
                        Uri parse2 = Uri.parse(uri);
                        if (parse2.getHost() != null) {
                            parse = parse2;
                        }
                        String a = k31.a(parse.getHost());
                        String[] split = a.split("\\.");
                        if (split.length > 2 && (vvVar = this.P.l0) != null && ss5.h(a, vvVar.I) > cn.q.x - cn.M(162.0f)) {
                            a = split[split.length - 2] + '.' + split[split.length - 1];
                        }
                        uri = k31.x(parse, null, "", a, null);
                    } catch (Exception e) {
                        rk4.g(e, false);
                    }
                    uri = URLDecoder.decode(uri.replaceAll("\\+", "%2b"), "UTF-8");
                }
            } catch (Exception e2) {
                rk4.g(e2, true);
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
        gy0 webView;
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

    public ly0 getWebContainer() {
        return this.f;
    }

    public gy0 getWebView() {
        l lVar = this.f;
        if (lVar != null) {
            return lVar.getWebView();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        cy cyVar;
        super.onAttachedToWindow();
        if (!this.n || (cyVar = this.r) == null) {
            return;
        }
        int i = d7c.yl;
        cyVar.b(cn.B(d7c.v0(null, i, false)) <= 0.721f, false);
        f8c.h(i, null, this.r);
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
            oVar.V((int) (((cn.M(56.0f) - oVar.j0.h) * (f / getMeasuredWidth())) + oVar.j0.h));
        }
        sy syVar = oVar.O;
        if (syVar != null) {
            syVar.A();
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

    public void setWeb(yx yxVar) {
        yx yxVar2 = this.O;
        if (yxVar2 != yxVar) {
            if (yxVar2 != null) {
                yxVar2.c(this);
            }
            this.O = yxVar;
            if (yxVar != null) {
                gy0 gy0Var = yxVar.b;
                if (gy0Var != null) {
                    gy0Var.onResume();
                    this.f.L(yuc.w0, yxVar.b, yxVar.d, yxVar.x, false);
                    g(yxVar.q, true);
                    g(yxVar.r, false);
                } else {
                    String str = yxVar.x;
                    if (str != null) {
                        this.f.q(yuc.w0, str, false);
                    }
                }
            }
            hkd hkdVar = this.I;
            if (hkdVar != null) {
                hkdVar.a();
                hkd hkdVar2 = this.I;
                TLRPC.TL_webPage tL_webPage = hkdVar2.j;
                if (tL_webPage != null) {
                    jkd.o(tL_webPage);
                    hkdVar2.j = null;
                }
                this.I = null;
            }
        }
    }
}
