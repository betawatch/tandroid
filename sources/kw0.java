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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class kw0 extends WebView {
    public static final /* synthetic */ int W = 0;
    public String E;
    public boolean F;
    public ky0 G;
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
    public ow0 R;
    public boolean S;
    public gw8 T;
    public nw0 U;
    public Runnable V;
    public final int a;
    public boolean b;
    public final boolean c;
    public String d;
    public l11 e;
    public kw0 f;
    public boolean h;
    public String n;
    public String r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    public kw0(Context context, boolean z, long j) {
        super(context);
        int i = ow0.S0;
        ow0.S0 = i + 1;
        this.a = i;
        this.E = "about:blank";
        this.Q = new HashMap();
        this.c = z;
        b("created new webview " + this);
        setOnLongClickListener(new wv0(this));
        setWebViewClient(new yv0(this, z, context));
        setWebChromeClient(new hw0(this, context, z, j));
        setFindListener(new iw0(this));
        if (z) {
            return;
        }
        setDownloadListener(new jw0(this));
    }

    public final void a(o4d o4dVar) {
        sv0 sv0Var;
        if (o4dVar != null) {
            ow0 ow0Var = this.R;
            boolean z = false;
            if (ow0Var != null && (sv0Var = ow0Var.c) != null) {
                int i = o4dVar.e;
                if (i != 0) {
                    sv0Var.o(i, true);
                    this.s = true;
                }
                int i2 = o4dVar.f;
                if (i2 != 0) {
                    this.R.c.o(i2, false);
                    this.w = true;
                } else {
                    i2 = -1;
                }
                Bitmap bitmap = o4dVar.i;
                if (bitmap != null) {
                    ow0 ow0Var2 = this.R;
                    this.P = bitmap;
                    ow0Var2.getClass();
                    this.N = true;
                }
                if (!TextUtils.isEmpty(o4dVar.d)) {
                    String str = o4dVar.d;
                    this.r = str;
                    ow0 ow0Var3 = this.R;
                    this.L = str;
                    ow0Var3.F();
                    z = true;
                }
                if (mka.r0) {
                    setBackgroundColor(i2);
                }
            }
            if (z) {
                return;
            }
            setTitle(null);
            ow0 ow0Var4 = this.R;
            if (ow0Var4 != null) {
                ow0Var4.F();
            }
        }
    }

    public final void b(String str) {
        ve4.b("[webview] #" + this.a + " " + str);
    }

    public final void c(String str) {
        evaluateJavascript(str, new tv0());
    }

    @Override // android.webkit.WebView
    public final void clearHistory() {
        b("clearHistory");
        super.clearHistory();
    }

    public final void d(String str, o4d o4dVar) {
        ky0 ky0Var = this.G;
        if (ky0Var != null) {
            ky0Var.dismiss();
            this.G = null;
        }
        a(o4dVar);
        this.d = str;
        String X = ow0.X(str);
        b("loadUrl " + X + " with cached meta");
        super.loadUrl(X);
        ow0 ow0Var = this.R;
        if (ow0Var != null) {
            ow0Var.G(!super.canGoBack(), !canGoForward());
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
        o4d a = o4d.a(this);
        ka4 c = ka4.c();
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
        l11 l11Var = this.e;
        if (l11Var == null || a == null) {
            return;
        }
        l11Var.d = a;
        y0e.c(l11Var);
    }

    public final void f(ow0 ow0Var, nw0 nw0Var) {
        b("setContainers(" + ow0Var + ", " + nw0Var + ")");
        boolean z = this.R == null && ow0Var != null;
        this.R = ow0Var;
        this.U = nw0Var;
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
        StringBuilder l = utb.l("loadData ", str, " ", str2, " ");
        l.append(str3);
        b(l.toString());
        super.loadData(str, str2, str3);
    }

    @Override // android.webkit.WebView
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.d = null;
        StringBuilder l = utb.l("loadDataWithBaseURL ", str, " ", str2, " ");
        ny6.u(l, str3, " ", str4, " ");
        l.append(str5);
        b(l.toString());
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    @Override // android.webkit.WebView
    public final void loadUrl(String str, Map map) {
        ky0 ky0Var = this.G;
        if (ky0Var != null) {
            ky0Var.dismiss();
            this.G = null;
        }
        if (!this.c) {
            a(ka4.c().b(ol.K0(str, true)));
        }
        this.d = str;
        String X = ow0.X(str);
        b("loadUrl " + X + " " + map);
        super.loadUrl(X, map);
        ow0 ow0Var = this.R;
        if (ow0Var != null) {
            ow0Var.G(!super.canGoBack(), !canGoForward());
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        b("attached");
        ol.u(getContext(), true);
        super.onAttachedToWindow();
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onCheckIsTextEditor() {
        ow0 ow0Var = this.R;
        if (ow0Var == null) {
            b("onCheckIsTextEditor: no container");
            return false;
        }
        boolean isFocusable = ow0Var.isFocusable();
        b("onCheckIsTextEditor: " + isFocusable);
        return isFocusable;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        b("detached");
        ol.u(getContext(), false);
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
        nw0 nw0Var = this.U;
        if (nw0Var != null) {
            getScrollX();
            getScrollY();
            ((m) ((ls9) nw0Var).b).M.d0();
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
        ky0 ky0Var = this.G;
        if (ky0Var != null) {
            ky0Var.dismiss();
            this.G = null;
        }
        if (!this.c) {
            a(ka4.c().b(ol.K0(str, true)));
        }
        this.d = str;
        String X = ow0.X(str);
        b("loadUrl " + X);
        super.loadUrl(X);
        ow0 ow0Var = this.R;
        if (ow0Var != null) {
            ow0Var.G(!super.canGoBack(), !canGoForward());
        }
    }
}
