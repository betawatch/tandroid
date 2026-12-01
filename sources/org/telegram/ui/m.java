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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class m extends FrameLayout {
    public int E;
    public i3d F;
    public boolean G;
    public String H;
    public String I;
    public boolean J;
    public float K;
    public yv L;
    public final /* synthetic */ o M;
    public int a;
    public final gw b;
    public final cx c;
    public final a86 d;
    public final hw e;
    public final l f;
    public boolean h;
    public boolean n;
    public bw r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, Activity activity) {
        super(activity);
        this.M = oVar;
        int i = etb.Gl;
        final byte b = 0;
        this.x = etb.w0(null, i, false);
        int w0 = etb.w0(null, i, false);
        this.y = w0;
        this.E = w0;
        this.G = false;
        this.K = -1.0f;
        gw gwVar = new gw(this, activity);
        this.b = gwVar;
        gwVar.setClipToPadding(false);
        gwVar.setPadding(0, gl.M(56.0f), 0, 0);
        gwVar.setTopGlowOffset(gl.M(56.0f));
        ((fd3) gwVar.getItemAnimator()).C = false;
        final byte b2 = 1;
        cx cxVar = new cx(oVar, activity, oVar.L != null);
        this.c = cxVar;
        gwVar.setAdapter(cxVar);
        a86 a86Var = new a86(1, false);
        this.d = a86Var;
        gwVar.setLayoutManager(a86Var);
        gwVar.setOnScrollListener(new y(this, (byte) 4));
        addView(gwVar, vxe.c(-1.0f, -1));
        hw hwVar = new hw(getContext());
        this.e = hwVar;
        hwVar.setShouldWaitWebViewScroll(true);
        hwVar.setFullSize(true);
        hwVar.setAllowFullSizeSwipe(true);
        l lVar = new l(this, getContext(), etb.w0(null, etb.d6, false));
        this.f = lVar;
        lVar.setOnCloseRequestedListener(new Runnable(this) { // from class: ew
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
                            ky0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = ky0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                jy0 jy0Var = (jy0) obj;
                                                if (jy0Var.J == oVar2) {
                                                    z = O.h(i2, jy0Var, true);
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
                        hw hwVar2 = mVar.e;
                        mVar.f.l(false, false);
                        bw bwVar = mVar.r;
                        if (bwVar != null) {
                            bwVar.a.setTranslationY(((hwVar2.getTopActionBarOffsetY() + (-hwVar2.getOffsetY())) - hwVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        break;
                }
            }
        });
        lVar.setWebViewProgressListener(new fw(this, b));
        lVar.setDelegate(new iw(this));
        lVar.setWebViewScrollListener(new vr9((Object) this, (byte) 6));
        hwVar.addView(lVar, vxe.c(-1.0f, -1));
        hwVar.setScrollEndListener(new Runnable(this) { // from class: ew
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
                            ky0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = ky0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                jy0 jy0Var = (jy0) obj;
                                                if (jy0Var.J == oVar2) {
                                                    z = O.h(i2, jy0Var, true);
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
                        hw hwVar2 = mVar.e;
                        mVar.f.l(false, false);
                        bw bwVar = mVar.r;
                        if (bwVar != null) {
                            bwVar.a.setTranslationY(((hwVar2.getTopActionBarOffsetY() + (-hwVar2.getOffsetY())) - hwVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        break;
                }
            }
        });
        hwVar.setDelegate(new m0(this, (byte) 20));
        final byte b3 = 2;
        hwVar.setScrollListener(new Runnable(this) { // from class: ew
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
                            ky0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = ky0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                jy0 jy0Var = (jy0) obj;
                                                if (jy0Var.J == oVar2) {
                                                    z = O.h(i2, jy0Var, true);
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
                        hw hwVar2 = mVar.e;
                        mVar.f.l(false, false);
                        bw bwVar = mVar.r;
                        if (bwVar != null) {
                            bwVar.a.setTranslationY(((hwVar2.getTopActionBarOffsetY() + (-hwVar2.getOffsetY())) - hwVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        break;
                }
            }
        });
        hwVar.setTopActionBarOffsetY(gl.M(56.0f) + gl.m);
        addView(hwVar, vxe.c(-1.0f, -1));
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
        int i = etb.Gl;
        this.x = etb.w0(null, i, false);
        int w0 = etb.w0(null, i, false);
        this.y = w0;
        this.E = w0;
        bw bwVar = this.r;
        if (bwVar != null) {
            bwVar.b(gl.B(w0) <= 0.721f, true);
            this.r.setBackgroundColor(this.y);
            bw bwVar2 = this.r;
            this.n = false;
            gl.U3(bwVar2, false, 1.0f, true, false);
        }
        cx cxVar = this.c;
        cxVar.F = null;
        cxVar.e.clear();
        cxVar.f.clear();
        cxVar.s.clear();
        cxVar.w.clear();
        cxVar.h.clear();
        cxVar.r.clear();
        cxVar.n.clear();
        cxVar.y.clear();
        cxVar.x.clear();
        cxVar.G = null;
        cxVar.f();
        invalidate();
    }

    public final boolean b() {
        return this.a == 0;
    }

    public final boolean c() {
        cx cxVar;
        TLRPC.WebPage webPage;
        TL_iv.Page page;
        return (e() || (cxVar = this.c) == null || (webPage = cxVar.F) == null || (page = webPage.cached_page) == null || page.local == null) ? false : true;
    }

    public final boolean d() {
        yv0 webView;
        String r;
        return e() && (webView = getWebView()) != null && (r = cw0.r(webView.getUrl())) != null && cw0.n(Uri.parse(r));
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
            rw rwVar = this.M.L;
            this.d.g1(rwVar != null ? 1 : 0, rwVar != null ? gl.M(32.0f) : 0);
        } else if (e()) {
            hw hwVar = this.e;
            hwVar.setSwipeOffsetY(hwVar.getTopActionBarOffsetY() + (-hwVar.getOffsetY()));
        }
    }

    public final void g(int i, boolean z) {
        o oVar = this.M;
        rw rwVar = oVar.L;
        if (z) {
            int v = etb.v(etb.w0(null, etb.Gl, false), i);
            this.x = v;
            if (this == oVar.v0[0]) {
                if (wja.s0) {
                    oVar.i0.d(v, true);
                }
                if (rwVar != null) {
                    rwVar.u();
                }
            }
        } else {
            int v2 = etb.v(-1, i);
            this.y = v2;
            if (this == oVar.v0[0]) {
                if (wja.s0) {
                    oVar.i0.setMenuColors(v2);
                }
                if (rwVar != null) {
                    rwVar.u();
                }
            }
        }
        oVar.d0();
    }

    public int getActionBarColor() {
        return (e() && wja.s0) ? this.x : etb.w0(null, etb.Gl, false);
    }

    public cx getAdapter() {
        return this.c;
    }

    public int getBackgroundColor() {
        return (e() && wja.s0) ? this.n ? etb.w0(null, etb.Gl, false) : this.y : etb.w0(null, etb.Gl, false);
    }

    public float getListTop() {
        int i;
        if (!b()) {
            if (e()) {
                return this.e.getTranslationY();
            }
            return 0.0f;
        }
        gw gwVar = this.b;
        float height = gwVar.getHeight();
        for (int i2 = 0; i2 < gwVar.getChildCount(); i2++) {
            View childAt = gwVar.getChildAt(i2);
            if (gwVar.getLayoutManager() == null) {
                i = 0;
            } else {
                gwVar.getLayoutManager().getClass();
                i = RecyclerView.V(childAt).f;
            }
            height = i == 2147483646 ? Math.min(height, childAt.getBottom()) : Math.min(height, childAt.getTop());
        }
        return height;
    }

    public ub9 getListView() {
        return this.b;
    }

    public float getProgress() {
        yv0 webView;
        rw rwVar = this.M.L;
        if (b()) {
            float f = this.K;
            if (f >= 0.0f) {
                return f;
            }
            a86 a86Var = this.d;
            int K0 = a86Var.K0();
            if (a86Var.m(K0) != null) {
                int[] iArr = this.c.K;
                gw gwVar = this.b;
                if (iArr != null) {
                    int i = K0 - 1;
                    return Utilities.l((((i < 0 || i >= iArr.length) ? 0 : iArr[i]) + ((K0 != 0 || rwVar == null) ? -r4.getTop() : 0)) / Math.max(1, r5.L - gwVar.getHeight()));
                }
                int M0 = a86Var.M0();
                if (rwVar != null) {
                    if (K0 < 1) {
                        K0 = 1;
                    }
                    if (M0 < 1) {
                        M0 = 1;
                    }
                }
                int A = a86Var.A() - 2;
                View m = M0 >= A ? a86Var.m(A) : a86Var.m(K0);
                if (m != null) {
                    float width = getWidth() / (r0 - 1);
                    float measuredHeight = m.getMeasuredHeight();
                    return ((K0 * width) + (M0 >= A ? (((A - K0) * width) * (gwVar.getMeasuredHeight() - m.getTop())) / measuredHeight : (1.0f - ((Math.min(0, m.getTop() - gwVar.getPaddingTop()) + measuredHeight) / measuredHeight)) * width)) / getWidth();
                }
            }
        } else if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getScrollProgress();
        }
        return 0.0f;
    }

    public String getSubtitle() {
        yv0 webView;
        vt vtVar;
        if (!e() || (webView = this.f.getWebView()) == null) {
            return "";
        }
        if (TextUtils.equals(this.H, webView.getUrl())) {
            return this.I;
        }
        try {
            String url = webView.getUrl();
            this.H = url;
            Uri parse = Uri.parse(cw0.r(url));
            String uri = (parse.getScheme() == null || !(parse.getScheme().equalsIgnoreCase("http") || parse.getScheme().equalsIgnoreCase("https"))) ? parse.toString() : parse.getSchemeSpecificPart();
            try {
                if (!d()) {
                    try {
                        Uri parse2 = Uri.parse(uri);
                        if (parse2.getHost() != null) {
                            parse = parse2;
                        }
                        String a = y01.a(parse.getHost());
                        String[] split = a.split("\\.");
                        if (split.length > 2 && (vtVar = this.M.i0) != null && kj5.h(a, vtVar.F) > gl.q.x - gl.M(162.0f)) {
                            a = split[split.length - 2] + '.' + split[split.length - 1];
                        }
                        uri = y01.x(parse, null, "", a, null);
                    } catch (Exception e) {
                        zd4.g(e, false);
                    }
                    uri = URLDecoder.decode(uri.replaceAll("\\+", "%2b"), "UTF-8");
                }
            } catch (Exception e2) {
                zd4.g(e2, true);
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
        yv0 webView;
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

    public cw0 getWebContainer() {
        return this.f;
    }

    public yv0 getWebView() {
        l lVar = this.f;
        if (lVar != null) {
            return lVar.getWebView();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        bw bwVar;
        super.onAttachedToWindow();
        if (!this.n || (bwVar = this.r) == null) {
            return;
        }
        int i = etb.Gl;
        bwVar.b(gl.B(etb.w0(null, i, false)) <= 0.721f, false);
        cub.h(i, null, this.r);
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
            oVar.V((int) (((gl.M(56.0f) - oVar.g0.h) * (f / getMeasuredWidth())) + oVar.g0.h));
        }
        rw rwVar = oVar.L;
        if (rwVar != null) {
            rwVar.A();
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

    public void setWeb(yv yvVar) {
        yv yvVar2 = this.L;
        if (yvVar2 != yvVar) {
            if (yvVar2 != null) {
                yvVar2.c(this);
            }
            this.L = yvVar;
            if (yvVar != null) {
                yv0 yv0Var = yvVar.b;
                l lVar = this.f;
                if (yv0Var != null) {
                    yv0Var.onResume();
                    lVar.L(dgc.t0, yvVar.b, yvVar.d, yvVar.x, false);
                    g(yvVar.q, true);
                    g(yvVar.r, false);
                } else {
                    String str = yvVar.x;
                    if (str != null) {
                        lVar.q(dgc.t0, str, false);
                    }
                }
            }
            i3d i3dVar = this.F;
            if (i3dVar != null) {
                i3dVar.a();
                i3d i3dVar2 = this.F;
                TLRPC.TL_webPage tL_webPage = i3dVar2.j;
                if (tL_webPage != null) {
                    k3d.o(tL_webPage);
                    i3dVar2.j = null;
                }
                this.F = null;
            }
        }
    }
}
