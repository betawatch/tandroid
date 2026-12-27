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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class cy0 extends WebView {
    public static final /* synthetic */ int c0 = 0;
    public String H;
    public boolean I;
    public d01 J;
    public int K;
    public int L;
    public Runnable M;
    public boolean N;
    public String O;
    public String P;
    public boolean Q;
    public boolean R;
    public Bitmap S;
    public final HashMap T;
    public hy0 U;
    public boolean V;
    public g9a W;
    public final int a;
    public gy0 a0;
    public boolean b;
    public Runnable b0;
    public final boolean c;
    public String d;
    public h31 e;
    public cy0 f;
    public boolean h;
    public String n;
    public String r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    public cy0(Context context, boolean z, long j) {
        super(context);
        int i = hy0.V0;
        hy0.V0 = i + 1;
        this.a = i;
        this.H = "about:blank";
        this.T = new HashMap();
        this.c = z;
        b("created new webview " + this);
        setOnLongClickListener(new ox0(this));
        setWebViewClient(new qx0(this, z, context));
        setWebChromeClient(new zx0(this, context, z, j));
        setFindListener(new ay0(this));
        if (z) {
            return;
        }
        setDownloadListener(new by0(this));
    }

    public final void a(e5f e5fVar) {
        kx0 kx0Var;
        if (e5fVar != null) {
            hy0 hy0Var = this.U;
            boolean z = false;
            if (hy0Var != null && (kx0Var = hy0Var.c) != null) {
                int i = e5fVar.e;
                if (i != 0) {
                    kx0Var.o(i, true);
                    this.s = true;
                }
                int i2 = e5fVar.f;
                if (i2 != 0) {
                    this.U.c.o(i2, false);
                    this.w = true;
                } else {
                    i2 = -1;
                }
                Bitmap bitmap = e5fVar.i;
                if (bitmap != null) {
                    hy0 hy0Var2 = this.U;
                    this.S = bitmap;
                    hy0Var2.getClass();
                    this.Q = true;
                }
                if (!TextUtils.isEmpty(e5fVar.d)) {
                    String str = e5fVar.d;
                    this.r = str;
                    hy0 hy0Var3 = this.U;
                    this.O = str;
                    hy0Var3.F();
                    z = true;
                }
                if (pxa.q0) {
                    setBackgroundColor(i2);
                }
            }
            if (z) {
                return;
            }
            setTitle(null);
            hy0 hy0Var4 = this.U;
            if (hy0Var4 != null) {
                hy0Var4.F();
            }
        }
    }

    public final void b(String str) {
        mk4.b("[webview] #" + this.a + " " + str);
    }

    public final void c(String str) {
        evaluateJavascript(str, new lx0());
    }

    @Override // android.webkit.WebView
    public final void clearHistory() {
        b("clearHistory");
        super.clearHistory();
    }

    public final void d(String str, e5f e5fVar) {
        d01 d01Var = this.J;
        if (d01Var != null) {
            d01Var.dismiss();
            this.J = null;
        }
        a(e5fVar);
        this.d = str;
        String X = hy0.X(str);
        b("loadUrl " + X + " with cached meta");
        super.loadUrl(X);
        hy0 hy0Var = this.U;
        if (hy0Var != null) {
            hy0Var.G(!super.canGoBack(), !canGoForward());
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
        e5f a = e5f.a(this);
        rf4 c = rf4.c();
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
        h31 h31Var = this.e;
        if (h31Var == null || a == null) {
            return;
        }
        h31Var.d = a;
        d2g.c(h31Var);
    }

    public final void f(hy0 hy0Var, gy0 gy0Var) {
        b("setContainers(" + hy0Var + ", " + gy0Var + ")");
        boolean z = this.U == null && hy0Var != null;
        this.U = hy0Var;
        this.a0 = gy0Var;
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
        return this.S;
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
        return this.L;
    }

    public int getSearchIndex() {
        return this.K;
    }

    @Override // android.webkit.WebView
    public String getTitle() {
        return this.O;
    }

    @Override // android.webkit.WebView
    public String getUrl() {
        return this.I ? this.H : super.getUrl();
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
        StringBuilder m = ayb.m("loadData ", str, " ", str2, " ");
        m.append(str3);
        b(m.toString());
        super.loadData(str, str2, str3);
    }

    @Override // android.webkit.WebView
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.d = null;
        StringBuilder m = ayb.m("loadDataWithBaseURL ", str, " ", str2, " ");
        qz6.w(m, str3, " ", str4, " ");
        m.append(str5);
        b(m.toString());
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    @Override // android.webkit.WebView
    public final void loadUrl(String str, Map map) {
        d01 d01Var = this.J;
        if (d01Var != null) {
            d01Var.dismiss();
            this.J = null;
        }
        if (!this.c) {
            a(rf4.c().b(an.L0(str, true)));
        }
        this.d = str;
        String X = hy0.X(str);
        b("loadUrl " + X + " " + map);
        super.loadUrl(X, map);
        hy0 hy0Var = this.U;
        if (hy0Var != null) {
            hy0Var.G(!super.canGoBack(), !canGoForward());
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        b("attached");
        an.u(getContext(), true);
        super.onAttachedToWindow();
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onCheckIsTextEditor() {
        hy0 hy0Var = this.U;
        if (hy0Var == null) {
            b("onCheckIsTextEditor: no container");
            return false;
        }
        boolean isFocusable = hy0Var.isFocusable();
        b("onCheckIsTextEditor: " + isFocusable);
        return isFocusable;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        b("detached");
        an.u(getContext(), false);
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
        gy0 gy0Var = this.a0;
        if (gy0Var != null) {
            getScrollX();
            getScrollY();
            ((m) ((g4a) gy0Var).b).P.d0();
        }
        getScrollX();
        getScrollY();
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.U != null && motionEvent.getAction() == 0) {
            this.U.T = System.currentTimeMillis();
            if (this.U.T0 == null) {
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
        this.b0 = runnable;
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
        this.O = str;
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
        d01 d01Var = this.J;
        if (d01Var != null) {
            d01Var.dismiss();
            this.J = null;
        }
        if (!this.c) {
            a(rf4.c().b(an.L0(str, true)));
        }
        this.d = str;
        String X = hy0.X(str);
        b("loadUrl " + X);
        super.loadUrl(X);
        hy0 hy0Var = this.U;
        if (hy0Var != null) {
            hy0Var.G(!super.canGoBack(), !canGoForward());
        }
    }
}
