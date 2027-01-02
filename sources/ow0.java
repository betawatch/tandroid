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
import org.telegram.ui.k;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ow0 extends WebView {
    public static final /* synthetic */ int c0 = 0;
    public String H;
    public boolean I;
    public ny0 J;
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
    public sw0 U;
    public boolean V;
    public dk8 W;
    public final int a;
    public rw0 a0;
    public boolean b;
    public Runnable b0;
    public final boolean c;
    public String d;
    public p11 e;
    public ow0 f;
    public boolean h;
    public String n;
    public String r;
    public boolean s;
    public boolean w;
    public int x;
    public int y;

    public ow0(Context context, boolean z, long j) {
        super(context);
        int i = sw0.V0;
        sw0.V0 = i + 1;
        this.a = i;
        this.H = "about:blank";
        this.T = new HashMap();
        this.c = z;
        b("created new webview " + this);
        setOnLongClickListener(new aw0(this));
        setWebViewClient(new cw0(this, z, context));
        setWebChromeClient(new lw0(this, context, z, j));
        setFindListener(new mw0(this));
        if (z) {
            return;
        }
        setDownloadListener(new nw0(this));
    }

    public final void a(y6g y6gVar) {
        wv0 wv0Var;
        if (y6gVar != null) {
            sw0 sw0Var = this.U;
            boolean z = false;
            if (sw0Var != null && (wv0Var = sw0Var.c) != null) {
                int i = y6gVar.e;
                if (i != 0) {
                    wv0Var.o0(i, true);
                    this.s = true;
                }
                int i2 = y6gVar.f;
                if (i2 != 0) {
                    this.U.c.o0(i2, false);
                    this.w = true;
                } else {
                    i2 = -1;
                }
                Bitmap bitmap = y6gVar.i;
                if (bitmap != null) {
                    sw0 sw0Var2 = this.U;
                    this.S = bitmap;
                    sw0Var2.getClass();
                    this.Q = true;
                }
                if (!TextUtils.isEmpty(y6gVar.d)) {
                    String str = y6gVar.d;
                    this.r = str;
                    sw0 sw0Var3 = this.U;
                    this.O = str;
                    sw0Var3.F();
                    z = true;
                }
                if (yda.q0) {
                    setBackgroundColor(i2);
                }
            }
            if (z) {
                return;
            }
            setTitle(null);
            sw0 sw0Var4 = this.U;
            if (sw0Var4 != null) {
                sw0Var4.F();
            }
        }
    }

    public final void b(String str) {
        xc4.b("[webview] #" + this.a + " " + str);
    }

    public final void c(String str) {
        evaluateJavascript(str, new xv0());
    }

    @Override // android.webkit.WebView
    public final void clearHistory() {
        b("clearHistory");
        super.clearHistory();
    }

    public final void d(String str, y6g y6gVar) {
        ny0 ny0Var = this.J;
        if (ny0Var != null) {
            ny0Var.dismiss();
            this.J = null;
        }
        a(y6gVar);
        this.d = str;
        String X = sw0.X(str);
        b("loadUrl " + X + " with cached meta");
        super.loadUrl(X);
        sw0 sw0Var = this.U;
        if (sw0Var != null) {
            sw0Var.G(!super.canGoBack(), !canGoForward());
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
        y6g a = y6g.a(this);
        j84 c = j84.c();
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
        p11 p11Var = this.e;
        if (p11Var == null || a == null) {
            return;
        }
        p11Var.d = a;
        j4h.c(p11Var);
    }

    public final void f(sw0 sw0Var, rw0 rw0Var) {
        b("setContainers(" + sw0Var + ", " + rw0Var + ")");
        boolean z = this.U == null && sw0Var != null;
        this.U = sw0Var;
        this.a0 = rw0Var;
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
        StringBuilder n = dja.n("loadData ", str, " ", str2, " ");
        n.append(str3);
        b(n.toString());
        super.loadData(str, str2, str3);
    }

    @Override // android.webkit.WebView
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.d = null;
        StringBuilder n = dja.n("loadDataWithBaseURL ", str, " ", str2, " ");
        s98.r(n, str3, " ", str4, " ");
        n.append(str5);
        b(n.toString());
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    @Override // android.webkit.WebView
    public final void loadUrl(String str, Map map) {
        ny0 ny0Var = this.J;
        if (ny0Var != null) {
            ny0Var.dismiss();
            this.J = null;
        }
        if (!this.c) {
            a(j84.c().b(pm.L0(str, true)));
        }
        this.d = str;
        String X = sw0.X(str);
        b("loadUrl " + X + " " + map);
        super.loadUrl(X, map);
        sw0 sw0Var = this.U;
        if (sw0Var != null) {
            sw0Var.G(!super.canGoBack(), !canGoForward());
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        b("attached");
        pm.u(getContext(), true);
        super.onAttachedToWindow();
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onCheckIsTextEditor() {
        sw0 sw0Var = this.U;
        if (sw0Var == null) {
            b("onCheckIsTextEditor: no container");
            return false;
        }
        boolean isFocusable = sw0Var.isFocusable();
        b("onCheckIsTextEditor: " + isFocusable);
        return isFocusable;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        b("detached");
        pm.u(getContext(), false);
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
        rw0 rw0Var = this.a0;
        if (rw0Var != null) {
            getScrollX();
            getScrollY();
            ((k) ((t25) rw0Var).a).P.d0();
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
        ny0 ny0Var = this.J;
        if (ny0Var != null) {
            ny0Var.dismiss();
            this.J = null;
        }
        if (!this.c) {
            a(j84.c().b(pm.L0(str, true)));
        }
        this.d = str;
        String X = sw0.X(str);
        b("loadUrl " + X);
        super.loadUrl(X);
        sw0 sw0Var = this.U;
        if (sw0Var != null) {
            sw0Var.G(!super.canGoBack(), !canGoForward());
        }
    }
}
