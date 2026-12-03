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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class m extends FrameLayout {
    public int E;
    public h4d F;
    public boolean G;
    public String H;
    public String I;
    public boolean J;
    public float K;
    public mw L;
    public final /* synthetic */ o M;
    public int a;
    public final uw b;
    public final qx c;
    public final w86 d;
    public final vw e;
    public final l f;
    public boolean h;
    public boolean n;
    public pw r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, Activity activity) {
        super(activity);
        this.M = oVar;
        int i = wtb.Gl;
        final byte b = 0;
        this.x = wtb.w0(null, i, false);
        int w0 = wtb.w0(null, i, false);
        this.y = w0;
        this.E = w0;
        this.G = false;
        this.K = -1.0f;
        uw uwVar = new uw(this, activity);
        this.b = uwVar;
        uwVar.setClipToPadding(false);
        uwVar.setPadding(0, pl.M(56.0f), 0, 0);
        uwVar.setTopGlowOffset(pl.M(56.0f));
        ((zd3) uwVar.getItemAnimator()).C = false;
        final byte b2 = 1;
        qx qxVar = new qx(oVar, activity, oVar.L != null);
        this.c = qxVar;
        uwVar.setAdapter(qxVar);
        w86 w86Var = new w86(1, false);
        this.d = w86Var;
        uwVar.setLayoutManager(w86Var);
        uwVar.setOnScrollListener(new y(this, (byte) 4));
        addView(uwVar, sye.c(-1.0f, -1));
        vw vwVar = new vw(getContext());
        this.e = vwVar;
        vwVar.setShouldWaitWebViewScroll(true);
        vwVar.setFullSize(true);
        vwVar.setAllowFullSizeSwipe(true);
        l lVar = new l(this, getContext(), wtb.w0(null, wtb.d6, false));
        this.f = lVar;
        lVar.setOnCloseRequestedListener(new Runnable(this) { // from class: sw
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
                            xy0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = xy0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                wy0 wy0Var = (wy0) obj;
                                                if (wy0Var.J == oVar2) {
                                                    z = O.h(i2, wy0Var, true);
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
                        vw vwVar2 = mVar.e;
                        mVar.f.l(false, false);
                        pw pwVar = mVar.r;
                        if (pwVar != null) {
                            pwVar.a.setTranslationY(((vwVar2.getTopActionBarOffsetY() + (-vwVar2.getOffsetY())) - vwVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        break;
                }
            }
        });
        lVar.setWebViewProgressListener(new tw(this, b));
        lVar.setDelegate(new ww(this));
        lVar.setWebViewScrollListener(new ls9((Object) this, (byte) 6));
        vwVar.addView(lVar, sye.c(-1.0f, -1));
        vwVar.setScrollEndListener(new Runnable(this) { // from class: sw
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
                            xy0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = xy0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                wy0 wy0Var = (wy0) obj;
                                                if (wy0Var.J == oVar2) {
                                                    z = O.h(i2, wy0Var, true);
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
                        vw vwVar2 = mVar.e;
                        mVar.f.l(false, false);
                        pw pwVar = mVar.r;
                        if (pwVar != null) {
                            pwVar.a.setTranslationY(((vwVar2.getTopActionBarOffsetY() + (-vwVar2.getOffsetY())) - vwVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        break;
                }
            }
        });
        vwVar.setDelegate(new m0(this, (byte) 20));
        final byte b3 = 2;
        vwVar.setScrollListener(new Runnable(this) { // from class: sw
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
                            xy0 O = launchActivity.O();
                            if (O != null) {
                                int i2 = 0;
                                while (true) {
                                    HashMap hashMap = xy0.L;
                                    if (i2 < hashMap.size()) {
                                        ArrayList arrayList = (ArrayList) hashMap.get(Integer.valueOf(i2));
                                        if (arrayList != null) {
                                            int size = arrayList.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                wy0 wy0Var = (wy0) obj;
                                                if (wy0Var.J == oVar2) {
                                                    z = O.h(i2, wy0Var, true);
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
                        vw vwVar2 = mVar.e;
                        mVar.f.l(false, false);
                        pw pwVar = mVar.r;
                        if (pwVar != null) {
                            pwVar.a.setTranslationY(((vwVar2.getTopActionBarOffsetY() + (-vwVar2.getOffsetY())) - vwVar2.getSwipeOffsetY()) / 2.0f);
                        }
                        mVar.M.d0();
                        break;
                }
            }
        });
        vwVar.setTopActionBarOffsetY(pl.M(56.0f) + pl.m);
        addView(vwVar, sye.c(-1.0f, -1));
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
        int i = wtb.Gl;
        this.x = wtb.w0(null, i, false);
        int w0 = wtb.w0(null, i, false);
        this.y = w0;
        this.E = w0;
        pw pwVar = this.r;
        if (pwVar != null) {
            pwVar.b(pl.B(w0) <= 0.721f, true);
            this.r.setBackgroundColor(this.y);
            pw pwVar2 = this.r;
            this.n = false;
            pl.V3(pwVar2, false, 1.0f, true, false);
        }
        qx qxVar = this.c;
        qxVar.F = null;
        qxVar.e.clear();
        qxVar.f.clear();
        qxVar.s.clear();
        qxVar.w.clear();
        qxVar.h.clear();
        qxVar.r.clear();
        qxVar.n.clear();
        qxVar.y.clear();
        qxVar.x.clear();
        qxVar.G = null;
        qxVar.f();
        invalidate();
    }

    public final boolean b() {
        return this.a == 0;
    }

    public final boolean c() {
        qx qxVar;
        TLRPC.WebPage webPage;
        TL_iv.Page page;
        return (e() || (qxVar = this.c) == null || (webPage = qxVar.F) == null || (page = webPage.cached_page) == null || page.local == null) ? false : true;
    }

    public final boolean d() {
        lw0 webView;
        String r;
        return e() && (webView = getWebView()) != null && (r = pw0.r(webView.getUrl())) != null && pw0.n(Uri.parse(r));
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
            fx fxVar = this.M.L;
            this.d.g1(fxVar != null ? 1 : 0, fxVar != null ? pl.M(32.0f) : 0);
        } else if (e()) {
            vw vwVar = this.e;
            vwVar.setSwipeOffsetY(vwVar.getTopActionBarOffsetY() + (-vwVar.getOffsetY()));
        }
    }

    public final void g(int i, boolean z) {
        o oVar = this.M;
        fx fxVar = oVar.L;
        if (z) {
            int v = wtb.v(wtb.w0(null, wtb.Gl, false), i);
            this.x = v;
            if (this == oVar.v0[0]) {
                if (mka.r0) {
                    oVar.i0.d(v, true);
                }
                if (fxVar != null) {
                    fxVar.u();
                }
            }
        } else {
            int v2 = wtb.v(-1, i);
            this.y = v2;
            if (this == oVar.v0[0]) {
                if (mka.r0) {
                    oVar.i0.setMenuColors(v2);
                }
                if (fxVar != null) {
                    fxVar.u();
                }
            }
        }
        oVar.d0();
    }

    public int getActionBarColor() {
        return (e() && mka.r0) ? this.x : wtb.w0(null, wtb.Gl, false);
    }

    public qx getAdapter() {
        return this.c;
    }

    public int getBackgroundColor() {
        return (e() && mka.r0) ? this.n ? wtb.w0(null, wtb.Gl, false) : this.y : wtb.w0(null, wtb.Gl, false);
    }

    public float getListTop() {
        int i;
        if (!b()) {
            if (e()) {
                return this.e.getTranslationY();
            }
            return 0.0f;
        }
        uw uwVar = this.b;
        float height = uwVar.getHeight();
        for (int i2 = 0; i2 < uwVar.getChildCount(); i2++) {
            View childAt = uwVar.getChildAt(i2);
            if (uwVar.getLayoutManager() == null) {
                i = 0;
            } else {
                uwVar.getLayoutManager().getClass();
                i = RecyclerView.V(childAt).f;
            }
            height = i == 2147483646 ? Math.min(height, childAt.getBottom()) : Math.min(height, childAt.getTop());
        }
        return height;
    }

    public mc9 getListView() {
        return this.b;
    }

    public float getProgress() {
        lw0 webView;
        fx fxVar = this.M.L;
        if (b()) {
            float f = this.K;
            if (f >= 0.0f) {
                return f;
            }
            w86 w86Var = this.d;
            int K0 = w86Var.K0();
            if (w86Var.m(K0) != null) {
                int[] iArr = this.c.K;
                uw uwVar = this.b;
                if (iArr != null) {
                    int i = K0 - 1;
                    return Utilities.l((((i < 0 || i >= iArr.length) ? 0 : iArr[i]) + ((K0 != 0 || fxVar == null) ? -r4.getTop() : 0)) / Math.max(1, r5.L - uwVar.getHeight()));
                }
                int M0 = w86Var.M0();
                if (fxVar != null) {
                    if (K0 < 1) {
                        K0 = 1;
                    }
                    if (M0 < 1) {
                        M0 = 1;
                    }
                }
                int A = w86Var.A() - 2;
                View m = M0 >= A ? w86Var.m(A) : w86Var.m(K0);
                if (m != null) {
                    float width = getWidth() / (r0 - 1);
                    float measuredHeight = m.getMeasuredHeight();
                    return ((K0 * width) + (M0 >= A ? (((A - K0) * width) * (uwVar.getMeasuredHeight() - m.getTop())) / measuredHeight : (1.0f - ((Math.min(0, m.getTop() - uwVar.getPaddingTop()) + measuredHeight) / measuredHeight)) * width)) / getWidth();
                }
            }
        } else if (e() && (webView = this.f.getWebView()) != null) {
            return webView.getScrollProgress();
        }
        return 0.0f;
    }

    public String getSubtitle() {
        lw0 webView;
        ju juVar;
        if (!e() || (webView = this.f.getWebView()) == null) {
            return "";
        }
        if (TextUtils.equals(this.H, webView.getUrl())) {
            return this.I;
        }
        try {
            String url = webView.getUrl();
            this.H = url;
            Uri parse = Uri.parse(pw0.r(url));
            String uri = (parse.getScheme() == null || !(parse.getScheme().equalsIgnoreCase("http") || parse.getScheme().equalsIgnoreCase("https"))) ? parse.toString() : parse.getSchemeSpecificPart();
            try {
                if (!d()) {
                    try {
                        Uri parse2 = Uri.parse(uri);
                        if (parse2.getHost() != null) {
                            parse = parse2;
                        }
                        String a = l11.a(parse.getHost());
                        String[] split = a.split("\\.");
                        if (split.length > 2 && (juVar = this.M.i0) != null && gk5.h(a, juVar.F) > pl.q.x - pl.M(162.0f)) {
                            a = split[split.length - 2] + '.' + split[split.length - 1];
                        }
                        uri = l11.x(parse, null, "", a, null);
                    } catch (Exception e) {
                        ve4.g(e, false);
                    }
                    uri = URLDecoder.decode(uri.replaceAll("\\+", "%2b"), "UTF-8");
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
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
        lw0 webView;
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

    public pw0 getWebContainer() {
        return this.f;
    }

    public lw0 getWebView() {
        l lVar = this.f;
        if (lVar != null) {
            return lVar.getWebView();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        pw pwVar;
        super.onAttachedToWindow();
        if (!this.n || (pwVar = this.r) == null) {
            return;
        }
        int i = wtb.Gl;
        pwVar.b(pl.B(wtb.w0(null, i, false)) <= 0.721f, false);
        uub.h(i, null, this.r);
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
            oVar.V((int) (((pl.M(56.0f) - oVar.g0.h) * (f / getMeasuredWidth())) + oVar.g0.h));
        }
        fx fxVar = oVar.L;
        if (fxVar != null) {
            fxVar.A();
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

    public void setWeb(mw mwVar) {
        mw mwVar2 = this.L;
        if (mwVar2 != mwVar) {
            if (mwVar2 != null) {
                mwVar2.c(this);
            }
            this.L = mwVar;
            if (mwVar != null) {
                lw0 lw0Var = mwVar.b;
                l lVar = this.f;
                if (lw0Var != null) {
                    lw0Var.onResume();
                    lVar.L(ygc.t0, mwVar.b, mwVar.d, mwVar.x, false);
                    g(mwVar.q, true);
                    g(mwVar.r, false);
                } else {
                    String str = mwVar.x;
                    if (str != null) {
                        lVar.q(ygc.t0, str, false);
                    }
                }
            }
            h4d h4dVar = this.F;
            if (h4dVar != null) {
                h4dVar.a();
                h4d h4dVar2 = this.F;
                TLRPC.TL_webPage tL_webPage = h4dVar2.j;
                if (tL_webPage != null) {
                    j4d.o(tL_webPage);
                    h4dVar2.j = null;
                }
                this.F = null;
            }
        }
    }
}
