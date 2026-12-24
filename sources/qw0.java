// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.m;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class qw0 extends WebView {
    public static final /* synthetic */ int W = 0;
    public String E;
    public boolean F;
    public ry0 G;
    public int H;
    public int I;
    public Runnable J;
    public boolean K;
    public String L;
    public String M;
    public boolean N;
    public boolean O;
    public Bitmap P;
    public final HashMap Q;
    public vw0 R;
    public boolean S;
    public wh8 T;
    public uw0 U;
    public Runnable V;
    public final int a;
    public boolean b;
    public final boolean c;
    public String d;
    public t11 e;
    public qw0 f;
    public boolean h;
    public String n;
    public String r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    public qw0(Context context, boolean z, long j) {
        super(context);
        int i = vw0.S0;
        vw0.S0 = i + 1;
        this.a = i;
        this.E = "about:blank";
        this.Q = new HashMap();
        this.c = z;
        b("created new webview " + this);
        setOnLongClickListener(new cw0(this));
        setWebViewClient(new ew0(this, z, context));
        setWebChromeClient(new nw0(this, context, z, j));
        setFindListener(new ow0(this));
        if (z) {
            return;
        }
        setDownloadListener(new pw0(this));
    }

    public final void a(icd icdVar) {
        yv0 yv0Var;
        if (icdVar != null) {
            vw0 vw0Var = this.R;
            boolean z = false;
            if (vw0Var != null && (yv0Var = vw0Var.c) != null) {
                int i = icdVar.e;
                if (i != 0) {
                    yv0Var.o(i, true);
                    this.s = true;
                }
                int i2 = icdVar.f;
                if (i2 != 0) {
                    this.R.c.o(i2, false);
                    this.w = true;
                } else {
                    i2 = -1;
                }
                Bitmap bitmap = icdVar.i;
                if (bitmap != null) {
                    vw0 vw0Var2 = this.R;
                    this.P = bitmap;
                    vw0Var2.getClass();
                    this.N = true;
                }
                if (!TextUtils.isEmpty(icdVar.d)) {
                    String str = icdVar.d;
                    this.r = str;
                    vw0 vw0Var3 = this.R;
                    this.L = str;
                    vw0Var3.F();
                    z = true;
                }
                if (hqa.q0) {
                    setBackgroundColor(i2);
                }
            }
            if (z) {
                return;
            }
            setTitle(null);
            vw0 vw0Var4 = this.R;
            if (vw0Var4 != null) {
                vw0Var4.F();
            }
        }
    }

    public final void b(String str) {
        zf4.b("[webview] #" + this.a + " " + str);
    }

    public final void c(String str) {
        evaluateJavascript(str, new zv0());
    }

    @Override // android.webkit.WebView
    public final void clearHistory() {
        b("clearHistory");
        super.clearHistory();
    }

    public final void d(String str, icd icdVar) {
        ry0 ry0Var = this.G;
        if (ry0Var != null) {
            ry0Var.dismiss();
            this.G = null;
        }
        a(icdVar);
        this.d = str;
        String X = vw0.X(str);
        b("loadUrl " + X + " with cached meta");
        super.loadUrl(X);
        vw0 vw0Var = this.R;
        if (vw0Var != null) {
            vw0Var.G(!super.canGoBack(), !canGoForward());
        }
    }

    @Override // android.webkit.WebView
    public final void destroy() {
        b("destroy");
        super.destroy();
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        if (this.c) {
            return;
        }
        icd a = icd.a(this);
        eb4 c = eb4.c();
        if (a == null) {
            c.getClass();
        } else {
            if (((HashMap) c.d) == null) {
                c.d = new HashMap();
            }
            if (!TextUtils.isEmpty(a.b)) {
                ((HashMap) c.d).put(a.b, a);
                c.d();
                c.e();
            }
        }
        t11 t11Var = this.e;
        if (t11Var == null || a == null) {
            return;
        }
        t11Var.d = a;
        g8e.c(t11Var);
    }

    public final void f(vw0 vw0Var, uw0 uw0Var) {
        b("setContainers(" + vw0Var + ", " + uw0Var + ")");
        boolean z = this.R == null && vw0Var != null;
        this.R = vw0Var;
        this.U = uw0Var;
        if (!z || this.c) {
            return;
        }
        c("window.__tg__postBackgroundChange && window.__tg__postBackgroundChange()");
    }

    @Override // android.webkit.WebView
    public Bitmap getFavicon() {
        if (this.h) {
            return null;
        }
        return this.P;
    }

    public String getOpenURL() {
        return this.d;
    }

    public float getScrollProgress() {
        float max = Math.max(1, computeVerticalScrollRange() - computeVerticalScrollExtent());
        if (max <= getHeight()) {
            return 0.0f;
        }
        return Utilities.l(getScrollY() / max);
    }

    public int getSearchCount() {
        return this.I;
    }

    public int getSearchIndex() {
        return this.H;
    }

    @Override // android.webkit.WebView
    public String getTitle() {
        return this.L;
    }

    @Override // android.webkit.WebView
    public String getUrl() {
        return this.F ? this.E : super.getUrl();
    }

    @Override // android.webkit.WebView
    public final void goBack() {
        b("goBack");
        super.goBack();
    }

    @Override // android.webkit.WebView
    public final void goForward() {
        b("goForward");
        super.goForward();
    }

    @Override // android.webkit.WebView
    public final void loadData(String str, String str2, String str3) {
        this.d = null;
        StringBuilder l = m0c.l("loadData ", str, " ", str2, " ");
        l.append(str3);
        b(l.toString());
        super.loadData(str, str2, str3);
    }

    @Override // android.webkit.WebView
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.d = null;
        StringBuilder l = m0c.l("loadDataWithBaseURL ", str, " ", str2, " ");
        j47.u(l, str3, " ", str4, " ");
        l.append(str5);
        b(l.toString());
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    @Override // android.webkit.WebView
    public final void loadUrl(String str, Map map) {
        ry0 ry0Var = this.G;
        if (ry0Var != null) {
            ry0Var.dismiss();
            this.G = null;
        }
        if (!this.c) {
            a(eb4.c().b(bm.L0(str, true)));
        }
        this.d = str;
        String X = vw0.X(str);
        b("loadUrl " + X + " " + map);
        super.loadUrl(X, map);
        vw0 vw0Var = this.R;
        if (vw0Var != null) {
            vw0Var.G(!super.canGoBack(), !canGoForward());
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        b("attached");
        bm.u(getContext(), true);
        super.onAttachedToWindow();
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onCheckIsTextEditor() {
        vw0 vw0Var = this.R;
        if (vw0Var == null) {
            b("onCheckIsTextEditor: no container");
            return false;
        }
        boolean isFocusable = vw0Var.isFocusable();
        b("onCheckIsTextEditor: " + isFocusable);
        return isFocusable;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        b("detached");
        bm.u(getContext(), false);
        super.onDetachedFromWindow();
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }

    @Override // android.webkit.WebView
    public final void onPause() {
        b("onPause");
        super.onPause();
    }

    @Override // android.webkit.WebView
    public final void onResume() {
        b("onResume");
        super.onResume();
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        uw0 uw0Var = this.U;
        if (uw0Var != null) {
            getScrollX();
            getScrollY();
            ((m) ((vx9) uw0Var).b).M.d0();
        }
        getScrollX();
        getScrollY();
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.R != null && motionEvent.getAction() == 0) {
            this.R.Q = System.currentTimeMillis();
            if (this.R.Q0 == null) {
                getSettings().setMediaPlaybackRequiresUserGesture(false);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.webkit.WebView
    public final void pauseTimers() {
        b("pauseTimers");
        super.pauseTimers();
    }

    @Override // android.webkit.WebView
    public final void postUrl(String str, byte[] bArr) {
        b("postUrl " + str + " " + bArr);
        super.postUrl(str, bArr);
    }

    @Override // android.webkit.WebView
    public final void reload() {
        CookieManager.getInstance().flush();
        b("reload");
        super.reload();
    }

    @Override // android.webkit.WebView
    public final void resumeTimers() {
        b("resumeTimers");
        super.resumeTimers();
    }

    public void setCloseListener(Runnable runnable) {
        this.V = runnable;
    }

    @Override // android.view.View
    public void setFocusable(int i) {
        b("setFocusable " + i);
        super.setFocusable(i);
    }

    @Override // android.view.View
    public void setFocusableInTouchMode(boolean z) {
        b("setFocusableInTouchMode " + z);
        super.setFocusableInTouchMode(z);
    }

    @Override // android.view.View
    public void setFocusedByDefault(boolean z) {
        b("setFocusedByDefault " + z);
        super.setFocusedByDefault(z);
    }

    public void setScrollProgress(float f) {
        setScrollY((int) (f * Math.max(1, computeVerticalScrollRange() - computeVerticalScrollExtent())));
    }

    @Override // android.view.View
    public void setScrollX(int i) {
        super.setScrollX(i);
    }

    @Override // android.view.View
    public void setScrollY(int i) {
        super.setScrollY(i);
    }

    public void setTitle(String str) {
        this.L = str;
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        b("stopLoading");
        super.stopLoading();
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        b("stopNestedScroll");
        super.stopNestedScroll();
    }

    @Override // android.view.View
    public void setFocusable(boolean z) {
        b("setFocusable " + z);
        super.setFocusable(z);
    }

    @Override // android.webkit.WebView
    public final void loadUrl(String str) {
        ry0 ry0Var = this.G;
        if (ry0Var != null) {
            ry0Var.dismiss();
            this.G = null;
        }
        if (!this.c) {
            a(eb4.c().b(bm.L0(str, true)));
        }
        this.d = str;
        String X = vw0.X(str);
        b("loadUrl " + X);
        super.loadUrl(X);
        vw0 vw0Var = this.R;
        if (vw0Var != null) {
            vw0Var.G(!super.canGoBack(), !canGoForward());
        }
    }
}
